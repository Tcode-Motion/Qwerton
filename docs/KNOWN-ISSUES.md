# 🐛 NovaBoard: Known Issues, Upstream Quirks & Workarounds

> **Catalog of known platform behaviors, upstream v1.3.5 quirks, and their documented workarounds.**

---

## 1. Upstream & Platform Quirks

### 1. Stock Gboard Base APK Required for Packaging
- **Behavior**: `build.ps1` and `build.sh` cannot produce a final `.apk` without a base stock Gboard APK (`input/gboard.apk`).
- **Cause**: NovaBoard does not compile a keyboard from scratch; it patches Google's official release binary.
- **Workaround**: Download the official unmodified Gboard release APK (`v18.6.3.1002251336-release-arm64-v8a`) from trusted mirrors (e.g. APKMirror or extracted via `adb pull` from a physical device) and place it at `input/gboard.apk`.

---

### 2. Display Orientation Switch Grace Period
- **Behavior**: When rotating the device between portrait and landscape during active Rambler voice dictation, there is a momentary ~80ms pause.
- **Cause**: Android's `InputMethodService` tears down and recreates the input view (`onCreateInputView()`) on configuration changes.
- **Mitigation in v1.3.5**: Handled by the 1500ms rotation grace period state machine in `GboardAdvancedVoiceRuntime.java` which holds the active audio session open until Gboard reconnects its input context.

---

### 3. Local On-Device AI Writing Tools vs Server Backend
- **Behavior**: On non-Pixel devices (Samsung, Xiaomi, OnePlus, Motorola), AI Writing Tools perform requests over the network via Google's Gboard server backend rather than running purely offline.
- **Cause**: Google's on-device Gemini Nano engine (Private AICore / Astrea) is physically restricted by Google to Pixel Tensor hardware (Pixel 8 / 9 series).
- **Status**: The server fallback works reliably across all Android 10+ devices. In Milestone 4, NovaBoard will introduce an optional local LLM bridge (via local Ollama / ONNX).

---

### 4. x86_64 Android Emulator Crashes
- **Behavior**: Installing the patched APK on a standard x86_64 Android emulator crashes on startup.
- **Cause**: Gboard v18.6.3 native speech and language split libraries are compiled strictly for `arm64-v8a`.
- **Workaround**: Use an **ARM64 Android Emulator system image** in Android Studio/AVD Manager or test on a physical Android device.

---

### 5. Morphe ARSCLib XML Attribute Expansion
- **Behavior**: Morphe patcher's ARSC library occasionally expands attribute references in binary XMLs (e.g. converting `?` to `?attr/` or escaping characters like `\?123`).
- **Mitigation in NovaBoard**: Automatically sanitized by `tools/sanitize_apk_resources.py` after patching. The script restores pristine binary XML files directly from the input APK before signing.

---

### 6. Huawei HarmonyOS / MicroG Compatibility
- **Behavior**: Devices without Google Play Services or speech recognition engines installed may fail to initialize standard voice typing.
- **Workaround**: Install Google Speech Recognition & Synthesis Services (Speech Services by Google) or microG with speech recognition support.
