# Issue #153: Rambler is gone

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Compatibility issue`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @KyleSteve07
- **Created**: 2026-11-10T13:56:37Z
- **Updated**: 2026-11-14T19:47:37Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/153
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
After updating to PixelBoard 1.3.4.

If you turn off voice typing, leave the section and open it again... Rambler is gone... It can't be reenabled after, you're stuck with advanced voice typing.

Not tried to reset the app yet...


### Community Comments:

> **@Akshayykadam** (2026-11-11T06:26:03Z):
>
> @KyleSteve07 Are you using the patch or the APK for this installation?

> **@KyleSteve07** (2026-11-12T02:25:30Z):
>
> The given release apk

> **@Akshayykadam** (2026-11-12T03:00:23Z):
>
> Make sure you are using Pixelboard not Gboard. Maybe you are using Gboard.

> **@tripfish** (2026-11-14T19:47:37Z):
>
> Found the cause on 1.3.4 (Gboard 18.6.3.1002251336-release-arm64-v8a). It's the same pattern as #168.
> 
> `GboardRambler1803OfficialSelectorPatch` only knows the 18.0.3–18.5.3 targets (`Lnca;`, `Lmvq;`, `Laaeo;`, `Lmqk;`). On 18.6.3 none of them match, so it hits `else -> return@execute` and silently patches nothing. Without the Voice typing settings scope, PixelBoard forces `enable_agentic_dictation` / `config_agentic_dictation` only while the `enable_jetson` pref is true. As soon as `enable_jetson` becomes false, the flags stay off. After the next process restart, the Rambler/Standard selector disappears and there is no way back except clearing app data.
> 
> `enable_jetson` doesn't only become false when the user picks "Standard". Gboard writes it itself, e.g. in `AgenticDictationOnboardingManager` right after "Onboarding dismissal limit reached." (18.6.3: `Lfay;->b`). So users can lose Rambler without ever touching the selector, which may be what happened here.
> 
> **Steps to reproduce** (reproduced on device with 1.3.4)
> 1. Gboard settings → Voice typing → "Dictation type": select "Standard". The selector is still shown at this point.
> 2. Force stop the keyboard.
> 3. Open Voice typing settings again: the "Dictation type" selector is gone. Logcat shows no forced `enable_agentic_dictation`.
> 
> **Fix:** add the 18.6.3 targets. Same shapes as 18.5.3, only the names are shifted:
> 
> ```kotlin
> private val RAMBLER_1863_TARGETS = RamblerTargets(
>     layout = method(VOICE_SETTINGS, "aA", emptyList(), "I"),
>     setup = method(VOICE_SETTINGS, "aa", emptyList(), "V"),
>     create = method(VOICE_SETTINGS, "e", listOf("Landroid/os/Bundle;"), "V"),
>     selectionWrite = method(
>         VOICE_SETTINGS,
>         "aC",
>         listOf(
>             "Z",
>             "Lqpn;",
>             "Lcom/google/android/libraries/inputmethod/preferencewidgets/" +
>                 "CustomSelectorWithWidgetPreference;",
>             "Lcom/google/android/libraries/inputmethod/preferencewidgets/" +
>                 "CustomSelectorWithWidgetPreference;",
>         ),
>         "V",
>     ),
>     selectionRead = method("Lmut;", "a", listOf("Landroid/content/Context;"), "Z"),
>     defaultSelection = method("Lffh;", "hV", emptyList(), "V"),
>     micActivation = method("Lmjj;", "C", listOf("Landroid/content/Context;"), "Z"),
> )
> ```
> 
> and check it first in `execute`:
> 
> ```kotlin
> findMutableMethodOrNull(RAMBLER_1863_TARGETS.selectionRead) != null &&
>     findMutableMethodOrNull(RAMBLER_1863_TARGETS.layout) != null -> RAMBLER_1863_TARGETS
> ```
> 
> Verified in the built APK: `VoiceSettingsFragment.aA/aa/e` enter/exit the settings scope, `aC` and `Lmut;->a` call `updateOfficialSelection`, `Lffh;->hV` gets the default-selection suppression, and `Lmjj;->C` calls `shouldEnableAgenticDictation`.
> 
> Tested on Galaxy S25 Ultra (Android 17): same steps with the fix, the selector stays visible ("Standard" still selected), logcat shows `enable_agentic_dictation` being forced, and Rambler can be selected again and survives a restart.
> 
> Like in #168, I'd suggest failing or at least logging when no target set matches, so the next Gboard update doesn't break this silently again.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
