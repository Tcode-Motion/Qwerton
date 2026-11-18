# 🔨 NovaBoard: Windows 11 Build & Compilation Guide

> **Lightweight, command-line build instructions optimized for Windows 11 without requiring Android Studio.**

---

## 💻 Hardware & Host Specifications

NovaBoard's build system is specifically optimized for lightweight developer workstations:
- **Host OS**: Windows 11 Home / Pro (x64)
- **Processor**: Intel Core i5-1334U (10 cores, 12 threads)
- **Memory**: 16 GB RAM
- **Graphics**: Intel Iris Xe Integrated Graphics (No dedicated GPU needed)
- **Storage**: SSD Recommended (~2 GB free space for Android SDK build-tools and Gradle caches)

Because NovaBoard utilizes bytecode patching and pre-compiled runtime extensions rather than compiling hundreds of AOSP C++ source files, **builds execute in seconds rather than minutes**, consuming negligible CPU and RAM!

---

## 🧰 Software Prerequisites Check

The build engine requires four lightweight CLI tools, all of which are already present on your system:

| Tool | Required Version | Local System Path | Verification Command |
| :--- | :--- | :--- | :--- |
| **Java JDK** | OpenJDK 21 LTS+ | `C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot\` | `java -version` |
| **Android SDK** | Build-Tools 34.0.0+ | `C:\AndroidSDK\build-tools\37.0.0\` | `Test-Path $env:ANDROID_HOME` |
| **Python** | Python 3.10+ | `C:\Users\Tanmoy\AppData\Local\Programs\Python\Python313\` | `python --version` |
| **Git** | Git 2.40+ | `C:\Program Files\Git\cmd\` | `git --version` |

---

## 🚀 Build Instructions

### 1. Verify Environment Preflight
Before initiating a build, run the environment verification check:
```powershell
cd 02-MY-KEYBOARD
.\build.ps1 -VerifyOnly
```
Expected output:
```
☕ Java 21+ Runtime : C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot\bin\java.exe
🔧 Android Tools    : Found in C:\AndroidSDK\build-tools\37.0.0
🐍 Python Runtime   : C:\Users\Tanmoy\AppData\Local\Programs\Python\Python313\python.exe

✅ Environment and toolchain verification complete!
Patch version target : v1.3.5
Pre-bundled patch    : Present (1748579 bytes)
```

---

### 2. Compiling the Patch Bundle from Source (`-Rebuild`)
If you make modifications to Kotlin patch files (`pixelboard-patches/patches`) or Java extension classes (`pixelboard-patches/extensions`), recompile the patch bundle:
```powershell
.\build.ps1 -Rebuild
```
This invokes `gradlew.bat clean :patches:buildAndroid` inside `pixelboard-patches`, compiling the new `.mpp` patch bundle into `patches/PixelBoard.mpp`.

---

### 3. Producing a Patched, Installable APK
To apply the patches and generate the final APK:

1. **Obtain the Target Stock Gboard APK**:
   - Download the official, unmodified Google Gboard APK release:
     - **Package**: `com.google.android.inputmethod.latin`
     - **Version**: `18.6.3.1002251336-release-arm64-v8a` (or compatible build listed in `patches-list.json`).
     - **Architecture**: `arm64-v8a`
2. **Place the APK in the Input Folder**:
   ```powershell
   mkdir input -ErrorAction SilentlyContinue
   # Place your downloaded APK as: input\gboard.apk
   ```
3. **Execute the Build Script**:
   ```powershell
   .\build.ps1
   ```
   *Or specify a custom path:*
   ```powershell
   .\build.ps1 -InputApk "C:\Downloads\gboard-18.6.3.apk"
   ```

---

## 📦 What the Build Script Does Internally

1. **Keystore Generation**: Automatically creates a 2048-bit RSA release keystore at `tools\patcher-data\pixelboard.keystore` if one does not already exist.
2. **Bytecode Patching (`patcher.jar`)**:
   - Strips unused ABIs, retaining only `arm64-v8a`.
   - Modifies Gboard's DEX to inject signature bypass and rename package to `com.novaboard.app`.
   - Injects the compiled extension (`.rve`) into the APK.
3. **Resource Sanitization (`sanitize_apk_resources.py`)**:
   - Scans binary XML resources.
   - Restores pristine stock XML files that were re-encoded by Morphe's ARSC library.
   - Preserves custom NovaBoard drawables and settings activities.
4. **4-Byte Alignment (`zipalign`)**: Aligns uncompressed resources on 4-byte boundaries for zero-copy memory mapping on Android.
5. **APK Signing (`apksigner`)**: Signs the APK with APK Signature Scheme v2 and v3.
6. **Output Delivery**: Places the final, ready-to-install APK at:
   - `output/PixelBoard.apk` (or versioned `output/PixelBoard-18.6.3.apk`).

---

## 📱 Installing and Activating on Your Device

With USB debugging enabled:
```powershell
adb devices
adb install -r output\PixelBoard.apk
```
Then on your phone:
1. Go to **Settings > System > Languages & input > On-screen keyboard**.
2. Toggle **NovaBoard** ON.
3. Select **NovaBoard** as your default keyboard.
4. Tap the **⚙️ Gear icon** in the keyboard suggestion strip to access the custom NovaBoard settings dashboard!
