# Issue #74: Non English language voice input broken(at least Amharic)

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @EphremTil17
- **Created**: 2026-10-22T07:41:06Z
- **Updated**: 2026-10-24T06:01:36Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/74
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Using Pixel Launcher instead of Gboard, traditional voice input refuses to enter text for languages other than English. It only works in English.

Tested on voice input with Amharic


### Community Comments:

> **@Akshayykadam** (2026-10-24T06:01:36Z):
>
> Thanks for reporting this! Unfortunately, Amharic voice input depends on Google's underlying speech recognition engine, which doesn't currently support it in this setup. Since PixelBoard relies on Google's existing voice input, I can't add support independently. Thanks for your understanding!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
