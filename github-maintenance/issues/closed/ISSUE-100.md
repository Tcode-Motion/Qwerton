# Issue #100: Unable to use other AI Inferences on Pixel 10 Pro XL

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @jash-jash3
- **Created**: 2026-10-25T22:03:41Z
- **Updated**: 2026-10-28T05:48:39Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/100
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
I recently updated PixelBoard to the newest version and now I am unable to select what inference to use for AI writing tools and voice typing. It simply doesn't give me the option anymore. Is there a fix?


### Community Comments:

> **@Akshayykadam** (2026-10-28T05:48:39Z):
>
> Hi @jash-jash3,
> 
> This change is intentional. The AI inference selector was removed because the alternative on-device backends (`AICore` and `Astrea`) were extremely unreliable across different devices and OS builds frequently causing dropped requests, timeouts, and "can't use writing tools at the moment" errors.
> 
> To guarantee stability, PixelBoard now defaults exclusively to Google Cloud Server inference (`GBOARD_SERVER`), which provides consistent, error-free performance for both AI writing tools and voice typing.
> 
> If Google's on-device inference APIs become more mature and stable in future Gboard updates, we may revisit adding on-device options back. Thanks for your understanding!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
