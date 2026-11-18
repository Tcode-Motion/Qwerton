/*
 * PixelBoard - Gboard Enhancement Mod
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 */
package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;

import java.lang.reflect.Method;

/**
 * Settings for spacebar appearance and interaction:
 * 1. Spacebar label toggle: whether "Space" is visibly printed on the spacebar (default: true).
 * 2. Spacebar long-press language picker: whether holding the spacebar triggers the language switcher/download dialog (default: true).
 */
public final class GboardSpacebarSettings {
    public static final String PREF_KEY_SPACEBAR_LABEL_ENABLED = "pref_spacebar_label_enabled";
    public static final boolean DEFAULT_SPACEBAR_LABEL_ENABLED = true;

    public static final String PREF_KEY_SPACEBAR_LONG_PRESS_LANGUAGE = "pref_spacebar_long_press_language";
    public static final boolean DEFAULT_SPACEBAR_LONG_PRESS_LANGUAGE = true;

    private static volatile Method currentApplication;

    private GboardSpacebarSettings() {
    }

    public static boolean readLabelEnabled(SharedPreferences preferences) {
        if (preferences == null) {
            return DEFAULT_SPACEBAR_LABEL_ENABLED;
        }
        return preferences.getBoolean(PREF_KEY_SPACEBAR_LABEL_ENABLED, DEFAULT_SPACEBAR_LABEL_ENABLED);
    }

    public static boolean writeLabelEnabled(SharedPreferences preferences, boolean enabled) {
        if (preferences == null) {
            return false;
        }
        return preferences.edit().putBoolean(PREF_KEY_SPACEBAR_LABEL_ENABLED, enabled).commit();
    }

    public static boolean isSpacebarLabelEnabled() {
        try {
            Context context = applicationContext();
            if (context == null) {
                return DEFAULT_SPACEBAR_LABEL_ENABLED;
            }
            return readLabelEnabled(GboardPatchesSettings.preferences(context));
        } catch (Throwable throwable) {
            return DEFAULT_SPACEBAR_LABEL_ENABLED;
        }
    }

    public static boolean readLongPressLanguageEnabled(SharedPreferences preferences) {
        if (preferences == null) {
            return DEFAULT_SPACEBAR_LONG_PRESS_LANGUAGE;
        }
        return preferences.getBoolean(PREF_KEY_SPACEBAR_LONG_PRESS_LANGUAGE, DEFAULT_SPACEBAR_LONG_PRESS_LANGUAGE);
    }

    public static boolean writeLongPressLanguageEnabled(SharedPreferences preferences, boolean enabled) {
        if (preferences == null) {
            return false;
        }
        return preferences.edit().putBoolean(PREF_KEY_SPACEBAR_LONG_PRESS_LANGUAGE, enabled).commit();
    }

    public static boolean isLongPressLanguageEnabled() {
        try {
            Context context = applicationContext();
            if (context == null) {
                return DEFAULT_SPACEBAR_LONG_PRESS_LANGUAGE;
            }
            return readLongPressLanguageEnabled(GboardPatchesSettings.preferences(context));
        } catch (Throwable throwable) {
            return DEFAULT_SPACEBAR_LONG_PRESS_LANGUAGE;
        }
    }

    private static Context applicationContext() {
        try {
            Method method = currentApplication;
            if (method == null) {
                method = Class.forName("android.app.ActivityThread").getMethod("currentApplication");
                currentApplication = method;
            }
            Object application = method.invoke(null);
            return application instanceof Context ? (Context) application : null;
        } catch (Throwable throwable) {
            return null;
        }
    }
}
