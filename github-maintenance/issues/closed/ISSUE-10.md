# Issue #10: GBoard Binary Question

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @PeterKW
- **Created**: 2026-10-11T23:34:43Z
- **Updated**: 2026-10-12T06:21:57Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/10
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Apologies if this is slightly confusingly written. I remember that modded apps such as YouTube Vanced had take down requests due to technically redistributing the original YouTube / Google binary?

Some projects like Morphe & YouTube Re-Vanced went to patching APKs locally on the users' device. Would that be difficult to rework this project to if required eventually? 


### Community Comments:

> **@Akshayykadam** (2026-10-12T06:10:45Z):
>
> Hi @PeterKW,
> 
> Good question! Fortunately, no rework would be required at all.
> 
> PixelBoard is already designed as a modular patch framework from day one. In fact, with every release, I already publish the Morphe patch bundle (PixelBoard.mpp) right alongside the APK in GitHub Releases, and I maintain a custom Morphe repo source (patches-bundle.json).
> 
> On-device local patching via Morphe Manager is already fully supported today (see [Option C in the README](https://github.com/Akshayykadam/PixelBoard#option-c-patch-via-morphe-manager-on-device-patcher)).
> 
> The pre-built APK is only attached to releases as a convenience for users who prefer direct install. If redistribution of binaries ever becomes an issue, I would simply stop uploading the .apk and rely entirely on the .mpp Morphe patch bundle without changing any code.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
