package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;

@RunWith(RobolectricTestRunner.class)
public final class GboardSpacebarSettingsTest {

    @Test
    public void spacebarLabelIsOnByDefault() {
        Context context = RuntimeEnvironment.getApplication();
        SharedPreferences preferences = GboardPatchesSettings.preferences(context);
        preferences.edit().clear().commit();

        Assert.assertTrue(GboardSpacebarSettings.readLabelEnabled(preferences));
        Assert.assertTrue(GboardSpacebarSettings.isSpacebarLabelEnabled());
        Assert.assertTrue(GboardSpacebarSettings.readLabelEnabled(null));
    }

    @Test
    public void spacebarLongPressLanguageIsOnByDefault() {
        Context context = RuntimeEnvironment.getApplication();
        SharedPreferences preferences = GboardPatchesSettings.preferences(context);
        preferences.edit().clear().commit();

        Assert.assertTrue(GboardSpacebarSettings.readLongPressLanguageEnabled(preferences));
        Assert.assertTrue(GboardSpacebarSettings.isLongPressLanguageEnabled());
        Assert.assertTrue(GboardSpacebarSettings.readLongPressLanguageEnabled(null));
    }

    @Test
    public void spacebarLabelToggleCanBeToggled() {
        Context context = RuntimeEnvironment.getApplication();
        SharedPreferences preferences = GboardPatchesSettings.preferences(context);

        Assert.assertTrue(GboardSpacebarSettings.writeLabelEnabled(preferences, false));
        Assert.assertFalse(GboardSpacebarSettings.readLabelEnabled(preferences));
        Assert.assertFalse(GboardSpacebarSettings.isSpacebarLabelEnabled());

        Assert.assertTrue(GboardSpacebarSettings.writeLabelEnabled(preferences, true));
        Assert.assertTrue(GboardSpacebarSettings.readLabelEnabled(preferences));
        Assert.assertTrue(GboardSpacebarSettings.isSpacebarLabelEnabled());
    }

    @Test
    public void spacebarLongPressToggleCanBeToggled() {
        Context context = RuntimeEnvironment.getApplication();
        SharedPreferences preferences = GboardPatchesSettings.preferences(context);

        Assert.assertTrue(GboardSpacebarSettings.writeLongPressLanguageEnabled(preferences, false));
        Assert.assertFalse(GboardSpacebarSettings.readLongPressLanguageEnabled(preferences));
        Assert.assertFalse(GboardSpacebarSettings.isLongPressLanguageEnabled());

        Assert.assertTrue(GboardSpacebarSettings.writeLongPressLanguageEnabled(preferences, true));
        Assert.assertTrue(GboardSpacebarSettings.readLongPressLanguageEnabled(preferences));
        Assert.assertTrue(GboardSpacebarSettings.isLongPressLanguageEnabled());
    }
}
