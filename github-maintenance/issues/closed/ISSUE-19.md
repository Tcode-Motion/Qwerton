# Issue #19: [feature]: Add OCR/Scan Text feature

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @Aurora3rs
- **Created**: 2026-10-12T13:24:14Z
- **Updated**: 2026-10-15T12:39:14Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/19
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
No description provided.


### Community Comments:

> **@Akshayykadam** (2026-10-14T14:40:37Z):
>
> Hi @Aurora3rs,
> 
> Thanks for the request! 
> 
> Gboard's native **Scan Text (OCR)** tool is present in the base APK, but like several other features, it remains inactive because the renamed package doesn't receive Google's server-side Phenotype config (it is gated behind the `enable_ocr` flag).
> 
> I will investigate enabling the OCR / Scan Text feature and aim to include it in an upcoming update!

> **@Aurora3rs** (2026-10-14T15:16:25Z):
>
> Okay. Thanks for the reply, and for your efforts. Appreciate it! 

> **@Akshayykadam** (2026-10-15T12:39:14Z):
>
> Hi @Aurora3rs!
> 
> OCR support is now implemented in the latest [PixelBoard v18.4.1-V4](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V4)
> 
> Closing this as completed!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
