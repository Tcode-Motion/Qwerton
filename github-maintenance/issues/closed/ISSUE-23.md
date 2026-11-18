# Issue #23: Localization

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Documentation issue`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @Facy5
- **Created**: 2026-10-12T16:58:10Z
- **Updated**: 2026-10-15T12:51:09Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/23
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Let the community translate the English only strings bring by the application to have seamless experience.


### Community Comments:

> **@Akshayykadam** (2026-10-15T12:51:08Z):
>
> Hi @Facy5! 👋
> 
> Great suggestion! In the latest [**PixelBoard v18.4.1-V4 (Patch Bundle v1.0.8)**](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V4), I have introduced initial native localization for **20+ major languages** (Spanish, French, German, Italian, Portuguese, Russian, Hindi, Japanese, Korean, Chinese, Arabic, Indonesian, Turkish, Vietnamese, Polish, Dutch, Thai, Ukrainian, and more).
> 
> I would **love** community contributions to expand and refine these translations!
> 
> ### How You Can Contribute Translations:
> All customizable PixelBoard strings and settings text are centralized in one simple XML file:
> 📁 [`pixelboard-patches/extensions/extension/src/main/settings-text/gboard_settings_text.xml`](https://github.com/Akshayykadam/PixelBoard/blob/main/pixelboard-patches/extensions/extension/src/main/settings-text/gboard_settings_text.xml)
> 
> To add or improve your language:
> 1. Fork the repo and open `gboard_settings_text.xml`.
> 2. Add your language tag under the corresponding strings like this:
>    ```xml
>    <string name="gboard_patches_rounded_keys_enabled_title">
>        <translation locale="en">Rounded Keys</translation>
>        <translation locale="your_locale_code">Your Translation Here</translation>
>    </string>


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
