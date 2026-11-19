package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.OpenableColumns;
import android.text.Html;
import android.util.Log;
import android.util.Xml;

import com.akshaykadam.pixelboard.extension.ocr.UniversalOcrEngine;

import org.xmlpull.v1.XmlPullParser;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Multi-format, multi-language document text extractor.
 * Supports .txt, .docx, .html, and .pdf documents across all scripts (Bengali, Hindi,
 * Arabic, Latin, CJK, etc.) using only Android SDK APIs without third-party JARs.
 */
public final class DocumentTextExtractor {
    private static final String TAG = "DocumentTextExtractor";

    private DocumentTextExtractor() {
    }

    /**
     * Extracts plain text from the given URI using the best matching format extractor.
     *
     * @param context  the Android context to resolve ContentResolver
     * @param uri      the document Uri returned by the system file picker
     * @param mimeType the optional MIME type (or null if unknown)
     * @return the extracted UTF-8 text
     * @throws IOException if the file stream cannot be opened or read
     */
    public static String extract(Context context, Uri uri, String mimeType) throws IOException {
        if (context == null || uri == null) {
            return "";
        }
        String displayName = queryDisplayName(context, uri);
        String lowerName = displayName != null ? displayName.toLowerCase(Locale.ROOT) : "";
        String lowerMime = mimeType != null ? mimeType.toLowerCase(Locale.ROOT) : "";

        try {
            if (lowerName.endsWith(".docx")
                    || lowerMime.contains("wordprocessingml.document")
                    || lowerMime.contains("vnd.openxmlformats")) {
                return extractDocx(context, uri);
            }
            if (lowerName.endsWith(".pdf") || lowerMime.contains("application/pdf")) {
                return extractPdf(context, uri);
            }
            if (lowerName.endsWith(".html") || lowerName.endsWith(".htm") || lowerMime.contains("html")) {
                return extractHtml(context, uri);
            }
            if (lowerName.endsWith(".png") || lowerName.endsWith(".jpg") || lowerName.endsWith(".jpeg")
                    || lowerName.endsWith(".webp") || lowerName.endsWith(".bmp") || lowerMime.startsWith("image/")) {
                return extractImage(context, uri);
            }
        } catch (Throwable error) {
            Log.w(TAG, "Specialized extraction failed for " + displayName + ", falling back to plain text", error);
        }

        return extractPlainText(context, uri);
    }

    /**
     * Extracts text from a .docx file by reading word/document.xml with XmlPullParser.
     */
    private static String extractDocx(Context context, Uri uri) throws IOException {
        try (InputStream is = context.getContentResolver().openInputStream(uri)) {
            if (is == null) {
                throw new IOException("Failed to open DOCX stream");
            }
            try (ZipInputStream zis = new ZipInputStream(is)) {
                ZipEntry entry;
                while ((entry = zis.getNextEntry()) != null) {
                    if ("word/document.xml".equalsIgnoreCase(entry.getName())) {
                        return parseDocxXml(zis);
                    }
                }
            }
        }
        return extractPlainText(context, uri);
    }

    private static String parseDocxXml(InputStream xmlInput) {
        StringBuilder sb = new StringBuilder();
        try {
            XmlPullParser parser = Xml.newPullParser();
            parser.setInput(xmlInput, StandardCharsets.UTF_8.name());
            int eventType = parser.getEventType();
            while (eventType != XmlPullParser.END_DOCUMENT) {
                if (eventType == XmlPullParser.START_TAG) {
                    String name = parser.getName();
                    if ("t".equals(name) || "w:t".equals(name)) {
                        String text = parser.nextText();
                        if (text != null) {
                            sb.append(text);
                        }
                    } else if ("tab".equals(name) || "w:tab".equals(name)) {
                        sb.append("\t");
                    } else if ("br".equals(name) || "w:br".equals(name) || "cr".equals(name) || "w:cr".equals(name)) {
                        sb.append("\n");
                    }
                } else if (eventType == XmlPullParser.END_TAG) {
                    String name = parser.getName();
                    if ("p".equals(name) || "w:p".equals(name)) {
                        sb.append("\n");
                    }
                }
                eventType = parser.next();
            }
        } catch (Throwable t) {
            Log.w(TAG, "Error parsing DOCX XML", t);
        }
        return sb.toString().trim();
    }

    /**
     * Extracts text from an HTML document by decoding tags and entities.
     */
    private static String extractHtml(Context context, Uri uri) throws IOException {
        String raw = extractPlainText(context, uri);
        if (raw == null || raw.isEmpty()) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            return Html.fromHtml(raw, Html.FROM_HTML_MODE_LEGACY).toString().trim();
        } else {
            return Html.fromHtml(raw).toString().trim();
        }
    }

    /**
     * Extracts text streams from a PDF document.
     */
    private static String extractPdf(Context context, Uri uri) throws IOException {
        byte[] pdfBytes = readAllBytes(context, uri);
        if (pdfBytes == null || pdfBytes.length == 0) {
            return "";
        }

        StringBuilder extracted = new StringBuilder();
        int offset = 0;
        int len = pdfBytes.length;

        byte[] streamMarker = "stream".getBytes(StandardCharsets.US_ASCII);
        byte[] endstreamMarker = "endstream".getBytes(StandardCharsets.US_ASCII);
        byte[] flateMarker = "/FlateDecode".getBytes(StandardCharsets.US_ASCII);

        while (offset < len) {
            int streamStart = findSubsequence(pdfBytes, offset, len, streamMarker);
            if (streamStart == -1) {
                break;
            }
            int dataStart = streamStart + streamMarker.length;
            if (dataStart < len && pdfBytes[dataStart] == '\r') {
                dataStart++;
            }
            if (dataStart < len && pdfBytes[dataStart] == '\n') {
                dataStart++;
            }

            int endstream = findSubsequence(pdfBytes, dataStart, len, endstreamMarker);
            if (endstream == -1) {
                break;
            }

            int dictStart = Math.max(0, streamStart - 256);
            boolean isFlate = findSubsequence(pdfBytes, dictStart, streamStart, flateMarker) != -1;

            int streamLen = endstream - dataStart;
            if (streamLen > 0) {
                byte[] uncompressed = null;
                if (isFlate) {
                    uncompressed = inflateSafe(pdfBytes, dataStart, streamLen);
                } else {
                    uncompressed = new byte[streamLen];
                    System.arraycopy(pdfBytes, dataStart, uncompressed, 0, streamLen);
                }

                if (uncompressed != null && uncompressed.length > 0) {
                    parsePdfTextStream(uncompressed, extracted);
                }
            }
            offset = endstream + endstreamMarker.length;
        }

        String result = extracted.toString().trim();
        if (result.length() > 0) {
            return result;
        }

        // If no text streams found (e.g. scanned PDF), try PdfRenderer + UniversalOcrEngine
        try {
            String ocrPdf = extractPdfViaRenderer(context, uri);
            if (ocrPdf != null && !ocrPdf.trim().isEmpty()) {
                return ocrPdf.trim();
            }
        } catch (Throwable t) {
            Log.w(TAG, "PdfRenderer OCR fallback failed", t);
        }

        // If OCR also empty, fall back to plain read
        return extractPlainText(context, uri);
    }

    private static String extractPdfViaRenderer(Context context, Uri uri) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
            return null;
        }
        try (ParcelFileDescriptor pfd = context.getContentResolver().openFileDescriptor(uri, "r")) {
            if (pfd == null) return null;
            try (PdfRenderer renderer = new PdfRenderer(pfd)) {
                int pageCount = renderer.getPageCount();
                if (pageCount <= 0) return null;
                StringBuilder sb = new StringBuilder();
                int maxPages = Math.min(pageCount, 20); // guard against huge docs
                for (int i = 0; i < maxPages; i++) {
                    try (PdfRenderer.Page page = renderer.openPage(i)) {
                        int w = Math.min(page.getWidth() * 2, 2048);
                        int h = Math.min(page.getHeight() * 2, 2048);
                        Bitmap bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
                        page.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY);
                        String pageText = UniversalOcrEngine.recognizeText(context, bmp, UniversalOcrEngine.DEFAULT_LANGUAGES);
                        if (pageText != null && !pageText.trim().isEmpty()) {
                            sb.append(pageText.trim()).append("\n\n");
                        }
                        bmp.recycle();
                    }
                }
                return sb.toString().trim();
            }
        } catch (Throwable t) {
            Log.w(TAG, "Failed rendering PDF pages for OCR", t);
            return null;
        }
    }

    /**
     * Extracts text from an image (photo, scan, screenshot) using UniversalOcrEngine.
     */
    private static String extractImage(Context context, Uri uri) throws IOException {
        try (InputStream is = context.getContentResolver().openInputStream(uri)) {
            if (is == null) {
                throw new IOException("Failed opening image stream: " + uri);
            }
            Bitmap bmp = BitmapFactory.decodeStream(is);
            if (bmp == null) {
                throw new IOException("Failed decoding image bitmap from: " + uri);
            }
            try {
                String text = UniversalOcrEngine.recognizeText(context, bmp, UniversalOcrEngine.DEFAULT_LANGUAGES);
                return text != null ? text.trim() : "";
            } finally {
                bmp.recycle();
            }
        }
    }

    private static void parsePdfTextStream(byte[] streamBytes, StringBuilder out) {
        int i = 0;
        int n = streamBytes.length;
        boolean inBT = false;

        while (i < n) {
            if (!inBT) {
                if (i + 1 < n && streamBytes[i] == 'B' && streamBytes[i + 1] == 'T') {
                    inBT = true;
                    i += 2;
                    continue;
                }
                i++;
            } else {
                if (i + 1 < n && streamBytes[i] == 'E' && streamBytes[i + 1] == 'T') {
                    inBT = false;
                    i += 2;
                    out.append("\n");
                    continue;
                }

                if (streamBytes[i] == '(') {
                    // Literal string: (...)
                    i++;
                    ByteArrayOutputStream strBuf = new ByteArrayOutputStream();
                    int parenDepth = 1;
                    while (i < n && parenDepth > 0) {
                        byte b = streamBytes[i];
                        if (b == '\\' && i + 1 < n) {
                            i++;
                            byte next = streamBytes[i];
                            if (next == 'n') strBuf.write('\n');
                            else if (next == 'r') strBuf.write('\r');
                            else if (next == 't') strBuf.write('\t');
                            else strBuf.write(next);
                        } else if (b == '(') {
                            parenDepth++;
                            strBuf.write(b);
                        } else if (b == ')') {
                            parenDepth--;
                            if (parenDepth > 0) strBuf.write(b);
                        } else {
                            strBuf.write(b);
                        }
                        i++;
                    }
                    byte[] literal = strBuf.toByteArray();
                    out.append(decodePdfStringBytes(literal));
                } else if (streamBytes[i] == '<' && (i + 1 < n && streamBytes[i + 1] != '<')) {
                    // Hex string: <...>
                    i++;
                    StringBuilder hex = new StringBuilder();
                    while (i < n && streamBytes[i] != '>') {
                        char c = (char) streamBytes[i];
                        if ((c >= '0' && c <= '9') || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F')) {
                            hex.append(c);
                        }
                        i++;
                    }
                    if (i < n && streamBytes[i] == '>') {
                        i++;
                    }
                    out.append(decodePdfHexString(hex.toString()));
                } else if (streamBytes[i] == 'T' && i + 1 < n && streamBytes[i + 1] == '*') {
                    out.append("\n");
                    i += 2;
                } else if (streamBytes[i] == '\'' || streamBytes[i] == '"') {
                    out.append("\n");
                    i++;
                } else {
                    i++;
                }
            }
        }
    }

    private static String decodePdfStringBytes(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        if (bytes.length >= 2 && bytes[0] == (byte) 0xFE && bytes[1] == (byte) 0xFF) {
            return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16BE);
        }
        if (bytes.length >= 2 && bytes[0] == (byte) 0xFF && bytes[1] == (byte) 0xFE) {
            return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16LE);
        }
        if (bytes.length >= 3 && bytes[0] == (byte) 0xEF && bytes[1] == (byte) 0xBB && bytes[2] == (byte) 0xBF) {
            return new String(bytes, 3, bytes.length - 3, StandardCharsets.UTF_8);
        }
        return new String(bytes, StandardCharsets.UTF_8);
    }

    private static String decodePdfHexString(String hex) {
        if (hex == null || hex.isEmpty()) {
            return "";
        }
        int len = hex.length();
        if (len % 2 != 0) {
            hex = hex + "0";
            len++;
        }
        byte[] bytes = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            try {
                bytes[i / 2] = (byte) Integer.parseInt(hex.substring(i, i + 2), 16);
            } catch (Exception ignored) {
                return "";
            }
        }
        return decodePdfStringBytes(bytes);
    }

    private static byte[] inflateSafe(byte[] data, int offset, int length) {
        try {
            Inflater inflater = new Inflater(false);
            inflater.setInput(data, offset, length);
            ByteArrayOutputStream output = new ByteArrayOutputStream(length * 2);
            byte[] buf = new byte[4096];
            while (!inflater.needsInput() && !inflater.finished()) {
                int count = inflater.inflate(buf);
                if (count == 0) break;
                output.write(buf, 0, count);
            }
            inflater.end();
            return output.toByteArray();
        } catch (Throwable t) {
            try {
                Inflater inflater = new Inflater(true); // raw deflate
                inflater.setInput(data, offset, length);
                ByteArrayOutputStream output = new ByteArrayOutputStream(length * 2);
                byte[] buf = new byte[4096];
                while (!inflater.needsInput() && !inflater.finished()) {
                    int count = inflater.inflate(buf);
                    if (count == 0) break;
                    output.write(buf, 0, count);
                }
                inflater.end();
                return output.toByteArray();
            } catch (Throwable ignored) {
                return null;
            }
        }
    }

    private static int findSubsequence(byte[] data, int start, int end, byte[] target) {
        int targetLen = target.length;
        int max = end - targetLen;
        for (int i = start; i <= max; i++) {
            boolean match = true;
            for (int j = 0; j < targetLen; j++) {
                if (data[i + j] != target[j]) {
                    match = false;
                    break;
                }
            }
            if (match) return i;
        }
        return -1;
    }

    /**
     * Universal plain-text reader with automatic BOM recognition (UTF-8, UTF-16BE, UTF-16LE).
     */
    public static String extractPlainText(Context context, Uri uri) throws IOException {
        byte[] bytes = readAllBytes(context, uri);
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        if (bytes.length >= 3 && bytes[0] == (byte) 0xEF && bytes[1] == (byte) 0xBB && bytes[2] == (byte) 0xBF) {
            return new String(bytes, 3, bytes.length - 3, StandardCharsets.UTF_8);
        }
        if (bytes.length >= 2 && bytes[0] == (byte) 0xFE && bytes[1] == (byte) 0xFF) {
            return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16BE);
        }
        if (bytes.length >= 2 && bytes[0] == (byte) 0xFF && bytes[1] == (byte) 0xFE) {
            return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16LE);
        }
        return new String(bytes, StandardCharsets.UTF_8);
    }

    private static byte[] readAllBytes(Context context, Uri uri) throws IOException {
        try (InputStream is = context.getContentResolver().openInputStream(uri)) {
            if (is == null) {
                throw new IOException("Failed to open document stream for Uri: " + uri);
            }
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int r;
            while ((r = is.read(buf)) != -1) {
                baos.write(buf, 0, r);
            }
            return baos.toByteArray();
        }
    }

    private static String queryDisplayName(Context context, Uri uri) {
        if (context == null || uri == null) {
            return "";
        }
        try (Cursor cursor = context.getContentResolver().query(uri,
                new String[]{OpenableColumns.DISPLAY_NAME}, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                int index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                if (index >= 0) {
                    String name = cursor.getString(index);
                    if (name != null) {
                        return name;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        String path = uri.getPath();
        return path != null ? path : "";
    }
}
