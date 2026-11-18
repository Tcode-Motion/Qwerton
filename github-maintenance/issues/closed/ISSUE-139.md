# Issue #139: Symbols key shows “\?123” instead of “?123”

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Compatibility issue`
- **Priority**: `Medium`
- **Subsystem**: `Styling & Keycaps`
- **Author**: @mollyrealized
- **Created**: 2026-11-05T01:31:27Z
- **Updated**: 2026-11-10T05:02:23Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/139
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
The symbols key in the lower left corner of the main keyboard shows a literal backslash: “\\?123” instead of “?123”. Screenshot attached.

\\? is how Android string resources escape a question mark, so it looks like the escape isn’t getting decoded. The “?123” label isn’t in PixelBoard’s own strings, so I’m guessing it’s the stock Gboard string being re-escaped when the patched resources are rebuilt.

**Steps to reproduce:**

1. Open the keyboard in any text field
2. Look at the key in the lower left corner, left of the comma

Expected: **?123**
Actual: **\\?123**

Pixel 9 Pro XL, Android 17


### Community Comments:

> **@Akshayykadam** (2026-11-10T05:02:23Z):
>
> 
> Hi @mollyrealized ,
> 
> Thanks for reporting this issue! This has been addressed and fixed in the latest **PixelBoard v1.3.4** release.
> 
> You can check out the full release details and download the updated build here:
> 
> - [**Release Notes (v1.3.4)**](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.4)
> - [**Direct APK Download (PixelBoard-1.3.4.apk)**](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.4/PixelBoard-1.3.4.apk)
> 
> Thanks for your support!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
