# Qwerton — Installation Guide

## Device Compatibility

### Android Version

| Android Version | API Level | Status |
|---|---|---|
| Android 16 (Baklava) | 36 | ✅ Supported |
| Android 15 | 35 | ✅ Supported |
| Android 14 | 34 | ✅ Supported |
| Android 13 | 33 | ✅ Supported |
| Android 12 / 12L | 31–32 | ✅ Supported |
| Android 11 | 30 | ✅ Supported |
| **Android 10** | **29** | ✅ **Minimum supported** |
| Android 9 Pie | 28 | ❌ Not supported |
| Android 8 / 8.1 | 26–27 | ❌ Not supported |
| Android 7 and below | ≤25 | ❌ Not supported |

> **Why Android 10 minimum?** The Gboard 18.x engine that powers Qwerton requires Android 10 (API 29). This is a hard architectural limit that cannot be changed without replacing the entire keyboard engine with an older Gboard version.

### Processor Architecture

| Architecture | Status |
|---|---|
| **arm64-v8a** (64-bit ARM — most phones 2017+) | ✅ Supported |
| armeabi-v7a (32-bit ARM — older phones) | ❌ Not supported |
| x86 / x86_64 (emulators) | ❌ Not supported |

### Specific Device Examples

| Device | Android | Architecture | Compatible? |
|---|---|---|---|
| Realme C11 (2020) | Android 10 | arm64-v8a | ✅ Yes |
| Realme C11 (2021) | Android 11 | arm64-v8a | ✅ Yes |
| Realme 7A (Android 10 firmware) | Android 10 | arm64-v8a | ✅ Yes |
| Realme 7A (Android 9 firmware) | Android 9 | arm64-v8a | ❌ No — Android 9 |
| Realme C2 | Android 9 | arm64-v8a | ❌ No — Android 9 |
| Realme Narzo 20A | Android 10 | arm64-v8a | ✅ Yes |
| Samsung Galaxy A12 | Android 10+ | arm64-v8a | ✅ Yes |
| Xiaomi Redmi 9A | Android 10 | arm64-v8a | ✅ Yes |

---

## How to Install (Sideload)

### Step 1 — Download the APK

Download the latest `Qwerton.apk` from the [Releases page](https://github.com/Tcode-Motion/Qwerton/releases).

### Step 2 — Enable Installing from Unknown Sources

On Android 10 and newer:
1. Open **Settings**
2. Go to **Apps** → tap the **⋮ menu** → **Special app access**
   *(On some devices: Settings → Security → Install unknown apps)*
3. Find the app you will use to open the APK (e.g. **Files by Google**, Chrome, or your file manager)
4. Toggle **Allow from this source** → **ON**

### Step 3 — Install

1. Open your file manager and navigate to the downloaded `Qwerton.apk`
2. Tap the file → tap **Install**
3. Wait for installation to complete

### Step 4 — Handle Play Protect Warning

Google Play Protect may show:
- *"App not installed as app appears unsafe"*
- *"Unsafe app blocked"*
- *"Play Protect can't verify this app"*

**This is expected for sideloaded APKs and is not a real threat.** To continue:
1. Tap **More details** or **Learn more**
2. Tap **Install anyway**
3. Tap **Install** to confirm

### Step 5 — Enable Qwerton

After installation:
1. Open the **Qwerton** app
2. Tap **Enable Qwerton** → Android system settings open
3. Find **Qwerton** in the list → toggle it **ON**
4. Android shows a warning about keyboards — tap **OK** (this warning appears for all 3rd-party keyboards)
5. Go back to Qwerton → tap **Switch to Qwerton**
6. Select **Qwerton** from the input method picker

---

## Troubleshooting

### "App not installed" (no details)

Most likely an **older version with a different signature** is already installed.

**Fix:**
1. Go to **Settings → Apps**
2. Find **Qwerton** (or **PixelBoard** if you used an older name)
3. Tap **Uninstall**
4. Try installing again

### "INSTALL_FAILED_OLDER_SDK"

Your Android version is below 10. **Qwerton requires Android 10 (API 29) or newer.** See compatibility table above.

### "INSTALL_FAILED_NO_MATCHING_ABIS"

Your phone uses a 32-bit processor (armeabi-v7a). Qwerton only supports 64-bit ARM (arm64-v8a). This phone is not compatible.

### "Package appears to be corrupt"

The APK download may be incomplete. Delete the file, re-download it, and try again.

### Keyboard doesn't appear after enabling

1. Make sure you completed Step 5 (both Enable AND Switch steps)
2. Open any app with a text field and tap it
3. If the keyboard still doesn't appear, restart the phone

### Voice typing types in the wrong language

This is fixed in Qwerton v1.0.2+. Select your language in the keyboard settings, then tap the microphone — it will now type in your selected language's native script.

---

## Contact

Developer: **T Code Motion**
Email: [tcodemotion@gmail.com](mailto:tcodemotion@gmail.com)
Website: [qwerton-keyboard.web.app](https://qwerton-keyboard.web.app)
Privacy Policy: [qwerton-keyboard.web.app/privacy-policy](https://qwerton-keyboard.web.app/privacy-policy)
