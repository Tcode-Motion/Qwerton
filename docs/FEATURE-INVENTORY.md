# 📋 NovaBoard: Comprehensive Feature Inventory & Matrix

> **Granular functional analysis of all 17 feature subsystems across the keyboard engine.**

---

## 1. Feature Matrix Overview

| Feature Subsystem | Upstream Status | Customization Status | Testing Status | Future Plan |
| :--- | :--- | :--- | :--- | :--- |
| **1. Keyboard Core Input** | Fully Active | High Independence (Base Engine) | Verified in v18.6.3 | Preserve stock glide & touch latency |
| **2. Keyboard Layouts** | Fully Active | Independent (Resource & Options) | Verified in v18.6.3 | Add custom compact & ergonomic layouts |
| **3. Standard Voice Typing** | Fully Active | High Independence | Verified | Fallback for non-Rambler environments |
| **4. Gemini Rambler Dictation** | Enhanced (v1.3.5) | Moderate (Flag + Rotation Guard) | Verified with 1.5s Guard | Enhance punctuation rules & offline modes |
| **5. AI Writing Tools** | Enhanced (v1.3.5) | Fully Customizable Runtime | Verified (Server Backend) | Add custom prompt templates & local LLM option |
| **6. Grammar & Spell Check** | Enhanced (v1.3.5) | Fully Customizable Chips | Verified | Custom dictionary sync & inline autocorrect chips |
| **7. Tone Rewriting** | Active (4 Tones) | Fully Customizable Runtime | Verified | Add custom tone presets (Technical, Poetic) |
| **8. Extended Clipboard** | Enhanced (v1.3.5) | Fully Independent Slider/Cap | Verified across 83 Locales | Add encrypted vault & category tags |
| **9. Camera OCR (Scan Text)**| Active (Gboard) | Moderate Independence | Verified | Enhance viewfinder overlay UI |
| **10. Emoji Palette & Scaling**| Enhanced (v1.3.5) | Fully Customizable Scaling | Verified | Restored vibrance & custom sticker packs |
| **11. Themes & Material 3** | Enhanced (v1.3.5) | Fully Independent Colors/Drawables | Verified | Implement custom Dark OLED & Dynamic M3 themes |
| **12. Next-Word Suggestions** | Fully Active | High Independence | Verified | Context-aware suggestion chip styling |
| **13. Undo Suggestion Chip** | Active (v1.3.5) | Fully Independent Trigger | Verified | Expand multi-level undo stack |
| **14. Multilingual Support** | 83+ Locales | High Independence | Verified | Localized string catalog expansion |
| **15. Settings Dashboard** | Enhanced Java UI | 100% Fully Autonomous | Verified | Full UI redesign with modern M3 design system |
| **16. In-App OTA Updater** | Active (v1.3.5) | 100% Fully Autonomous | Verified | Point release endpoint to custom GitHub releases |
| **17. Signature Bypass & Coexist**| Active (v1.3.5) | Core Patch Dependency | Verified (Side-by-side) | Maintain compatible manifest transform |

---

## 2. Granular Feature Specifications

### 1. Gemini "Rambler" Natural Voice Dictation
- **Implementation**: Bypasses Google Pixel hardware gating via `GboardAdvancedVoiceFlagValuePatch.kt` and injects `GboardAdvancedVoiceRuntime.java`. Implements a 1.5s rotation grace period state machine.
- **Relevant Files**:
  - `pixelboard-patches/patches/src/main/kotlin/.../features/rambler/GboardRamblerDictationPromptFixPatch.kt`
  - `pixelboard-patches/patches/src/main/kotlin/.../features/advancedvoice/GboardAdvancedVoiceFlagValuePatch.kt`
  - `pixelboard-patches/extensions/extension/src/main/java/.../advancedvoice/GboardAdvancedVoiceRuntime.java`
- **Dependencies**: Android `SpeechRecognizer`, Google Speech Recognition Services, native split libraries (`arm64-v8a`).
- **Customization Independence**: High. We can customize UI dialogs, grace period duration, and fallback policies.
- **Upstream Update Sensitivity**: High. Changes to Gboard's obfuscated speech classes (`Lsmi;`, `Locf;`) require updated bindings.
- **Testing Requirements**: Test dictation across rapid screen orientation flips, noisy audio, and mid-sentence word replacements.
- **Known Limitations**: On-device private AICore execution requires Pixel hardware; fallback runs via cloud speech ASR.

---

### 2. In-Line AI Writing Assistant & Tone Rewriting
- **Implementation**: Injects a custom prompt evaluation loop into Gboard's suggestion strip. Connects to Gboard's server backend to deliver one-tap proofreading and tone modifications (*Professional*, *Casual*, *Concise*, *Emotive*).
- **Relevant Files**:
  - `pixelboard-patches/extensions/extension/src/main/java/.../writingtools/GboardAiWritingToolsRuntime.java`
  - `pixelboard-patches/extensions/extension/src/main/java/.../writingtools/GboardAiWritingToolsOfficialPreferences.java`
  - `pixelboard-patches/patches/src/main/kotlin/.../features/writingtools/GboardAiWritingToolsFlagValuePatch.kt`
- **Dependencies**: Network access, Google Gboard server backend, user authentication state (`UserManager.isUserUnlocked`).
- **Customization Independence**: High. The entire runtime request loop and candidate rendering logic in `GboardAiWritingToolsRuntime.java` is in plain Java and can be expanded to call alternate backends (OpenAI, Gemini API, Anthropic, or local Ollama).
- **Upstream Update Sensitivity**: Moderate. Depends on Gboard server API protocol stability.
- **Testing Requirements**: Verify network timeout handling, emoji handling during rewriting, and long paragraph parsing.

---

### 3. Extended Clipboard Manager & Sync
- **Implementation**: Replaces stock Gboard's 1-hour automatic clip deletion with configurable retention periods (1h, 24h, 7d, 30d, Never) and raises the recent clip cap to 100 items. Resolves clipboard synchronization on Samsung One UI and Vivo OriginOS.
- **Relevant Files**:
  - `pixelboard-patches/patches/src/main/kotlin/.../features/clipboard/GboardClipboardDefaultRetentionPatch.kt`
  - `pixelboard-patches/patches/src/main/kotlin/.../features/clipboard/GboardClipboardHistorySliderPatch.kt`
  - `pixelboard-patches/patches/src/main/kotlin/.../features/clipboard/GboardClipboardSyncPatch.kt`
  - `pixelboard-patches/extensions/extension/src/main/java/.../clipboard/GboardClipboardSettings.java`
- **Dependencies**: Android `ClipboardManager`, local SQLite preference storage.
- **Customization Independence**: Very High.
- **Upstream Update Sensitivity**: Low. The clipboard preference hooks are stable across Gboard releases.
- **Testing Requirements**: Verify clipboard items persist across device reboots and verify sensitive password filtering.

---

### 4. Settings Dashboard & In-App Customization UI
- **Implementation**: Completely replaces the default Gboard settings activity with a custom, programmatic Android activity (`GboardPatchesSettingsActivity.java`).
- **Relevant Files**:
  - `pixelboard-patches/extensions/extension/src/main/java/.../settings/GboardPatchesSettingsActivity.java`
  - `pixelboard-patches/extensions/extension/src/main/java/.../settings/GboardPatchesSettingsContract.java`
  - `pixelboard-patches/extensions/extension/src/main/java/.../settings/keyboardpreview/GboardKeyboardPreviewController.java`
- **Dependencies**: Android SDK UI widgets (pure programmatic, zero XML dependencies).
- **Customization Independence**: 100% Autonomous. This is our primary canvas for the UI redesign.
- **Upstream Update Sensitivity**: Minimal. Hooked via an independent Intent filter in `AndroidManifest.xml`.
- **Testing Requirements**: Verify layout responsiveness across phone, foldable, and tablet form factors; test dark/light contrast.

---

### 5. In-App OTA Update System
- **Implementation**: Queries GitHub Releases API for new version tags, downloads `.apk` binaries directly with download progress bars, and initiates `PackageInstaller` session.
- **Relevant Files**:
  - `pixelboard-patches/extensions/extension/src/main/java/.../updater/PixelBoardUpdateManager.java`
  - `pixelboard-patches/extensions/extension/src/main/java/.../updater/PixelBoardUpdateFeature.java`
- **Dependencies**: `HttpURLConnection`, `FileProvider`, `android.permission.REQUEST_INSTALL_PACKAGES`.
- **Customization Independence**: 100% Autonomous. We will point this to our custom GitHub repository release endpoint.
- **Upstream Update Sensitivity**: None.
- **Testing Requirements**: Test release JSON parsing, network error retries, and hash validation.

---

### 6. Side-by-Side Coexistence & Signature Bypass
- **Implementation**: Intercepts Gboard's signature whitelist verifier and rewrites package references to allow installation alongside the factory Gboard app without root.
- **Relevant Files**:
  - `pixelboard-patches/patches/src/main/kotlin/.../features/signaturebypass/GboardSignatureBypassBytecodePatch.kt`
  - `pixelboard-patches/patches/src/main/kotlin/.../features/packagerename/GboardPackageRenameResourcePatch.kt`
- **Dependencies**: Morphe bytecode rewriting engine.
- **Customization Independence**: Configurable through `options.json` and `keyboard.config.json`.
- **Upstream Update Sensitivity**: High if Gboard introduces new anti-tamper or Play Integrity checks in newer versions.
- **Testing Requirements**: Verify installation on a device where official Gboard is already the active system keyboard.
