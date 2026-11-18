package com.akshaykadam.pixelboard.extension.keyboard;

public final class GboardKeyboardRuntime {
    private GboardKeyboardRuntime() {}

    /**
     * Sanitizes softkey labels at runtime (single-argument overload for tests and general use).
     */
    public static CharSequence sanitizeKeyLabel(CharSequence text) {
        return sanitizeKeyLabel(null, text);
    }

    /**
     * Sanitizes and resolves softkey labels at runtime.
     * 1. Spacebar handling: resolves label to "Space" (when enabled) or blank (when disabled),
     *    and registers the press-and-hold language switching/downloading listener.
     * 2. Question mark symbol sanitization: strips escaping backslashes from question marks
     *    (e.g. "\?123" -> "?123", "\\?123" -> "?123", "\123؟" -> "123؟") that arise from AAPT/ARSCLib
     *    XML attribute escaping or on-device layout caches, and recovers question mark keys corrupted into
     *    theme attribute placeholders (e.g. "?attr/" -> "?").
     */
    public static CharSequence sanitizeKeyLabel(Object view, CharSequence text) {
        CharSequence resolved = text;
        if (view != null && GboardSpacebarRuntime.isSpaceKey(view, text)) {
            resolved = GboardSpacebarRuntime.resolveSpacebarLabel(view, text);
            GboardSpacebarRuntime.attachSpacebarInteractions(view);
        }

        if (resolved == null || resolved.length() == 0) {
            return resolved;
        }
        String s = resolved.toString();
        String result = s;
        if (result.contains("?attr/")) {
            result = result.replace("?attr/", "?");
        }
        if (result.indexOf('\\') != -1 && (result.contains("\\?") || result.contains("\\\u061f"))) {
            result = result.replaceAll("\\\\+(\\?|\\u061f)", "$1");
        }
        return result.equals(s) ? resolved : result;
    }
}
