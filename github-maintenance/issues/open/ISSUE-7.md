# Issue #7: Haptic feedback depends on system haptics setting on MagicOS (unlike stock Gboard)

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `General / Core`
- **Author**: @bovoro
- **Created**: 2026-10-07T19:47:57Z
- **Updated**: 2026-10-09T04:33:49Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/7
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi! First, thanks for maintaining PixelBoard.
I noticed a small compatibility difference on an Honor Magic 7 Pro running MagicOS. PixelBoard keyboard vibration does not work when the system-wide haptic feedback option is disabled, even when “Haptic feedback on keypress” is enabled inside PixelBoard.
Stock Gboard on the same device continues to provide keyboard vibration with that system option disabled.
I investigated this through ADB. PixelBoard keypresses appear in dumpsys vibrator_manager as:
performHapticFeedback(...)
ignored_for_settings
while stock Gboard generates successful TOUCH vibration effects.
Enabling the following system setting immediately makes PixelBoard haptics work:
adb shell settings put system haptic_feedback_enabled 1
This corresponds to MagicOS' global “Vibrations” UI toggle.
PixelBoard also works normally on my Lenovo tablet, so this seems to be a MagicOS/device-specific interaction rather than a general PixelBoard haptics failure.
Would it be possible for PixelBoard to use the same keyboard vibration path as stock Gboard, so its own haptic setting can work independently of the global system haptic-feedback toggle?
Thanks!


### Community Comments:

> **@Akshayykadam** (2026-10-09T04:16:19Z):
>
> Hi! Thank you so much for the detailed bug report and the ADB dumpsys vibrator_manager trace this is super helpful and pinpointed the exact issue immediately.
> 
> Root Cause
> Package Renaming & OEM Whitelisting: PixelBoard is package-renamed from com.google.android.inputmethod.latin to com.akshaykadam.pixelboard so it can coexist alongside stock Gboard. MagicOS (along with EMUI frameworks) has OEM-level policies in HwVibratorService / HwHapticFeedbackPolicy that explicitly whitelist the stock Google package name or preloaded system IMEs. Because PixelBoard has a custom package name, MagicOS treats it as a standard third-party app and strictly enforces the global haptic_feedback_enabled == 0 check, dropping keypresses under ignored_for_settings.
> 
> Gboard's Vibration Paths: When vibration strength is set to system default, Gboard delegates to View.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP). Without HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING, Android’s VibratorManagerService ignores the call when system-wide haptics are turned off.
> 
> Temporary Workaround
> While I work on the fix, could you check if this works for you on your Magic 7 Pro:
> 
> Go to PixelBoard Settings → Preferences.
> Open Vibration strength on keypress.
> Change it from "Default" to a manual millisecond value (e.g., 5 ms – 15 ms).
> In Gboard, setting an explicit millisecond duration often bypasses performHapticFeedback() and instead invokes Vibrator.vibrate(VibrationEffect.createOneShot(...)) directly with USAGE_TOUCH.
> 
> I will fix this in an upcoming release. I'll add a bytecode patch targeting Gboard's touch haptic dispatcher to enforce HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING (0x00000001) or route directly through the Vibrator service whenever PixelBoard's in-app haptic toggle is enabled.
> 
> Thanks again for reporting this! I will update this issue once the patch is ready.

> **@bovoro** (2026-10-09T04:33:49Z):
>
> Thanks! Glad the trace helped. One extra detail that may be useful: on my Magic7 Pro, I had already tested explicit manual vibration durations (including values much higher than 15 ms), and PixelBoard still remained silent while MagicOS global haptic feedback was disabled. dumpsys vibrator_manager continued showing PixelBoard through performHapticFeedback(...) as ignored_for_settings. It only started working immediately after enabling MagicOS “Vibrations” (haptic_feedback_enabled=1).  
> So on this PixelBoard/Gboard build, setting a manual duration doesn't appear to switch to the direct Vibrator.vibrate() path. Happy to test the patched build on the Magic7 Pro when it's ready. Thanks!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
