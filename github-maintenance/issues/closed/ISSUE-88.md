# Issue #88: [bug]: Rambler Animation Issue

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @Aurora3rs
- **Created**: 2026-10-24T20:55:35Z
- **Updated**: 2026-10-25T06:00:34Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/88
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Rambler animation gets stuck, and is displayed on-top of Toolbar actions/tools/icons, when Pixelboard closes while Rambler is still active.

**How to reproduce**
1. Click on Rambler voice typing.
2. Close keyboard (press back/swipe back)
3. Open keyboard again, and Rambler animation covers all Toolbar icons.

 _**screen recording for more comprehension**_
https://github.com/user-attachments/assets/04489f6e-e298-4673-81e3-5622a0f264cf

**Additional info**
I noticed this bug as from either [this update](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.0), or [this update](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.2.0), but unfortunately I didn't have time back then to report the issue. Also, check if this is Gboard issue, instead of a Pixelboard issue, because it might be.


### Community Comments:

> **@Akshayykadam** (2026-10-25T06:00:34Z):
>
> Hi @Aurora3rs , I have confirmed that this issue also exists in Gboard version 18.5.3.99, so it appears to be an upstream bug. Hopefully, Google addresses this in a future update.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
