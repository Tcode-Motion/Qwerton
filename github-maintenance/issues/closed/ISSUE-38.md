# Issue #38: Autocorrect still needs to be improved

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @Benestinlinson
- **Created**: 2026-10-15T04:15:19Z
- **Updated**: 2026-10-28T11:11:48Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/38
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Okay, I have now installed the new update of Pixel Board v18.4.1-V3, and the toolbox outdated UI has been fixed with the new latest UI. Also, the word suggestions when we type the first two letters have been fixed, and the emoji suggestions have been fixed as well And also the emoji size slider has been restored and the glide typing has been also improved. And also the autofill toggle inside the toolbox has been also implemented on this update and it is working fine, no problem with that. 

But still the **autocorrect** needs some improvement. When we type a word incorrectly, the keyboard is not automatically correcting it when we tap the space button. Normally the Google keyboard official build will automatically correct the misspelled Learnt words when we click the space button, but the PixelBoard is not autocorrecting the misspelled word. Actually, it is so terrible, like we want to check each and every words by our own  before sending an message, because of this autocorrect failure. So I suggest you to please fix this autocorrect issue on the latest update.


### Community Comments:

> **@Akshayykadam** (2026-10-15T12:44:03Z):
>
> Hi @Benestinlinson! 👋
> 
> Thank you so much for the detailed feedback and for verifying the previous fixes (UI, 2-letter learning, emoji slider, and glide typing)!
> 
> Regarding autocorrect on spacebar tap, this has been overhauled in the new [**PixelBoard v18.4.1-V4 (Patch Bundle v1.0.8)**](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V4) release:
> 
> ### Improvements in V4:
> 1. **Modern Spell Checker & Grammar UI**: We added `GboardSpellCheckerChipsPatch` to hook the spellchecker engine directly, enabling Android 12+ inline red-underline chips, grammar checking, and add-to-dictionary prompts.
> 2. **Autocorrect Trigger Predictors**: We activated Google's Delight5 spatial predictors (`enable_space_transposition_post_correction`, `enable_pk_spatial_model_features`, and `enable_pk_auto_correction_trigger_predictor`) to properly trigger word replacements when tapping space.
> 
> ### Quick Settings Check:
> Please also make sure the native toggle is turned on in your settings:
> - Go to **PixelBoard Settings > Text correction**.
> - Ensure **Auto-correction** (*"Spacebar and punctuation automatically correct mistyped words"*) is toggled **ON**.
> - In device **Settings > System > Languages & input > Spell checker**, ensure **PixelBoard Spell Checker** is selected.
> 
> ### Download the V4 Update:
> - 📥 [**PixelBoard-18.4.1-V4.apk**](https://github.com/Akshayykadam/PixelBoard/releases/download/v18.4.1-Stable-V4/PixelBoard-18.4.1-V4.apk) (~127 MB)
> - 🏷️ [**Release Notes**](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V4)
> 
> Please update to V4, test it out with your typing flow, and let us know if spacebar auto-correction is working smoothly for you now!

> **@Benestinlinson** (2026-10-15T13:18:15Z):
>
> Okay, now I just downloaded the latest version v4 and tested all the new changes and I have noticed some changes and issues. I will write it as a new issue note.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
