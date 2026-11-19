<div align="center">

# 🎹 Qwerton (Independent Keyboard Platform)

**An independent, high-performance Android keyboard featuring Google's Gemini Rambler Natural Voice Dictation, in-line AI Writing Assistant, Extended Clipboard, and Material 3 Expressive Styling.**

<p>
  <img src="https://img.shields.io/badge/Status-Development%20Baseline-8A2BE2?style=for-the-badge" alt="Status"/>
  <img src="https://img.shields.io/badge/Android-10%20to%2016-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android Support"/>
  <img src="https://img.shields.io/badge/Architecture-arm64--v8a-blue?style=for-the-badge" alt="Architecture Support"/>
  <img src="https://img.shields.io/badge/Base%20Engine-Gboard%20v18.6.3-orange?style=for-the-badge&logo=google" alt="Base Gboard"/>
  <img src="https://img.shields.io/badge/License-GPL--3.0-lightgrey?style=for-the-badge" alt="License"/>
</p>

<p>
  <b>Upstream Reference:</b> <a href="https://github.com/Akshayykadam/PixelBoard">Akshayykadam/PixelBoard</a> (Baseline: v1.3.5)
</p>

</div>

---

## 🏗️ Two-Repository Architecture

This project is part of a strict two-repository architecture:
1. **`01-UPSTREAM-PIXELBOARD/`**: Pristine reference mirror tracking official PixelBoard releases. Strictly read-only; never modified.
2. **`02-MY-KEYBOARD/`** *(This Repository)*: The active independent development workspace. Contains custom branch management, automation scripts, and redesigned subsystems.

```mermaid
graph LR
    Upstream["01-UPSTREAM-PIXELBOARD<br/>(Pristine Reference Mirror)"] -.->|"Safe Pull & Diff Inspection"| Dev["02-MY-KEYBOARD<br/>(Independent Development)"]
    Dev --> Scripts["Automation Engine<br/>build.ps1 + sync-upstream.ps1"]
    Scripts --> Output["Packaged & Signed APK<br/>output/Qwerton.apk"]
```

---

## 📊 Live Project Dashboard

| Metric / Indicator | Value | Notes |
| :--- | :--- | :--- |
| **Working Application Name** | `Qwerton` | Configurable in `keyboard.config.json` |
| **Application Package ID** | `com.keyboard.qwerton` | Independent side-by-side coexistence |
| **Current Upstream Baseline** | `PixelBoard v1.3.5` | Verified against Gboard `18.6.3.100` |
| **Host Development OS** | Windows 11 (Intel Core i5, 16GB RAM) | Lightweight CLI tooling (No Android Studio required) |
| **Java Toolchain** | OpenJDK 21 LTS | Verified with `build.ps1` |
| **Android SDK Tools** | Android Build-Tools 37.0.0 | `zipalign.exe` and `apksigner.bat` verified |
| **Python Runtime** | Python 3.13.15 | Binary XML resource sanitizer verified |
| **Upstream Git Remote** | `https://github.com/Akshayykadam/PixelBoard.git` | Push explicitly disabled (`NO_PUSH_ALLOWED`) |
| **Git Branches** | `main`, `develop`, `upstream-sync`, `feature/*` | Active branch: `develop` |

---

## ⚡ Quick Start: Windows 11 Build & Run

### 1. Preflight Toolchain Verification
Verify that Java 21, Python, and the Android SDK are correctly recognized:
```powershell
.\build.ps1 -VerifyOnly
```

### 2. Upstream Synchronization
Safely check for new upstream PixelBoard commits and inspect changed subsystems:
```powershell
.\scripts\sync-upstream.ps1 -Action Fetch
.\scripts\sync-upstream.ps1 -Action Status
.\scripts\sync-upstream.ps1 -Action Report
```

### 3. Packaging & Building Output APK
1. Place the official stock Gboard release APK (`18.6.3.1002251336-release-arm64-v8a`) at `input/gboard.apk`.
2. Run the build script:
```powershell
.\build.ps1
```
3. Install to your connected phone or ARM64 emulator:
```powershell
adb install -r output\PixelBoard.apk
```

---

## 📚 Complete Technical Documentation

All project documentation is organized in `docs/`:

1. [Installation & Sideload Guide (Compatibility & Steps)](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/INSTALL.md)
2. [Project Overview & Dashboard](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/PROJECT-OVERVIEW.md)
2. [System Architecture & Data Flows](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/ARCHITECTURE.md)
3. [Original Repository Reverse Engineering Report](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/ORIGINAL-REPOSITORY-ANALYSIS.md)
4. [Feature Inventory & Matrix](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/FEATURE-INVENTORY.md)
5. [Upstream Synchronization & Conflict Guide](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/UPSTREAM-SYNC-GUIDE.md)
6. [Git Workflow & Branching Standards](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/GIT-WORKFLOW.md)
7. [Windows 11 Build & Compilation Guide](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/BUILD-GUIDE.md)
8. [Android Compatibility & OEM Matrix](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/ANDROID-COMPATIBILITY.md)
9. [License Compliance & Legal Boundaries](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/LICENSE-AND-ATTRIBUTION.md)
10. [Security Policy & Keystore Architecture](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/SECURITY.md)
11. [Contributing Guidelines & Patch Standards](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/CONTRIBUTING.md)
12. [Project Roadmap & Milestones](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/ROADMAP.md)
13. [Project Changelog](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/CHANGELOG.md)
14. [Known Issues & Quirks](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/KNOWN-ISSUES.md)
15. [UI/UX Redesign & Design System](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/UI-UX-DESIGN-SYSTEM.md)
16. [Testing Foundation & Quality Assurance](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/TESTING-AND-QA.md)

---

## ⚖️ License & Attribution

- **Patch Framework & Runtime Extension**: Licensed under the **GNU General Public License v3.0 (GPLv3)**.
- **Original Upstream Authors**: Akshay Kadam ([@Akshayykadam](https://github.com/Akshayykadam)), Jason Wu ([@jasonwu1994](https://github.com/jasonwu1994)), and community contributors.
- **Proprietary Notice**: Google Gboard, Gemini, and Pixel trademarks and binaries are the intellectual property of Google LLC.
