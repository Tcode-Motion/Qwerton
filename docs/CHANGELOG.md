# 📜 NovaBoard: Project Changelog

> **All notable changes to the NovaBoard platform will be documented in this file.**  
> *Format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/), adhering to Semantic Versioning.*

---

## [Unreleased] - Active Development

### Planned
- Final branding, logo integration, and package namespace lock.
- Complete visual redesign of the injected settings activity (`GboardPatchesSettingsActivity.java`).
- Integration of custom AI backend providers for tone rewriting and proofreading.

---

## [1.0.0-dev] - 2026-11-18 (Architecture Baseline Initialized)

### Added
- **Two-Repository Architecture**:
  - `01-UPSTREAM-PIXELBOARD/`: Pristine, read-only mirror of upstream `Akshayykadam/PixelBoard` at tag `1.3.5`.
  - `02-MY-KEYBOARD/`: Independent development repository with custom branch management (`main`, `develop`, `upstream-sync`, `feature/*`).
- **Safety Safeguards**:
  - Created `ORIGINAL-DO-NOT-EDIT.md` in `01-UPSTREAM-PIXELBOARD/` with strict operating restrictions.
  - Set `upstream` push remote URL to `NO_PUSH_ALLOWED` in `02-MY-KEYBOARD/` to prevent accidental upstream pushes.
- **Controlled Upstream Synchronization System**:
  - Developed native PowerShell synchronization engine (`scripts/sync-upstream.ps1`) supporting `Fetch`, `Status`, `Report`, `Sync`, and `Abort` actions.
  - Developed companion POSIX script (`scripts/sync-upstream.sh`).
  - Added automated subsystem risk categorization and conflict detection.
- **Windows 11 Native Build Automation**:
  - Created `build.ps1` for native PowerShell build execution.
  - Integrated auto-detection for Java 21 LTS (`JAVA_HOME`), Android SDK build-tools 37.0.0 (`zipalign.exe`, `apksigner.bat`), and Python 3.13.
  - Supported `-VerifyOnly`, `-Rebuild`, and `-InputApk` flags.
- **Modular Project Configuration**:
  - Created `keyboard.config.json` defining customizable application display name, package ID, target Gboard version, and feature toggles.
- **Comprehensive Documentation Suite**:
  - Authored 14 in-depth technical documents in `docs/` with Mermaid architecture diagrams.

### Fixed
- **Windows Cross-Platform SDK Tool Detection**:
  - Resolved bug in `tools/sanitize_apk_resources.py` where `glob` failed to discover Windows `.exe` and `.bat` executables (`zipalign.exe`, `apksigner.bat`, `aapt2.exe`).
  - Added `shell=(os.name == 'nt')` handling in `subprocess.run` to properly execute `.bat` commands on Windows.

---

## [Upstream Baseline: PixelBoard v1.3.5] - 2026-11-17

### Upstream Enhancements Inherited
- **Gemini Rambler Voice Typing**:
  - 1.5s screen rotation grace period state machine preventing session drops during orientation changes (#146, #165).
  - Speech diff preservation for mid-sentence voice edits and replacements (#167).
  - Strict language enforcement disabling proactive parallel ASR drift (#154).
  - Fixed text duplication at cursor when starting dictation (#166).
  - Gboard 18.6.3 native split readiness gate check on split components (`Lsmi;`, `Locf;`) (#168).
- **AI Writing Assistant**:
  - Fixed server timeout and prompt template evaluation in `GboardAiWritingToolsRuntime`.
  - Added `UserManager.isUserUnlocked` checks for direct boot safety.
- **Packaging & Quality of Life**:
  - Bundled `classes.dex` at root of `.mpp` patch bundle for Morphe Manager out-of-the-box detection.
  - Clamped `minSdkVersion` to 29 in package manifest for Android 10+ coexistence.
  - Refined symbol key label sanitizer keycap rendering.
