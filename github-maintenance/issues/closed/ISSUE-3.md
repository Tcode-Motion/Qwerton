# Issue #3: Battery drain: Rambler keeps GoogleAsrService bound after dictation (candidate fix tested)

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @PaoloDelCasale
- **Created**: 2026-09-22T12:45:43Z
- **Updated**: 2026-09-26T03:20:21Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/3
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
## Summary

On the original PixelBoard/Gboard 18.0.3 build, `GoogleAsrService` remained bound to PixelBoard after Rambler dictation ended, including during screen-off idle. Removing only the forced `enable_sticky_mic_background` flag did **not** fix the binding (details below).

A follow-up candidate also forces `immediately_end_dictation_on_keyboard_hidden=true`, while leaving the sticky-mic flag unforced and the other Advanced Voice flags unchanged. On one Samsung Galaxy S25 Ultra, Rambler still transcribes normally, the ASR binding is released after use, and subsequent battery attribution to PixelBoard and Google TTS is low. These are encouraging device-specific results, not a controlled A/B or proof that either individual flag is the sole cause.

## Environment

- Device: Samsung Galaxy S25 Ultra
- Original failing build: PixelBoard/Gboard 18.0.3
- Follow-up tested build: PixelBoard/Gboard 18.3.1 beta (arm64-v8a)
- PixelBoard package: `com.akshaykadam.pixelboard`
- Speech-recognition package: `com.google.android.tts`
- Active IME service: `com.akshaykadam.pixelboard/com.android.inputmethod.latin.LatinIME`

## Observed behavior

After using Rambler, `GoogleAsrService` remains bound even when dictation is no longer being used. Android reports PixelBoard as the caller:

    callingPackage: com.akshaykadam.pixelboard

with the binding:

    GoogleAsrService:com.akshaykadam.pixelboard

The service is bound rather than running as a conventional foreground service (`startForegroundCount=0`). Force-stopping `com.google.android.tts` does not hold: while PixelBoard remains the active IME, it binds the ASR service again without another Rambler session.

A baseline BatteryStats interval of approximately 4h08 showed:

- `com.google.android.tts`: active for the full sample, about 5m20s user CPU plus 2m33s kernel CPU, and approximately 16.8 mAh of screen-off CPU usage.
- PixelBoard: approximately 13.3 mAh of screen-off CPU usage in the same investigation.

Force-stopping the whole PixelBoard package is not a usable workaround because Android immediately falls back to Samsung Keyboard.

## Tested hypothesis: `enable_sticky_mic_background`

`GboardAdvancedVoice1803StockPolicy` includes this flag in `STOCK_FLAGS`:

    ENABLE_STICKY_MIC_BACKGROUND_FLAG = "enable_sticky_mic_background"

This makes `maybeForceStockFlag()` convert a stock `false` value to `true`. A test build removed only this flag from `STOCK_FLAGS`, leaving all other Advanced Voice/Rambler overrides unchanged.

The build passed its unit tests and Rambler still functioned, but a clean device-side BatteryStats test showed that the persistent service lifecycle was not fixed.

Test duration:

- 46m34s total
- 44m35s with the screen off

End-of-test service state still showed:

    GoogleAsrService:com.akshaykadam.pixelboard
    recentCallingPackage=com.akshaykadam.pixelboard
    isBindService=true

The client process was still PixelBoard, and `com.google.android.tts` was in a bound-background-service state. Screen-off attribution during this sample included:

- `com.google.android.tts`: approximately 3.23 mAh CPU
- PixelBoard: approximately 2.89 mAh CPU and 3.84 mAh mobile radio

Normalizing the ASR screen-off CPU estimate gives roughly 4.35 mAh/hour, compared with roughly 4.06 mAh/hour in the longer baseline. The shorter sample is not sufficient to claim a regression, but it provides no evidence of a battery improvement and conclusively shows that removing this one override does not release the ASR binding.

There was less service churn in the short test (`GoogleAsrService` launched once and `com.google.android.tts` spent much of the interval cached), so the flag may influence some microphone behavior. It is not, by itself, the control for the persistent `GoogleAsrService` binding.

## Follow-up candidate and device results (22–24 September 2026)

### Patch

The [test branch](https://github.com/PaoloDelCasale/PixelBoard/tree/fix/rambler-battery-drain) removes `ENABLE_STICKY_MIC_BACKGROUND_FLAG` from `STOCK_FLAGS` and adds `IMMEDIATELY_END_DICTATION_ON_KEYBOARD_HIDDEN_FLAG` to that set. All other forced Advanced Voice flags remain unchanged. The latter change is in [commit c2bd1e6](https://github.com/PaoloDelCasale/PixelBoard/commit/c2bd1e6722e33cbf9d0284e25a87297bddde26f4). The earlier sticky-mic-only test failed, so the later positive result should **not** be attributed to removing that flag alone.

### Functional and ASR-lifecycle checks

- A short test of the follow-up candidate recorded 8m03 on battery (6m54 screen-off). PixelBoard was estimated at 0.170 mAh, and `dumpsys activity services com.google.android.tts` showed no active service at the end. This short check alone was not sufficient to establish an overnight fix.
- The installed follow-up package reported `com.akshaykadam.pixelboard`, version `18.3.1.977415014-beta-arm64-v8a` (versionCode `176004238`). Rambler dictation still worked after overnight idle and again during the following day, according to the device user.
- After a Rambler session, a separate service dump approximately two minutes later reported `(nothing)`: no `GoogleAsrService` and no binding to PixelBoard.
- On 24 September, logcat recorded a dictation interaction ending at 11:49:13. A service dump at approximately 11:50 showed no `GoogleAsrService` or PixelBoard binding. A different `GoogleTtsService` was bound by `android`; this is not the stuck ASR connection described in this issue.

### Battery observations

- The 22–23 September BatteryStats interval was 16h36 on battery, of which 15h17 was screen-off. The beta package was installed about 34 minutes after the BatteryStats interval began. In that interval, Android estimated **3.00 mAh** for PixelBoard (including 1.24 mAh screen-off CPU and 87 ms screen-off wakelock) and **0.0377 mAh** for `com.google.android.tts`. At collection time, the ASR service was not active.
- The phone as a whole discharged about 1,945 mAh over that 16h36 interval. That is **not** PixelBoard's consumption and **not** an overnight-only figure. Between 00:00 and 07:30, the battery level changed from 41% to 33% (about 370 mAh by the charge counter); the device entered deep Doze for about 6h16 of that period. This residual whole-device idle drain remains a separate investigation.
- A second BatteryStats interval on 24 September ran **07:24–11:50**, not overnight: 4h25 on battery, 3h12 screen-off, and 1h13 screen-on. Android estimated **3.55 mAh** for PixelBoard and **0.101 mAh** for Google TTS, versus about 803 mAh discharged by the whole phone. PixelBoard's reported audio time was 23 seconds, all while the screen was on.

### Interpretation and limits

These observations support that the persistent PixelBoard → `GoogleAsrService` binding seen in the original report is no longer reproducible in this user's tested sessions, without breaking Rambler dictation. The earlier 46-minute sticky-mic-only test and the later beta tests differ in both patch set and Gboard base; they are **not** a matched A/B comparison. A package-version dump does not independently prove an installed APK's exact source commit, and a point-in-time service dump cannot prove continuous absence throughout the night. The fix should therefore be described as **validated on this S25 Ultra**, not as a guaranteed universal solution. Maintainer/reporter replication on other devices and a controlled comparison would be useful.

No upstream pull request is being opened as part of this issue update.



### Community Comments:

> **@Akshayykadam** (2026-09-26T03:20:21Z):
>
> Hi @PaoloDelCasale,
> 
> Thank you so much for this exceptionally thorough, disciplined, and well-documented investigation! The BatteryStats breakdown, `dumpsys` lifecycle tracking, and isolated flag testing between `enable_sticky_mic_background` and `immediately_end_dictation_on_keyboard_hidden` make this one of the highest-quality issue reports and contributions we've received.
> 
> ### Technical Assessment & Confirmation
> 
> Your analysis is completely accurate:
> 
> 1. **`enable_sticky_mic_background`**: As your 46-minute test showed, this flag belongs to `UniversalDictationUiManager` and only controls toolbar mic button persistence in the UI. It does not govern the lower-level ASR session lifecycle in `SmartDictation`, which is why dropping this flag alone did not release the IPC binder.
> 2. **`immediately_end_dictation_on_keyboard_hidden`**: This flag targets the `SmartDictation` session controller directly (`com.google.android.libraries.inputmethod.voice.smartdictation`). Outside of native Pixel system hooks, stock Gboard does not promptly deallocate the session. Forcing `immediately_end_dictation_on_keyboard_hidden = true` ensures that as soon as the keyboard is hidden (or the screen turns off), Gboard explicitly triggers the session shutdown sequence (`SMART_DICTATION_STOPPED` $\to$ `SMART_DICTATION_AUDIO_SESSION_CLOSED`), releasing `GoogleAsrService` in `com.google.android.tts`.
> 
> We also decompiled and verified the bytecode in both **Gboard 18.0.3** and **18.3.1**, confirming that this flag is recognized and fully wired across both releases.
> 
> ### Fix Integrated & Released in Patch v1.0.4
> 
> We have merged the fix into the codebase and bumped the patch bundle to **v1.0.4**:
> - Forced `immediately_end_dictation_on_keyboard_hidden = true`.
> - Unforced `enable_sticky_mic_background` so it preserves stock behavior.
> - Added regression unit tests to enforce this lifecycle policy going forward.
> - Rebuilt and signed release artifacts (`PixelBoard.apk` and `PixelBoard.mpp`).
> - Added formal credit and attribution to you in the commit history (as co-author), [`README.md`](https://github.com/Akshayykadam/PixelBoard#acknowledgements--credits), and [`RELEASE_NOTES.md`](https://github.com/Akshayykadam/PixelBoard/blob/main/RELEASE_NOTES.md).
> 
> Feel free to give the **v1.0.4** build a spin on your S25 Ultra whenever convenient. Thanks again for this fantastic contribution to the project!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
