# Issue #26: Emoji size adjust missing and emoji suggestions dull in colour

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @Benestinlinson
- **Created**: 2026-10-13T04:24:27Z
- **Updated**: 2026-10-14T14:19:52Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/26
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
On the Original Gboard, there is a feature for adjusting the emoji size separately from the font size, but on this (Pixelboard v18.4.1) that emoji resize feature is missing. Also the emojis suggestions we get at the top of the keyboard when we type are showing in dull colour or in low brightness, the text is showing correctly but the emojis are in dull colour. But inside the emoji drawer the colours are perfect.


### Community Comments:

> **@Akshayykadam** (2026-10-14T14:19:52Z):
>
> Hi @petyoa,
> 
> Both issues have been fixed in the latest **[PixelBoard v18.4.1-V2 (Patch Bundle v1.0.6)](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V2)**:
> 
> 1. **Emoji Size Slider**: The native interactive slider and live row preview have been restored under **Gboard Settings > Emojis, stickers & GIFs** by overriding the `emoji_scale_supported` flag.
> 2. **Dull/Faded Suggestion Strip Emojis**: We hooked `AutoCenterScaleTextView.onDraw` to guarantee 100% paint opacity (`alpha = 255`) for candidate strip emojis, eliminating the washed-out dimming and matching the emoji drawer.
> 
> Please update to **PixelBoard v18.4.1-V2** and verify!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
