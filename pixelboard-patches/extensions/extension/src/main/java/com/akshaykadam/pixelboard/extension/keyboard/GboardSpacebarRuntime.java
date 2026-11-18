/*
 * PixelBoard - Gboard Enhancement Mod
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 */
package com.akshaykadam.pixelboard.extension.keyboard;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;

import com.akshaykadam.pixelboard.extension.settings.GboardSpacebarSettings;

/**
 * Runtime controller for spacebar label display and press-and-hold interactions.
 */
public final class GboardSpacebarRuntime {
    private static final String SPACE_LABEL = "Space";

    private GboardSpacebarRuntime() {
    }

    /**
     * Determines whether the given view or key represents the keyboard spacebar.
     */
    public static boolean isSpaceKey(Object view, CharSequence text) {
        if (!(view instanceof View)) {
            return false;
        }
        View v = (View) view;
        CharSequence desc = v.getContentDescription();
        if (desc != null) {
            String descStr = desc.toString().toLowerCase();
            if (descStr.contains("space")) {
                return true;
            }
        }
        try {
            int id = v.getId();
            if (id != View.NO_ID && v.getResources() != null) {
                String entry = v.getResources().getResourceEntryName(id).toLowerCase();
                if (entry.contains("space")) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
        }

        // Check parent view container (e.g. SoftKeyView)
        if (v.getParent() instanceof View) {
            View parent = (View) v.getParent();
            CharSequence parentDesc = parent.getContentDescription();
            if (parentDesc != null && parentDesc.toString().toLowerCase().contains("space")) {
                return true;
            }
            try {
                int parentId = parent.getId();
                if (parentId != View.NO_ID && parent.getResources() != null) {
                    String parentEntry = parent.getResources().getResourceEntryName(parentId).toLowerCase();
                    if (parentEntry.contains("space")) {
                        return true;
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        return false;
    }

    /**
     * Resolves the text label to display on the spacebar based on user preference.
     * Default: Displays "Space" when enabled.
     * When disabled: Displays an empty blank string.
     */
    public static CharSequence resolveSpacebarLabel(Object view, CharSequence originalText) {
        if (!isSpaceKey(view, originalText)) {
            return originalText;
        }

        boolean labelEnabled = GboardSpacebarSettings.isSpacebarLabelEnabled();
        if (labelEnabled) {
            if (originalText == null || originalText.toString().trim().isEmpty()) {
                return SPACE_LABEL;
            }
            return originalText;
        } else {
            if (SPACE_LABEL.equalsIgnoreCase(String.valueOf(originalText))) {
                return "";
            }
            return originalText;
        }
    }

    /**
     * Attaches a long-press listener to the spacebar to enable language switching & downloading.
     * Note: Normal taps are NOT intercepted, guaranteeing regular space character insertion.
     */
    public static void attachSpacebarInteractions(Object view) {
        if (!(view instanceof View)) {
            return;
        }
        View v = (View) view;
        if (!isSpaceKey(v, null)) {
            return;
        }

        if (GboardSpacebarSettings.isLongPressLanguageEnabled()) {
            View.OnLongClickListener listener = target -> handleSpacebarLongPress(target);
            v.setOnLongClickListener(listener);
            if (v.getParent() instanceof View) {
                ((View) v.getParent()).setOnLongClickListener(listener);
            }
        }
    }

    /**
     * Handles long-press on the spacebar: performs haptic feedback and displays the language switcher / downloader.
     */
    public static boolean handleSpacebarLongPress(View v) {
        if (v == null) {
            return false;
        }
        Context context = v.getContext();
        if (context == null) {
            return false;
        }

        try {
            v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
        } catch (Throwable ignored) {
        }

        showLanguagePickerOrDownloadDialog(v, context);
        return true;
    }

    /**
     * Shows a language picker dialog or launches the language settings screen.
     */
    public static void showLanguagePickerOrDownloadDialog(View anchor, Context context) {
        try {
            InputMethodManager imm = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);

            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Languages");

            String[] options = new String[] {
                "Switch Language / Keyboard",
                "Add or Download Languages..."
            };

            builder.setItems(options, (dialog, which) -> {
                if (which == 0) {
                    if (imm != null) {
                        imm.showInputMethodPicker();
                    }
                } else if (which == 1) {
                    openLanguageDownloadSettings(context);
                }
            });

            builder.setNegativeButton(android.R.string.cancel, null);
            AlertDialog dialog = builder.create();

            if (anchor != null && anchor.getWindowToken() != null && dialog.getWindow() != null) {
                dialog.getWindow().getAttributes().token = anchor.getWindowToken();
                dialog.getWindow().setType(WindowManager.LayoutParams.TYPE_APPLICATION_ATTACHED_DIALOG);
            }

            dialog.show();
        } catch (Throwable t) {
            // Direct fallback: invoke system input method picker or open language settings
            try {
                InputMethodManager imm = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
                if (imm != null) {
                    imm.showInputMethodPicker();
                } else {
                    openLanguageDownloadSettings(context);
                }
            } catch (Throwable ignored) {
                openLanguageDownloadSettings(context);
            }
        }
    }

    /**
     * Opens Gboard's language selection settings fragment, allowing users to search, add,
     * and download language packs directly.
     */
    public static void openLanguageDownloadSettings(Context context) {
        try {
            Intent intent = new Intent();
            intent.setClassName(context.getPackageName(), "com.google.android.apps.inputmethod.latin.preference.SettingsActivity");
            intent.putExtra(":android:show_fragment", "com.google.android.apps.inputmethod.libs.languageselection.preference.LanguageSettingFragment");
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } catch (Throwable t) {
            try {
                Intent fallback = new Intent();
                fallback.setClassName(context.getPackageName(), "com.google.android.apps.inputmethod.latin.preference.SettingsActivity");
                fallback.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(fallback);
            } catch (Throwable ignored) {
            }
        }
    }
}
