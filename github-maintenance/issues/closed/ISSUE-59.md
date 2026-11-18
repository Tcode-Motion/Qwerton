# Issue #59: Rambler dictation sometimes returns an AI answer to my prompt instead of the transcribed text

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @hugoaap-code
- **Created**: 2026-10-18T12:31:23Z
- **Updated**: 2026-11-10T05:28:26Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/59
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
**Describe the bug**
When I use Rambler voice dictation to type a command or a prompt, it sometimes inserts an AI-generated answer to what I said instead of the text exactly as I spoke it.

**Expected behavior**
The field receives my dictated text, transcribed as spoken.

**Actual behavior**
The field receives a response to the prompt, as if my speech had been treated as an instruction to the model.

**Frequency**
Intermittent. It happens in any app, so it is not tied to a specific text field.

**Environment**
- PixelBoard: v18.4.1 Stable V7 (Patch v1.2.0), latest release
- Device: Samsung Galaxy Z Fold 8

**Related:** #56 (Rambler Voice Typing sometimes stopped working)



### Community Comments:

> **@Akshayykadam** (2026-11-10T05:28:26Z):
>
> Hi @hugoaap-code ,
> 
> Thanks for reporting this issue! This has been addressed and fixed in the latest PixelBoard v1.3.4 release.
> 
> You can check out the full release details and download the updated build here:
> 
> [Release Notes (v1.3.4)](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.4)
> [Direct APK Download (PixelBoard-1.3.4.apk)](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.4/PixelBoard-1.3.4.apk)
> 
> Thanks for your support!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
