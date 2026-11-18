# Issue #32: Restore native inline password autofill suggestions

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @dvvmvp
- **Created**: 2026-10-14T13:02:38Z
- **Updated**: 2026-10-14T14:19:10Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/32
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
**Summary**
Please restore or ensure support for Android's native inline password autofill behaviour, as seen with Gboard. Saved password suggestions should appear in the keyboard suggestion strip or directly above the keys, rather than only in a separate drop-down beneath the focused field.

**Expected behaviour**
When a password manager offers saved credentials for a login field, PixelBoard should display them inline with the keyboard, similar to Gboard.

**Actual behaviour**
Password suggestions appear as a separate drop-down below the input field, rather than inline with the keyboard as they do with Gboard.

**Suggested investigation**
- Check whether PixelBoard declares support for Android inline autofill suggestions in its input method service configuration.
- Check the inline suggestion request and response callbacks, including onCreateInlineSuggestionsRequest() and onInlineSuggestionsResponse(), where applicable.
- Test with compatible password managers on supported Android versions.

Android's inline autofill experience depends on support from both the keyboard and the password manager. The aim is to restore the standard Gboard-style experience while retaining the system drop-down fallback when inline suggestions are unavailable.


### Community Comments:

> **@Akshayykadam** (2026-10-14T14:19:10Z):
>
> Hi @dvvmvp,
> 
> Thank you for the detailed report and suggested investigation points.
> 
> ### Root Cause
> In stock Gboard, inline autofill suggestions (Bitwarden, 1Password, KeePass, Proton Pass, etc.) are handled by Gboard's **`DeviceIntelligence`** module (`onCreateInlineSuggestionsRequest`). This module is gated behind the internal Phenotype flag `enable_device_intelligence`, which defaults to `false`. Because PixelBoard uses a renamed package (`com.akshaykadam.pixelboard`), it does not receive Google's server-side configuration, causing `onCreateInlineSuggestionsRequest()` to return `null` and Android to fall back to the system dropdown overlay.
> 
> ### Resolution
> This has been resolved in Pull Request [#24](https://github.com/Akshayykadam/PixelBoard/pull/24) (credits: @alincornel) by forcing `enable_device_intelligence = true` at runtime, enabling the inline suggestion strip for password managers.
> 
> The fix is now live in the latest **[PixelBoard v18.4.1-V2 (Patch Bundle v1.0.6)](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V2)** release:
> - **Direct APK**: [PixelBoard-18.4.1-V2.apk](https://github.com/Akshayykadam/PixelBoard/releases/download/v18.4.1-Stable-V2/PixelBoard-18.4.1-V2.apk)
> - **Morphe Patch Bundle**: `patches-1.0.6.mpp`
> 
> Please update to **v18.4.1-V2** and let us know if inline autofill suggestions work as expected with your password manager!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
