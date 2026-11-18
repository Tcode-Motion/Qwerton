# Issue #89: [bug]: Pressing Shift key doesn't change between Lowercase/Uppercase if more than 1 word are selected/highlighted

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @Aurora3rs
- **Created**: 2026-10-24T21:06:52Z
- **Updated**: 2026-10-25T15:13:54Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/89
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
**How to reproduce**
1. Select/Highlight more than 1 word (e.g., 3 words).
2. Press Shift key (⬆) to change between Uppercase/Lowercase.
3. It doesn't work.
4. Select Normal Gboard and Repeat Steps 1-2, and it works.

_screen recording for reference_
https://github.com/user-attachments/assets/85c07708-d46b-4864-ba50-df7fd55ca45f




### Community Comments:

> **@Akshayykadam** (2026-10-25T15:13:54Z):
>
> Hey @Aurora3rs,
> 
> Thank you for reporting this and providing the screen recording!
> 
> This issue has been resolved in the new **[PixelBoard v1.3.2](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.2)** release.
> 
> ### Root Cause
> The experimental AI Writing Tools selection helper (`writing_helper_on_selected_text`) was intercepting multi-word highlighted text sessions to prepare writing tools, which inadvertently hijacked the standard Shift key capitalization cycling (lowercase ➔ Title Case ➔ UPPERCASE).
> 
> We have resolved this in v1.3.2, and it has been verified and tested across multiple apps and search bars, including:
> - **Google Chrome**
> - **Google Maps**
> - **Amazon Search**
> - **Zomato Search**
> 
> ### How to update:
> - **Direct APK Download**: [PixelBoard-1.3.2.apk](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.2/PixelBoard-1.3.2.apk)
> - **Morphe Patch Bundle**: [patches-1.3.2.mpp](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.2/patches-1.3.2.mpp)
> 
> Please update to **v1.3.2** and verify if multi-word Shift capitalization is working smoothly for you!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
