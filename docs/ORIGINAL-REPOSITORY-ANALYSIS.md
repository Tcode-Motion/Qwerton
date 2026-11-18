# 🔬 Original Repository Reverse Engineering Analysis (PixelBoard v1.3.5)

> **In-depth reverse engineering report of the upstream repository, DEX transformations, SMALI modifications, and packaging systems.**

---

## 1. Upstream Metadata & Lineage

- **Upstream Repository**: `https://github.com/Akshayykadam/PixelBoard`
- **Maintainer**: Akshay Kadam (`@Akshayykadam`)
- **Foundational Lineage**: Based on the Gboard patch framework authored by Jason Wu (`@jasonwu1994`).
- **Baseline Version Analyzed**: `v1.3.5` (Commit `4b4e48d`)
- **Base Application Target**: Google Gboard release `18.6.3.1002251336-release-arm64-v8a` (`com.google.android.inputmethod.latin`).
- **License**: GNU General Public License v3.0 (GPLv3).

---

## 2. Directory Layout & Subsystem Breakdown

| Path | Purpose & Classification | Critical Implementation Details |
| :--- | :--- | :--- |
| `01-UPSTREAM-PIXELBOARD/` | Pristine Reference Mirror | Strictly read-only; never edited or committed to. |
| `02-MY-KEYBOARD/` | Independent Dev Repository | Own Git branches (`main`, `develop`, `upstream-sync`, `feature/*`). |
| `pixelboard-patches/patches/` | AST Bytecode Patches (Kotlin) | Morphe patch classes that target Gboard DEX classes and methods. |
| `pixelboard-patches/extensions/` | Injected Runtime Extension (Java) | Compiled to `.rve` file; contains Material 3 Settings, AI Writing Tools client. |
| `tools/patcher.jar` | Morphe / ReVanced Bytecode Engine | 44.5 MB executable jar executing Smali/Dex manipulations. |
| `tools/sanitize_apk_resources.py`| Binary XML & Alignment Sanitizer | Restores binary XML damaged by Morphe ARSCLib; signs with `apksigner`. |
| `build.sh` / `build.ps1` | Build Automation Scripts | Cross-platform build scripts for patch compilation and APK generation. |
| `options.json` | Patcher Configuration | Configures enabled patches, app display name, and package renaming. |
| `patches-bundle.json` | Patch Bundle Metadata | Defines patch versions, compatible package hashes, and feature list. |

---

## 3. Bytecode & SMALI Transformation Architecture

The core of PixelBoard's functionality is delivered through programmatic DEX/Smali manipulation via Morphe:

```
                      [ Stock Gboard DEX ]
                                │
          ┌─────────────────────┴─────────────────────┐
          ▼                                           ▼
[ Signature Bypass Patch ]                   [ Package Rename Patch ]
  Intercepts signature validation              Rewrites AndroidManifest.xml
  in Gboard's security checker                 package name from
  and forces boolean true return.              com.google.android.inputmethod.latin
                                               to com.akshaykadam.pixelboard.
          │                                           │
          └─────────────────────┬─────────────────────┘
                                ▼
                   [ Extension Carrier Patch ]
          Injects hook into Gboard application lifecycle:
          - Hooks GboardLifecycleDelegate.onAttachBaseContext()
          - Loads classes from injected runtime extension (.rve)
          - Hooks Settings menu to launch custom SettingsActivity
```

### Key Bytecode Patches Examined:
1. **`GboardSignatureBypassBytecodePatch.kt`**:
   - Searches for Gboard's internal signature verification methods.
   - Replaces the signature check return instruction with `const/4 v0, 0x1` (forcing truth), preventing Gboard from crashing or disabling cloud/AI features when signed with a custom keystore.
2. **`GboardPackageRenameResourcePatch.kt`**:
   - Rewrites package references across `AndroidManifest.xml` and resource entries so NovaBoard can coexist side-by-side with official Gboard without package name collision.
3. **`GboardAdvancedVoiceFlagValuePatch.kt`**:
   - Injects overrides into Gboard's internal Phenotype flag management dictionary, enabling Rambler dictation, setting `rambler_dictation_enabled = true`, and bypassing Pixel hardware restrictions.
4. **`GboardAiWritingToolsFlagValuePatch.kt`**:
   - Forces enabled flags for AI Writing Assistant, prompt suggestions, and smart proofreading chips.
5. **`GboardSpellCheckerChipsPatch.kt`**:
   - Modifies candidate suggestion rendering to present interactive spell-checker chips in the suggestion strip.

---

## 4. Native Components & JNI Split Architecture

In Gboard v18.6.3, Google moved core neural components and language modeling into native split libraries (`arm64-v8a`):
- **Split Library Verification (`Lsmi;`, `Locf;`)**: Upstream v1.3.5 introduced a native split readiness gate check (Issue #168). When Gboard initializes on devices without full fused splits, early JNI calls to uninitialized native libraries caused crashes. Upstream added a gate check to ensure native split libraries are fully loaded before triggering advanced voice typing.
- **CPU Architecture Support**: Strictly `arm64-v8a`. 32-bit `armeabi-v7a` and `x86_64` are unsupported by upstream because Google Gboard's modern Rambler voice models are compiled exclusively for 64-bit ARM architectures.

---

## 5. Resources, Layouts & Programmatic UI

Unlike traditional Android applications that use XML layouts in `res/layout/`, the injected extension (`GboardPatchesSettingsActivity.java`, 5,216 lines, 236 KB) builds its **entire user interface programmatically** in Java:
- Dynamically creates `LinearLayout`, `ScrollView`, `CardView`, and `Switch` widgets at runtime.
- Uses dynamic `RippleDrawable`, `GradientDrawable`, and Material 3 color states.
- Reason for Programmatic UI: Injecting new layout XML files into a pre-compiled stock APK frequently causes Resource ID collisions with Gboard's obfuscated `R.id.*` tables. Programmatic view creation completely circumvents XML resource ID conflicts!

---

## 6. Build and Packaging Process

1. **Patch Compilation**:
   `pixelboard-patches/gradlew :patches:buildAndroid` compiles Kotlin patches and the Java extension into `patches/PixelBoard.mpp` (a ZIP archive containing bytecode definitions and an embedded `classes.dex`).
2. **Patch Application**:
   `java -jar tools/patcher.jar patch --patches=patches/PixelBoard.mpp --options-file=options.json input/gboard.apk -o output/PixelBoard.apk` applies bytecode modifications.
3. **Resource Sanitization**:
   `python tools/sanitize_apk_resources.py` inspects binary XMLs. When Morphe's ARSC library modifies attributes incorrectly, the script restores pristine binary XML files from the stock APK, aligns the APK with `zipalign -p 4`, and signs it with `apksigner` using the `pixelboard.keystore`.

---

## 7. Known Limitations & Upstream Quirks

1. **Display Rotation Delay**: Gboard tears down and recreates its input view during orientation changes (~80ms). Handled via a 1.5s grace period state machine in v1.3.5.
2. **On-Device Private AICore (Astrea)**: Local on-device Gemini inference is strictly gated to Google Pixel hardware running Google AICore. Non-Pixel devices use Google's Gboard server backend for AI Writing Tools.
3. **Architecture Restriction**: Only `arm64-v8a` devices are supported.
4. **Android 10 Minimum**: Clamped to `minSdkVersion = 29` (Android 10+). Android 9 and older cannot parse the modified split APK.
