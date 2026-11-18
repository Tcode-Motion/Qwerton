# Issue #123: Bug? Clipboard only kept for 24 hours

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `Extended Clipboard`
- **Author**: @christubuntu
- **Created**: 2026-10-31T08:06:18Z
- **Updated**: 2026-11-10T05:22:42Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/123
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
I've set it to keep history for 30 days, they get deleted after 24 hours. 

<img width="1200" height="2664" alt="Image" src="https://github.com/user-attachments/assets/1540c2fb-c4bd-4e2c-8132-d65836be96f4" />


### Community Comments:

> **@AnhDuck** (2026-11-01T03:35:18Z):
>
> I checked the code for this and couldn't reproduce this bug.
> 
> However, Pixelboard only shows clips from your 5 most recent copies. Once you copy a 6th thing, the oldest one drops off the list. 
> 
> So if you set it to 30 days, you're obviously going to copy more than 5 things in 30 days, and clips disappear over time even though they haven't expired yet.
> 
> I'm opening a fix for this that'll allow you to have 100 copies.

> **@Akshayykadam** (2026-11-10T05:22:42Z):
>
> Hey @christubuntu Thanks for reporting this issue! This has been addressed by @AnhDuck and included in the latest PixelBoard v1.3.4 release.
> 
> You can check out the full release details and download the updated build here:
> 
> [Release Notes (v1.3.4)](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.4)
> [Direct APK Download (PixelBoard-1.3.4.apk)](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.4/PixelBoard-1.3.4.apk)
> 
> Please give this version a try. Thanks for your support!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
