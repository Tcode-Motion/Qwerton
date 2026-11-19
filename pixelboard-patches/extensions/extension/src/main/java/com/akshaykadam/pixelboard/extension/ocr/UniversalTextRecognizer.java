package com.akshaykadam.pixelboard.extension.ocr;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 * Universal text recognizer proxy that wraps Google ML Kit.
 * When stock ML Kit fails or returns 0 text blocks (e.g. for non-Latin scripts such as
 * Bengali, Hindi, Arabic), it falls back seamlessly to the on-device UniversalOcrEngine.
 */
public final class UniversalTextRecognizer {
    private static final String TAG = "UniversalTextRecognizer";
    private static final Executor sBackgroundExecutor = Executors.newSingleThreadExecutor();

    private UniversalTextRecognizer() {
    }

    private static Context resolveApplicationContext() {
        try {
            Class<?> atClass = Class.forName("android.app.ActivityThread");
            Method m = atClass.getMethod("currentApplication");
            return (Context) m.invoke(null);
        } catch (Throwable t) {
            Log.w(TAG, "Unable to reflect currentApplication", t);
            return null;
        }
    }

    /**
     * Intercepts Laait.b(Laahs) and returns a Task<Text> (mek).
     */
    public static Object process(final Object recognizer, final Object inputImage) {
        final Bitmap bmp = extractBitmap(inputImage);
        final Context context = resolveApplicationContext();
        final Class<?> mepClass;
        try {
            mepClass = Class.forName("mep");
        } catch (ClassNotFoundException e) {
            Log.e(TAG, "Failed finding ML Kit mep task class", e);
            return callStockJf(recognizer, inputImage);
        }

        // If no stock recognizer, or if bitmap extraction failed, run fallback or stock
        if (recognizer == null || bmp == null) {
            return runDirectOcrTask(bmp, context, mepClass);
        }

        try {
            // First call stock recognizer (jf) to see if it can handle Latin text
            final Object stockTask = callStockJf(recognizer, inputImage);
            if (stockTask == null) {
                return runDirectOcrTask(bmp, context, mepClass);
            }

            // Create a bridge task completion source (Lmep)
            final Object bridgeMep = mepClass.getDeclaredConstructor().newInstance();
            final Method mepSetResult = mepClass.getMethod("q", Object.class);

            sBackgroundExecutor.execute(new Runnable() {
                @Override
                public void run() {
                    try {
                        // Wait a short time for stock task to complete
                        Method isComplete = stockTask.getClass().getMethod("g");
                        Method isSuccessful = stockTask.getClass().getMethod("f");
                        Method getResult = stockTask.getClass().getMethod("e");

                        int waitCount = 0;
                        while (waitCount < 40 && !((Boolean) isComplete.invoke(stockTask))) {
                            Thread.sleep(25);
                            waitCount++;
                        }

                        if ((Boolean) isSuccessful.invoke(stockTask)) {
                            Object resultText = getResult.invoke(stockTask);
                            if (resultText != null) {
                                Method getBlocks = resultText.getClass().getMethod("a");
                                List<?> blocks = (List<?>) getBlocks.invoke(resultText);
                                if (blocks != null && !blocks.isEmpty()) {
                                    // Stock ML Kit succeeded and found text!
                                    Log.d(TAG, "Stock ML Kit successfully recognized " + blocks.size() + " blocks");
                                    mepSetResult.invoke(bridgeMep, resultText);
                                    return;
                                }
                            }
                        }

                        // Stock returned empty or failed -> Run Universal OCR (Bengali/Hindi/Arabic/etc.)
                        Log.i(TAG, "Stock ML Kit found no text. Running Universal OCR engine (Bengali/Hindi/Arabic/etc.)...");
                        Object fallbackText = buildMlkitTextFromOcr(bmp, context);
                        mepSetResult.invoke(bridgeMep, fallbackText);

                    } catch (Throwable t) {
                        Log.w(TAG, "Error in OCR execution bridge", t);
                        try {
                            Object fallbackText = buildMlkitTextFromOcr(bmp, context);
                            mepSetResult.invoke(bridgeMep, fallbackText);
                        } catch (Throwable ignored) {
                        }
                    }
                }
            });

            return bridgeMep;

        } catch (Throwable t) {
            Log.e(TAG, "Failed hooking stock process", t);
            return runDirectOcrTask(bmp, context, mepClass);
        }
    }

    private static Object callStockJf(Object recognizer, Object inputImage) {
        if (recognizer == null || inputImage == null) return null;
        try {
            Method m = null;
            for (Method method : recognizer.getClass().getMethods()) {
                if ("jf".equals(method.getName()) && method.getParameterTypes().length == 1) {
                    m = method;
                    break;
                }
            }
            if (m == null) {
                for (Method method : recognizer.getClass().getDeclaredMethods()) {
                    if ("jf".equals(method.getName()) && method.getParameterTypes().length == 1) {
                        m = method;
                        break;
                    }
                }
            }
            if (m != null) {
                m.setAccessible(true);
                return m.invoke(recognizer, inputImage);
            }
            return null;
        } catch (Throwable t) {
            Log.w(TAG, "Stock jf call failed", t);
            return null;
        }
    }

    private static Object runDirectOcrTask(final Bitmap bmp, final Context context, final Class<?> mepClass) {
        try {
            final Object mep = mepClass.getDeclaredConstructor().newInstance();
            final Method mepSetResult = mepClass.getMethod("q", Object.class);
            sBackgroundExecutor.execute(new Runnable() {
                @Override
                public void run() {
                    try {
                        Object text = buildMlkitTextFromOcr(bmp, context);
                        mepSetResult.invoke(mep, text);
                    } catch (Throwable t) {
                        Log.e(TAG, "Failed running direct OCR task", t);
                    }
                }
            });
            return mep;
        } catch (Throwable t) {
            Log.e(TAG, "Failed creating direct OCR task", t);
            return null;
        }
    }

    private static Bitmap extractBitmap(Object inputImage) {
        if (inputImage == null) return null;
        try {
            Field f = inputImage.getClass().getDeclaredField("a");
            f.setAccessible(true);
            return (Bitmap) f.get(inputImage);
        } catch (Throwable t) {
            Log.w(TAG, "Failed extracting bitmap from InputImage", t);
            return null;
        }
    }

    private static Object buildMlkitTextFromOcr(Bitmap bmp, Context context) {
        if (bmp == null || context == null) {
            return createEmptyMlkitText();
        }
        try {
            List<UniversalOcrEngine.BlockItem> ocrBlocks =
                    UniversalOcrEngine.recognizeBlocks(context, bmp, UniversalOcrEngine.DEFAULT_LANGUAGES);

            if (ocrBlocks == null || ocrBlocks.isEmpty()) {
                return createEmptyMlkitText();
            }

            Class<?> elementClass = Class.forName("aahx");
            Class<?> lineClass = Class.forName("aahw");
            Class<?> blockClass = Class.forName("aahy");
            Class<?> textClass = Class.forName("aaem");

            Constructor<?> elemCtor = elementClass.getDeclaredConstructor(
                    String.class, Rect.class, List.class, String.class);
            Constructor<?> lineCtor = lineClass.getDeclaredConstructor(
                    String.class, Rect.class, List.class, String.class, List.class, float.class);
            Constructor<?> blockCtor = blockClass.getDeclaredConstructor(
                    String.class, Rect.class, List.class, String.class, List.class);
            Constructor<?> textCtor = textClass.getDeclaredConstructor(List.class);

            elemCtor.setAccessible(true);
            lineCtor.setAccessible(true);
            blockCtor.setAccessible(true);
            textCtor.setAccessible(true);

            List<Object> mlkitBlocks = new ArrayList<>();
            for (UniversalOcrEngine.BlockItem bItem : ocrBlocks) {
                List<Object> mlkitLines = new ArrayList<>();
                for (UniversalOcrEngine.LineItem lItem : bItem.lines) {
                    List<Object> mlkitWords = new ArrayList<>();
                    for (UniversalOcrEngine.WordItem wItem : lItem.words) {
                        Object elem = elemCtor.newInstance(
                                wItem.text,
                                wItem.rect,
                                wItem.cornerPoints,
                                "und"
                        );
                        mlkitWords.add(elem);
                    }
                    Object line = lineCtor.newInstance(
                            lItem.text,
                            lItem.rect,
                            lItem.cornerPoints,
                            "und",
                            mlkitWords,
                            1.0f
                    );
                    mlkitLines.add(line);
                }
                Object block = blockCtor.newInstance(
                        bItem.text,
                        bItem.rect,
                        bItem.cornerPoints,
                        "und",
                        mlkitLines
                );
                mlkitBlocks.add(block);
            }

            return textCtor.newInstance(mlkitBlocks);

        } catch (Throwable t) {
            Log.e(TAG, "Failed creating ML Kit Text instance from OCR blocks", t);
            return createEmptyMlkitText();
        }
    }

    private static Object createEmptyMlkitText() {
        try {
            Class<?> textClass = Class.forName("aaem");
            Constructor<?> textCtor = textClass.getDeclaredConstructor(List.class);
            textCtor.setAccessible(true);
            return textCtor.newInstance(Collections.emptyList());
        } catch (Throwable t) {
            Log.w(TAG, "Failed creating empty ML Kit Text", t);
            return null;
        }
    }
}
