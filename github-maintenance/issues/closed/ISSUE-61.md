# Issue #61: Vary version code and/or version name across releases

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Documentation issue`
- **Priority**: `Low`
- **Subsystem**: `Coexistence & Packaging`
- **Author**: @archon810
- **Created**: 2026-10-19T19:13:21Z
- **Updated**: 2026-10-24T06:13:43Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/61
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
I noticed that there are plenty of releases now in this project, but every one of them still uses the same version code and version name, rather than modifying them slightly to be able to differentiate between the installed versions.

Is it possible for you to start changing at least something for every new release? Ideally, at least the version code.


### Community Comments:

> **@Akshayykadam** (2026-10-24T06:13:43Z):
>
> Hi @archon810,
> 
> Thanks for bringing this up!
> 
> This has now been resolved starting with recent releases:
> 
> 1. **Version Code in Manifest:** The patching pipeline now updates `versionCode` in `AndroidManifest.xml` across releases, ensuring the Android package manager properly differentiates installed versions and handles in-place updates.
> 2. **Versioned Release Artifacts:** Releases and prebuilt APKs now follow semantic versioning directly (e.g., `v1.3.0` with `PixelBoard-1.3.0.apk`).
> 3. **In-App Version Indicator:** The active patch version is dynamically shown inside **PixelBoard Settings** (footer and About section) as **PixelBoard <version>** (e.g., *PixelBoard 1.3.0*).
> 
> You can check out the latest build on the [v1.3.0 Release](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.0) page. Closing this issue now, thank you for your feedback!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
