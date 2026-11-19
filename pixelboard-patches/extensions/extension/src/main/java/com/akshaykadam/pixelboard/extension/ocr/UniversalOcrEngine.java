package com.akshaykadam.pixelboard.extension.ocr;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;

import com.googlecode.tesseract.android.ResultIterator;
import com.googlecode.tesseract.android.TessBaseAPI;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Universal on-device OCR Engine powered by Tesseract 5.
 * Provides offline optical character recognition across all global scripts:
 * Bengali (বাংলা), Hindi (हिन्दी / Devanagari), Arabic (العربية), English, Spanish, etc.
 */
public final class UniversalOcrEngine {
    private static final String TAG = "UniversalOcrEngine";
    public static final String DEFAULT_LANGUAGES = "ben+hin+ara+eng+spa";

    private static volatile boolean sInitialized = false;

    public static class WordItem {
        public final String text;
        public final Rect rect;
        public final List<Point> cornerPoints;

        public WordItem(String text, Rect rect) {
            this.text = text;
            this.rect = rect != null ? rect : new Rect();
            this.cornerPoints = Collections.unmodifiableList(Arrays.asList(
                    new Point(this.rect.left, this.rect.top),
                    new Point(this.rect.right, this.rect.top),
                    new Point(this.rect.right, this.rect.bottom),
                    new Point(this.rect.left, this.rect.bottom)
            ));
        }
    }

    public static class LineItem {
        public final String text;
        public final Rect rect;
        public final List<Point> cornerPoints;
        public final List<WordItem> words;

        public LineItem(String text, Rect rect, List<WordItem> words) {
            this.text = text;
            this.rect = rect != null ? rect : new Rect();
            this.cornerPoints = Collections.unmodifiableList(Arrays.asList(
                    new Point(this.rect.left, this.rect.top),
                    new Point(this.rect.right, this.rect.top),
                    new Point(this.rect.right, this.rect.bottom),
                    new Point(this.rect.left, this.rect.bottom)
            ));
            this.words = words != null ? words : Collections.<WordItem>emptyList();
        }
    }

    public static class BlockItem {
        public final String text;
        public final Rect rect;
        public final List<Point> cornerPoints;
        public final List<LineItem> lines;

        public BlockItem(String text, Rect rect, List<LineItem> lines) {
            this.text = text;
            this.rect = rect != null ? rect : new Rect();
            this.cornerPoints = Collections.unmodifiableList(Arrays.asList(
                    new Point(this.rect.left, this.rect.top),
                    new Point(this.rect.right, this.rect.top),
                    new Point(this.rect.right, this.rect.bottom),
                    new Point(this.rect.left, this.rect.bottom)
            ));
            this.lines = lines != null ? lines : Collections.<LineItem>emptyList();
        }
    }

    private UniversalOcrEngine() {
    }

    /**
     * Ensures traineddata models are extracted from assets into internal filesDir/tessdata.
     */
    public static synchronized void ensureInitialized(Context context) {
        if (sInitialized || context == null) {
            return;
        }
        try {
            File filesDir = context.getFilesDir();
            File tessDir = new File(filesDir, "tessdata");
            if (!tessDir.exists()) {
                tessDir.mkdirs();
            }

            String[] bundledModels = new String[]{"ben.traineddata", "hin.traineddata", "ara.traineddata", "eng.traineddata", "spa.traineddata"};
            for (String modelName : bundledModels) {
                File targetFile = new File(tessDir, modelName);
                if (!targetFile.exists() || targetFile.length() == 0) {
                    try (InputStream in = context.getAssets().open("tessdata/" + modelName);
                         FileOutputStream out = new FileOutputStream(targetFile)) {
                        byte[] buffer = new byte[8192];
                        int read;
                        while ((read = in.read(buffer)) != -1) {
                            out.write(buffer, 0, read);
                        }
                        out.flush();
                        Log.i(TAG, "Unpacked OCR model: " + modelName + " (" + targetFile.length() + " bytes)");
                    } catch (Throwable t) {
                        Log.d(TAG, "Asset tessdata/" + modelName + " not found or skipped: " + t.getMessage());
                    }
                }
            }
            sInitialized = true;
        } catch (Throwable t) {
            Log.e(TAG, "Failed to initialize UniversalOcrEngine", t);
        }
    }

    /**
     * Resolves the available language combination string from installed models.
     */
    private static String resolveAvailableLanguages(Context context, String requestedLangs) {
        if (context == null) {
            return "eng";
        }
        File tessDir = new File(context.getFilesDir(), "tessdata");
        if (!tessDir.exists()) {
            return "eng";
        }
        String[] targets = (requestedLangs != null && !requestedLangs.trim().isEmpty())
                ? requestedLangs.split("\\+")
                : DEFAULT_LANGUAGES.split("\\+");

        StringBuilder validLangs = new StringBuilder();
        for (String lang : targets) {
            String trimmed = lang.trim();
            if (trimmed.isEmpty()) continue;
            File model = new File(tessDir, trimmed + ".traineddata");
            if (model.exists() && model.length() > 0) {
                if (validLangs.length() > 0) {
                    validLangs.append("+");
                }
                validLangs.append(trimmed);
            }
        }
        return validLangs.length() > 0 ? validLangs.toString() : "eng";
    }

    /**
     * Extracts plain text from the given Bitmap for documents and text selection.
     */
    public static String recognizeText(Context context, Bitmap bitmap, String languages) {
        if (bitmap == null || context == null) {
            return "";
        }
        ensureInitialized(context);
        TessBaseAPI api = new TessBaseAPI();
        try {
            File dataDir = context.getFilesDir();
            String activeLangs = resolveAvailableLanguages(context, languages);
            if (!api.init(dataDir.getAbsolutePath(), activeLangs, TessBaseAPI.OEM_LSTM_ONLY)) {
                Log.w(TAG, "Failed to init TessBaseAPI with " + activeLangs + ", falling back to default");
                if (!api.init(dataDir.getAbsolutePath(), "eng", TessBaseAPI.OEM_LSTM_ONLY)) {
                    return "";
                }
            }
            api.setPageSegMode(TessBaseAPI.PageSegMode.PSM_AUTO);
            api.setImage(bitmap);
            String result = api.getUTF8Text();
            return result != null ? result.trim() : "";
        } catch (Throwable t) {
            Log.e(TAG, "Failed recognizing text from bitmap", t);
            return "";
        } finally {
            try {
                api.recycle();
            } catch (Throwable ignored) {
            }
        }
    }

    /**
     * Extracts full structured OCR blocks, lines, and words with bounding boxes.
     */
    public static List<BlockItem> recognizeBlocks(Context context, Bitmap bitmap, String languages) {
        if (bitmap == null || context == null) {
            return Collections.emptyList();
        }
        ensureInitialized(context);
        TessBaseAPI api = new TessBaseAPI();
        try {
            File dataDir = context.getFilesDir();
            String activeLangs = resolveAvailableLanguages(context, languages);
            if (!api.init(dataDir.getAbsolutePath(), activeLangs, TessBaseAPI.OEM_LSTM_ONLY)) {
                if (!api.init(dataDir.getAbsolutePath(), "eng", TessBaseAPI.OEM_LSTM_ONLY)) {
                    return Collections.emptyList();
                }
            }
            api.setPageSegMode(TessBaseAPI.PageSegMode.PSM_AUTO);
            api.setImage(bitmap);

            // Trigger recognition pass
            api.getHOCRText(0);

            ResultIterator it = api.getResultIterator();
            if (it == null) {
                return Collections.emptyList();
            }

            List<BlockItem> blocks = new ArrayList<>();
            it.begin();

            List<LineItem> currentBlockLines = new ArrayList<>();
            List<WordItem> currentLineWords = new ArrayList<>();
            Rect currentBlockRect = null;
            Rect currentLineRect = null;
            StringBuilder currentBlockText = new StringBuilder();
            StringBuilder currentLineText = new StringBuilder();

            do {
                String wordText = it.getUTF8Text(TessBaseAPI.PageIteratorLevel.RIL_WORD);
                Rect wordRect = it.getBoundingRect(TessBaseAPI.PageIteratorLevel.RIL_WORD);

                if (wordText != null && !wordText.trim().isEmpty() && wordRect != null) {
                    WordItem word = new WordItem(wordText.trim(), wordRect);
                    currentLineWords.add(word);
                    if (currentLineText.length() > 0) {
                        currentLineText.append(" ");
                    }
                    currentLineText.append(word.text);

                    if (currentLineRect == null) {
                        currentLineRect = new Rect(wordRect);
                    } else {
                        currentLineRect.union(wordRect);
                    }
                }

                if (it.isAtFinalElement(TessBaseAPI.PageIteratorLevel.RIL_TEXTLINE, TessBaseAPI.PageIteratorLevel.RIL_WORD)) {
                    if (!currentLineWords.isEmpty()) {
                        LineItem line = new LineItem(currentLineText.toString().trim(), currentLineRect, new ArrayList<>(currentLineWords));
                        currentBlockLines.add(line);
                        if (currentBlockText.length() > 0) {
                            currentBlockText.append("\n");
                        }
                        currentBlockText.append(line.text);

                        if (currentBlockRect == null) {
                            currentBlockRect = new Rect(line.rect);
                        } else {
                            currentBlockRect.union(line.rect);
                        }
                    }
                    currentLineWords.clear();
                    currentLineRect = null;
                    currentLineText.setLength(0);
                }

                if (it.isAtFinalElement(TessBaseAPI.PageIteratorLevel.RIL_BLOCK, TessBaseAPI.PageIteratorLevel.RIL_WORD)) {
                    if (!currentBlockLines.isEmpty()) {
                        BlockItem block = new BlockItem(currentBlockText.toString().trim(), currentBlockRect, new ArrayList<>(currentBlockLines));
                        blocks.add(block);
                    }
                    currentBlockLines.clear();
                    currentBlockRect = null;
                    currentBlockText.setLength(0);
                }

            } while (it.next(TessBaseAPI.PageIteratorLevel.RIL_WORD));

            // Flush any remaining line/block
            if (!currentLineWords.isEmpty()) {
                LineItem line = new LineItem(currentLineText.toString().trim(), currentLineRect, new ArrayList<>(currentLineWords));
                currentBlockLines.add(line);
                if (currentBlockText.length() > 0) {
                    currentBlockText.append("\n");
                }
                currentBlockText.append(line.text);
                if (currentBlockRect == null) {
                    currentBlockRect = new Rect(line.rect);
                } else {
                    currentBlockRect.union(line.rect);
                }
            }
            if (!currentBlockLines.isEmpty()) {
                BlockItem block = new BlockItem(currentBlockText.toString().trim(), currentBlockRect, new ArrayList<>(currentBlockLines));
                blocks.add(block);
            }

            Log.i(TAG, "Recognized " + blocks.size() + " text blocks with language " + activeLangs);
            return blocks;

        } catch (Throwable t) {
            Log.e(TAG, "Failed recognizing blocks from bitmap", t);
            return Collections.emptyList();
        } finally {
            try {
                api.recycle();
            } catch (Throwable ignored) {
            }
        }
    }
}
