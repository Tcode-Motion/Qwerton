# Issue #99: Request: armeabi-v7a (32-bit ARM) build for PixelBoard

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Build & Tooling`
- **Author**: @bijoyism
- **Created**: 2026-10-25T18:24:05Z
- **Updated**: 2026-11-16T00:09:12Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/99
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
### Description
PixelBoard 1.3.2 only supports `arm64-v8a`. It doesn't include `armeabi-v7a` libraries, so it doesn't work on my Redmi 9i.

### Device
- Phone: Redmi 9i (Helio G25)
- Android: Android 10 (MIUI)

### What I found
I checked the `PixelBoard-1_3_2.apk` and found that:
- The `lib/` folder contains only `arm64-v8a`.
- All 15 native libraries are 64-bit.
- The largest library is `libintegrated_shared_object.so` (~35 MB).
- There is no `armeabi-v7a` folder.

### Request
Could you add support for `armeabi-v7a`? Since most of the patches seem to be in the Java/Kotlin (dex) code, it might be possible to apply the same patches to a Gboard base APK that supports 32-bit devices and release it alongside the arm64 version.

A universal APK supporting both `arm64-v8a` and `armeabi-v7a` would also be great.

Copying the arm64 libraries into an `armeabi-v7a` folder won't work because 32-bit Android can't load 64-bit native libraries.

Many budget devices, including the Redmi 9i and Redmi 9A, use a 32-bit Android userspace, so adding support would help a lot of users.

Thanks for the project! I'd be happy to test a 32-bit build on my device.


### Community Comments:

> **@AndersonARS** (2026-11-16T00:09:12Z):
>
> Unfortunately, even though the original keyboard is for a 32-bit system, the mod developer only makes it for 64-bit systems.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
