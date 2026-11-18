# Issue #91: no personal dictionary possibility

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Documentation issue`
- **Priority**: `Low`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @Neuker1984
- **Created**: 2026-10-25T06:29:33Z
- **Updated**: 2026-10-25T11:49:00Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/91
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi, it's honestly kinda useless if there us no possibility for personal dictionary inside the app, I have it in the settings se to use phone's internal (Gboard) spell check and dictionary but that doesn't work either.. 


### Community Comments:

> **@akashmahedy** (2026-10-25T08:20:03Z):
>
> Found a specific cause in **v1.3.1 (Gboard 18.5.3 base)**: the settings cleanup uses old resource IDs to identify Help/Rate entries. In this APK:
> 
> - `0x7f140a6e` = `settings_header_dictionary`, but the patch treats it as Help.
> - `0x7f140a77` = `settings_header_physical_keyboard`, but the patch treats it as Rate.
> 
> The native dictionary screen, word editor and permissions are still packaged; the menu entries are being deleted.
> 
> **Suggested complete fix:**
> 1. In [GboardPatchesSettingsPatch.kt](https://github.com/Akshayykadam/PixelBoard/blob/92714073a6344b1c712dfd4917cc941dbac3df2b/pixelboard-patches/patches/src/main/kotlin/com/akshaykadam/pixelboard/patches/gboard/shared/GboardPatchesSettingsPatch.kt#L172-L203), remove the raw numeric-ID checks and the broad “fragmentless entry after About” removal rule.
> 2. Resolve each `@string/...` key against the **current base APK's default strings**. Remove only actual promotional entries: `RateUsPreference`, `settings_header_rate_us`, and `settings_header_help_and_feedback`. Preserve other entries.
> 3. Rebuild from the original base APK, retaining **Dictionary → Personal dictionary** and its existing `LatinDictionarySettingsFragment` / `PersonalDictionaryPreference` implementation. No new dictionary engine is needed.
> 4. Add a regression check for **both settings XMLs**: Dictionary and Physical keyboard survive; actual Rate/Help entries are removed. On-device, add a word + shortcut and verify suggestions after restarting the keyboard.
> 
> The ID collision and retained dictionary implementation were confirmed by static inspection of the published 1.3.1 APK. A rebuilt fix has **not** yet been tested on Android. Heads-up @Akshayykadam.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
