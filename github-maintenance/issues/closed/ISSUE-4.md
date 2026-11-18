# Issue #4: Advanced Voice Typing requires restarting Gboard after reboot

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @algomlop
- **Created**: 2026-09-29T08:35:59Z
- **Updated**: 2026-10-06T13:08:58Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/4
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
_**Thank you for your work!!**_

After restarting the phone, the "Enable Advanced Voice Typing" option still appears enabled in the settings, but Advanced Voice Typing does not work until the "Restart Gboard" option is selected.

Steps to reproduce

1. Advanced Voice Typing is working
2. Restart the phone.
3. Advanced Voice Typing is not working
4. Open PixelBoard settings again.
5. Verify that "Enable Advanced Voice Typing" still appears enabled.
6. Select "Restart Gboard".
7. Advanced Voice Typing works again

Expected behavior

Advanced Voice Typing should work immediately after reboot when the "Enable Advanced Voice Typing" setting appears enabled.

Actual behavior

After reboot, the setting appears enabled, but Advanced Voice Typing does not work until "Restart Gboard" is selected manually.

This happens consistently after restarting the phone.

Device / software

- PixelBoard version: 18.3.1 / Patch v1.0.4
- Device: Xiaomi Redmi 14 5G
- Android version: Hyperos 3 (android 16)


### Community Comments:

> **@xenophobic07** (2026-09-29T11:54:49Z):
>
> GBoardMod/
> ├── README.md                  # Project documentation & direct download links
> ├── build.sh                   # 1-click automated build & patching script (100% offline)
> ├── options.json               # Clean patch configuration profile (Minimal Profile)
> ├── patches/
> │   └── PixelBoard.mpp         # Pre-bundled offline patch pack (~1.4 MB)
> ├── input/
> │   └── gboard.apk             # Base stock Gboard APK (v18.3.1 Release, 81.2 MB)
> ├── output/
> │   ├── PixelBoard.apk         # Ready-to-install signed Stable APK (v18.3.1 Base, 82 MB)
> │   ├── gboard-patched.apk     # Patched binary alias
> │   └── patching-result.json   # Patch verification report
> ├── tools/
> │   ├── patcher.jar            # Standalone patch compiler CLI (Java 21)
> │   └── patcher-data/          # Signing keystore & local storage
> ├── LICENSE                    # GNU General Public License v3.0
> └── pixelboard-patches/        # PixelBoard patch source repository (Kotlin/Smali)
>     ├── gradle/
>     ├── patches/               # Patch definitions & Kotlin bytecode modifications
>     └── extensions/            # Extension APK bytecode & runtime hooks

> **@Akshayykadam** (2026-10-06T13:08:58Z):
>
> Hi @algomlop,
> 
> Thank you for reporting this issue and for providing detailed reproduction steps!
> 
> ### Root Cause
> This was caused by two interacting mechanisms on cold boot:
> 1. **Direct Boot Storage Lockout**: Gboard's keyboard service (`LatinIME`) is configured with `android:directBootAware="true"`. On cold device boot (particularly on HyperOS / Android 14–16), Gboard launches before the device is first unlocked. PixelBoard settings were previously stored in Credential-Encrypted (CE) storage (`/data/user/0/...`), which is locked by File-Based Encryption (FBE) until the user enters their PIN/pattern. Because Gboard evaluates its feature flags once during early startup, it initialized with the agentic flags disabled and cached that state for the entire process lifetime.
> 2. **Selection Runtime Fallback**: The selector gate previously defaulted uninitialized/unresolved states to `false`. Furthermore, background checks in Gboard (`Laaeo.a`) during standard typing sessions were unintentionally calling the selection observer and overwriting the in-memory state to `false`.
> 
> When you tapped "Restart Gboard" in settings, Gboard was restarted while the device was already unlocked, which allowed the preferences to be read and temporarily restored the feature.
> 
> ### Fix Applied in Patch v1.0.5 / v18.4.1 Release
> - **Device-Protected (DE) Storage Migration**: Migrated PixelBoard's preferences to Device-Protected storage using `createDeviceProtectedStorageContext()` with automatic migration from CE storage via `moveSharedPreferencesFrom(...)`. Preferences are now accessible immediately at boot in Direct Boot mode.
> - **Selector State De-Poisoning**: `shouldEnableAgenticDictation()` now defaults to `true` for unconfigured boot states, and `updateOfficialSelection` guards against spurious background calls outside of Voice Settings.
> 
> This fix is now compiled into **PixelBoard v18.4.1 (Patch v1.0.5)**. Advanced Voice Typing will now work immediately after reboot without needing to tap "Restart Gboard".
> 
> Thank you again for helping us track this down!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
