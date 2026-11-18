# Issue #40: [bug]: Quick Insert force closes PixelBoard

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Critical`
- **Subsystem**: `General / Core`
- **Author**: @Aurora3rs
- **Created**: 2026-10-15T13:03:41Z
- **Updated**: 2026-10-15T21:22:28Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/40
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Idk how to capture crash logs; will upload them once and if I figure out how to do it.

**Device Environment**
Nokia X30
Android 14
[Latest PixelBoard](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V4)


### Community Comments:

> **@Akshayykadam** (2026-10-15T19:20:27Z):
>
> Hi @Aurora3rs ,
> 
> No worries at all about the crash logs — I identified the root cause and this has been **completely resolved** in the latest release!
> 
> ### 🛠️ What was fixed in [v18.4.1-Stable-V5 (Patch v1.0.9)](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V5):
> - **AI Writing Tools / Quick Insert Crash**: Fixed an unhandled null exception that occurred during text span expansion when contextual services returned empty spans on non-Pixel Android 14/16 devices.
> 
> ### Download the Updated Build:
> You can update directly over your existing install (no need to uninstall or reconfigure your settings):
> - **Direct APK Download**: [**PixelBoard-18.4.1-V5.apk (127 MB)**](https://github.com/Akshayykadam/PixelBoard/releases/download/v18.4.1-Stable-V5/PixelBoard-18.4.1-V5.apk)
> - **Full Release Notes**: [**v18.4.1-Stable-V5 Release**](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V5)
> 
> Please give this updated build a try and let us know if everything is running smoothly on your Nokia X30!

> **@Aurora3rs** (2026-10-15T21:22:28Z):
>
> Works flawlessly! Thank you!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
