package com.akshaykadam.pixelboard.extension.keyboard;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

@RunWith(RobolectricTestRunner.class)
public class GboardKeyboardRuntimeTest {

    @Test
    public void testSanitizeKeyLabelWithEscapedQuestionMark() {
        Assert.assertEquals("?123", GboardKeyboardRuntime.sanitizeKeyLabel("\\?123"));
        Assert.assertEquals("?123", GboardKeyboardRuntime.sanitizeKeyLabel("\\\\?123"));
        Assert.assertEquals("?123", GboardKeyboardRuntime.sanitizeKeyLabel("\\\\\\?123"));
        Assert.assertEquals("?१२३", GboardKeyboardRuntime.sanitizeKeyLabel("\\?१२३"));
        Assert.assertEquals("?!@#", GboardKeyboardRuntime.sanitizeKeyLabel("\\?!@#"));
        Assert.assertEquals("123؟", GboardKeyboardRuntime.sanitizeKeyLabel("123\\؟"));
        Assert.assertEquals("123؟", GboardKeyboardRuntime.sanitizeKeyLabel("123\\\\؟"));
    }

    @Test
    public void testSanitizeKeyLabelWithCorruptedThemeAttribute() {
        Assert.assertEquals("?", GboardKeyboardRuntime.sanitizeKeyLabel("?attr/"));
        Assert.assertEquals("?foo", GboardKeyboardRuntime.sanitizeKeyLabel("?attr/foo"));
        Assert.assertEquals("?,¿", GboardKeyboardRuntime.sanitizeKeyLabel("?attr/,¿"));
        Assert.assertEquals("? ", GboardKeyboardRuntime.sanitizeKeyLabel("?attr/ "));
    }

    @Test
    public void testSanitizeKeyLabelLeavesNormalStringsUntouched() {
        Assert.assertNull(GboardKeyboardRuntime.sanitizeKeyLabel(null));
        Assert.assertEquals("", GboardKeyboardRuntime.sanitizeKeyLabel(""));
        Assert.assertEquals("?", GboardKeyboardRuntime.sanitizeKeyLabel("?"));
        Assert.assertEquals("a", GboardKeyboardRuntime.sanitizeKeyLabel("a"));
        Assert.assertEquals("?123", GboardKeyboardRuntime.sanitizeKeyLabel("?123"));
        Assert.assertEquals("123", GboardKeyboardRuntime.sanitizeKeyLabel("123"));
        Assert.assertEquals("Space", GboardKeyboardRuntime.sanitizeKeyLabel("Space"));

        String unmodified = "Regular Text";
        Assert.assertSame(unmodified, GboardKeyboardRuntime.sanitizeKeyLabel(unmodified));
    }

    @Test
    public void testSpacebarLabelResolution() {
        android.view.View spaceView = new android.view.View(org.robolectric.RuntimeEnvironment.getApplication());
        spaceView.setContentDescription("space key");

        // When spacebar label is enabled (default), empty label becomes "Space"
        Assert.assertEquals("Space", GboardKeyboardRuntime.sanitizeKeyLabel(spaceView, ""));
        Assert.assertEquals("Space", GboardKeyboardRuntime.sanitizeKeyLabel(spaceView, "   "));

        // Non-space view is left untouched
        android.view.View letterView = new android.view.View(org.robolectric.RuntimeEnvironment.getApplication());
        letterView.setContentDescription("key A");
        Assert.assertEquals("A", GboardKeyboardRuntime.sanitizeKeyLabel(letterView, "A"));
    }
}
