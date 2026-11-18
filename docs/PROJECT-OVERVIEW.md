# 📱 NovaBoard: Project Overview & Executive Summary

> **An Independent, High-Performance Android Keyboard Platform**  
> *Built upon the reverse-engineered and enhanced Gboard v18.6.3 patch architecture with upstream PixelBoard synchronization.*

---

## 🎯 Executive Summary

**NovaBoard** (working project title) is an independent Android keyboard project designed to deliver a modern, AI-enhanced, and privacy-respecting typing experience on Android 10 through Android 16 (API 29–36). 

Instead of rebuilding a raw input method from scratch—which typically lacks mature multilingual dictionaries, next-word neural language models, glide typing algorithms, and platform stability—NovaBoard employs an **advanced bytecode enhancement and runtime injection architecture**. It leverages Google's flagship Gboard keyboard engine (`com.google.android.inputmethod.latin`) as its underlying base input engine while decoupling and liberating:
- Gemini Rambler natural voice dictation (filtering filler words like *"um"* and *"ah"* without requiring root or Pixel hardware).
- In-line AI writing tools (rephrase, proofread, concise, professional, emotive tone adjustments).
- Extended clipboard retention (custom retention times up to 30 days, 100-item history, Samsung & Vivo clipboard sync).
- Expressive Material 3 UI keycaps, Google Sans typography, and customizable theme layers.
- Injected independent application settings and customization layer.
- Side-by-side coexistence alongside the OEM system keyboard with bypassed signature verification.

---

## 🏗️ System Architecture at a Glance

NovaBoard operates as a **two-repository ecosystem**:

```mermaid
graph TB
    subgraph Upstream ["01-UPSTREAM-PIXELBOARD (Pristine Reference Mirror)"]
        U_Repo["Upstream GitHub Repo<br/>(Akshayykadam/PixelBoard)"] --> U_Local["Local Read-Only Mirror<br/>(Tag: v1.3.5 / Gboard v18.6.3)"]
        U_Rules["ORIGINAL-DO-NOT-EDIT.md<br/>Immutable Reference Baseline"]
    end

    subgraph Dev ["02-MY-KEYBOARD (Independent Development Workspace)"]
        Dev_Git["Git Remote Architecture<br/>origin: Custom Repo<br/>upstream: PixelBoard"]
        Sync_Engine["Controlled Sync Engine<br/>(scripts/sync-upstream.ps1)"]
        Custom_Config["Modular Config<br/>(keyboard.config.json)"]
        
        subgraph Subsystems ["Engine Subsystems"]
            Core_Patches["Bytecode AST Patches<br/>(pixelboard-patches/patches)"]
            Runtime_Ext["Injected Runtime & UI<br/>(pixelboard-patches/extensions)"]
            Build_Win["Windows 11 Build Engine<br/>(build.ps1 + patcher.jar)"]
        end
    end

    U_Local -.->|"Safe Pull & Diff Analysis"| Sync_Engine
    Sync_Engine --> Core_Patches
    Custom_Config --> Runtime_Ext
    Core_Patches & Runtime_Ext --> Build_Win
    Build_Win --> Output_APK["Packaged & Signed APK<br/>(output/NovaBoard.apk)"]
```

---

## 📊 Live Project Dashboard

| Metric / Attribute | Value / Status | Notes |
| :--- | :--- | :--- |
| **Project Working Name** | `NovaBoard` | Configurable in `keyboard.config.json` |
| **Target Package ID** | `com.novaboard.app` | Independent side-by-side coexistence |
| **Upstream Baseline** | `PixelBoard v1.3.5` | Upstream tag `1.3.5` (commit `4b4e48d`) |
| **Target Base Gboard** | `18.6.3.1002251336-release-arm64-v8a` | Official Google release base APK |
| **Supported Android Versions** | Android 10 – Android 16 (API 29–36) | Enforced via manifest clamping |
| **CPU Architecture** | `arm64-v8a` | Optimized 64-bit native binaries |
| **Build Host OS** | Windows 11 (Intel Core i5-1334U, 16GB RAM) | Lightweight CLI tooling (No Studio needed) |
| **Java Environment** | OpenJDK 21 LTS (Temurin 21.0.12) | Verified and wired to `build.ps1` |
| **Android SDK Tools** | Build-Tools 37.0.0 (`zipalign`, `apksigner`) | Verified at `C:\AndroidSDK` |
| **Python Runtime** | Python 3.13.15 | Resource sanitization verified |
| **License** | GNU General Public License v3.0 (GPLv3) | Upstream patch framework license |

---

## 🎯 Project Goals & Boundaries

### Core Objectives:
1. **Maintainable Independence**: Develop our own features, branding, and redesigned settings without breaking upstream compatibility.
2. **Deterministic Upstream Synchronization**: Pull bug fixes, language model adaptations, and voice dictation patches from upstream PixelBoard safely without overwriting local UI or customizations.
3. **Local-First Lightweight Development**: Run builds, tests, and repackaging 100% offline via native PowerShell and Gradle scripts without heavy IDE dependencies.
4. **Legal & Licensing Cleanliness**: Respect GPL-3.0 attribution for the patch framework while clearly separating proprietary base binaries.

---

## 📑 Documentation Roadmap

For comprehensive specifications, navigate to the following documents:
- [System Architecture](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/ARCHITECTURE.md)
- [Original Repository Analysis](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/ORIGINAL-REPOSITORY-ANALYSIS.md)
- [Feature Inventory](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/FEATURE-INVENTORY.md)
- [Upstream Synchronization Guide](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/UPSTREAM-SYNC-GUIDE.md)
- [Git Workflow Guide](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/GIT-WORKFLOW.md)
- [Build Guide (Windows 11)](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/BUILD-GUIDE.md)
- [Android Compatibility & Matrix](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/ANDROID-COMPATIBILITY.md)
- [License & Attribution](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/LICENSE-AND-ATTRIBUTION.md)
- [Security Guide](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/SECURITY.md)
- [Roadmap & Milestones](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/ROADMAP.md)
- [Known Issues & Quirks](file:///c:/Users/Tanmoy/OneDrive/Documents/kyeboard%20ai/02-MY-KEYBOARD/docs/KNOWN-ISSUES.md)
