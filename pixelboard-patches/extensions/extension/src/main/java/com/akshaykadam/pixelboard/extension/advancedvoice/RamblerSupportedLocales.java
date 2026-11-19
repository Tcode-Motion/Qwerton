package com.akshaykadam.pixelboard.extension.advancedvoice;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Defines the set of locales for which Gboard's Rambler/NGA voice pipeline has
 * on-device SODA models. Any locale NOT in this set is routed to STANDARD mode
 * (Android SpeechRecognizer with EXTRA_LANGUAGE = keyboard locale) so that the
 * user's chosen language produces native-script output instead of a Romanized
 * cloud-ASR fallback that uses the device system locale.
 *
 * Update this list whenever Google ships a new SODA on-device language pack.
 */
public final class RamblerSupportedLocales {

    /**
     * BCP-47 primary language subtags (lowercase) with on-device SODA models in Gboard 18.x.
     * Only the primary language subtag is compared (e.g. "en" matches "en-US", "en-GB").
     */
    private static final Set<String> SODA_LANGUAGE_TAGS = Collections.unmodifiableSet(
            new HashSet<String>(Arrays.asList(
                    "en",   // English  — on-device SODA
                    "de",   // German   — on-device SODA
                    "fr",   // French   — on-device SODA
                    "it",   // Italian  — on-device SODA
                    "ja",   // Japanese — on-device SODA
                    "es"    // Spanish  — on-device SODA
            )));

    private RamblerSupportedLocales() {
    }

    /**
     * Returns {@code true} when {@code locale} has an on-device SODA model and
     * the NGA/Rambler pipeline can produce native-script output for it.
     * Returns {@code false} for any language not in the SODA set (Bengali, Hindi,
     * Arabic, Turkish, Portuguese, etc.), which should fall back to STANDARD mode.
     *
     * @param locale the active keyboard input locale; {@code null} is treated as unsupported
     */
    public static boolean isSupported(Locale locale) {
        if (locale == null) {
            return false;
        }
        String language = locale.getLanguage();
        if (language == null || language.isEmpty()) {
            return false;
        }
        return SODA_LANGUAGE_TAGS.contains(language.toLowerCase(Locale.ROOT));
    }

    /**
     * Convenience overload accepting a BCP-47 language tag string such as "bn-BD" or "hi-IN".
     * Only the primary language subtag is checked.
     *
     * @param localeTag BCP-47 tag; {@code null} or empty is treated as unsupported
     */
    public static boolean isSupportedTag(String localeTag) {
        if (localeTag == null || localeTag.isEmpty()) {
            return false;
        }
        int dashIndex = localeTag.indexOf('-');
        String primary = (dashIndex > 0 ? localeTag.substring(0, dashIndex) : localeTag)
                .toLowerCase(Locale.ROOT);
        return SODA_LANGUAGE_TAGS.contains(primary);
    }
}
