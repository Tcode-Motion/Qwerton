# 📱 NovaBoard: Android Compatibility Matrix & Device Ecosystem

> **Supported Android platform versions, CPU architectures, OEM skins, and compatibility traits.**

---

## 1. Supported Android Platform Versions

| Android Version | API Level | Status | Notes & Nuances |
| :--- | :--- | :--- | :--- |
| **Android 16 (Baklava)** | API 36 | 🟢 Fully Supported | Tested with modern predictive back animations and edge-to-edge IME insets. |
| **Android 15 (Vanilla Ice Cream)** | API 35 | 🟢 Fully Supported | Native private space compatibility; seamless Material You dynamic theming. |
| **Android 14 (Upside Down Cake)** | API 34 | 🟢 Fully Supported | Target SDK baseline. Full Rambler dictation support. |
| **Android 13 (Tiramisu)** | API 33 | 🟢 Fully Supported | Per-app language preferences supported; notification permissions active. |
| **Android 12 / 12L (Snow Cone)** | API 31–32 | 🟢 Fully Supported | Material 3 Monet palette generation active. |
| **Android 11 (Red Velvet Cake)** | API 30 | 🟢 Supported | Requires `minSdkVersion = 29` manifest clamp. |
| **Android 10 (Queen Cake)** | API 29 | 🟢 Supported | Minimum supported platform. Coexistence verified. |
| **Android 9 (Pie) and older** | API ≤ 28 | 🔴 Unsupported | Blocked by Gboard's native split architecture and JNI requirement. |

---

## 2. Hardware & CPU Architecture Support

| Architecture | Status | Reason & Technical Limitation |
| :--- | :--- | :--- |
| **`arm64-v8a` (64-bit ARM)** | 🟢 100% Supported | **Strict Requirement**. All Google Gboard neural language models, speech ASR binaries, and JNI split libraries are compiled exclusively for 64-bit ARM processors. |
| **`armeabi-v7a` (32-bit ARM)** | 🔴 Unsupported | 32-bit devices lack Rambler neural ASR libraries and encounter Out-Of-Memory (OOM) errors. |
| **`x86` / `x86_64` (Emulators)** | 🟡 Degraded | Standard emulators will not run the `arm64-v8a` native splits without an ARM translation layer (such as Houdini or native ARM64 Google Play system images). |

> [!IMPORTANT]
> When testing on Android emulators, you **must** use an **ARM64 system image** (e.g. `Google APIs ARM 64 v8a System Image`) or a physical ARM64 Android device.

---

## 3. OEM Skin Compatibility & System Integration

### 1. Google Pixel (Pixel 6 through Pixel 9 / 10 / 11 series)
- **Special Advantage**: Has native access to **On-Device Private AICore / Astrea** models.
- **Rambler Dictation**: Operates at maximum velocity with 100% on-device speech processing.
- **AI Writing Tools**: Proofreading and rewriting execute with near-zero latency.

### 2. Samsung One UI (Galaxy S / Z / A series)
- **Clipboard Sync**: Samsung's proprietary clipboard daemon often clears third-party clipboard hooks. NovaBoard integrates `GboardClipboardSyncPatch.kt` to ensure clipboard items sync cleanly with Samsung One UI.
- **One Hand Mode**: Fully compatible with Samsung's floating and one-handed keyboard modes.
- **Secure Folder**: Coexists cleanly inside and outside Samsung Secure Folder.

### 3. Vivo OriginOS & Funtouch OS
- **Background Retention**: Vivo's aggressive memory management previously killed the clipboard retention daemon. Upstream v1.3.5 includes custom lifecycle keepers ensuring 24h+ clipboard retention.

### 4. Xiaomi MIUI / HyperOS
- **Auto-Start Permission**: Ensure NovaBoard is granted "Autostart" in **Settings > Apps > Permissions** so the keyboard service is not killed when battery saver is active.
- **Secure Keyboard for Passwords**: HyperOS includes a "Secure Keyboard" feature for entering passwords; NovaBoard gracefully yields when secure pin input is required.

---

## 4. Input Method Service (IME) Coexistence Architecture

NovaBoard is engineered to install as an independent application ID (`com.novaboard.app`). Because Android's `InputMethodManagerService` identifies input methods strictly by their package name and component declaration:
- You do **not** need to disable or uninstall your factory Gboard or OEM keyboard.
- Both keyboards appear side-by-side in Android's **Languages & input > On-screen keyboard** menu.
- You can switch between NovaBoard and your stock keyboard instantly using Android's keyboard switcher button in the navigation bar.
