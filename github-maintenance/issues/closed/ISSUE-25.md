# Issue #25: Feature request: microphone activity indicator during Rambler dictation.

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @Wolfsaf
- **Created**: 2026-10-13T03:14:56Z
- **Updated**: 2026-10-14T15:01:29Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/25
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi! Thank you for PixelBoard. I've been testing Russian dictation on my Samsung Galaxy Tab S6, and the results are amazing.

I use voice input for almost everything. Rambler handles punctuation, removes filler words and hesitations, and preserves my conversational style—even swear words. So far, I've barely needed to make any corrections. The text also appears almost instantly after I stop recording.

My only request is visual feedback while speaking: a waveform or microphone level indicator that reacts to my voice.

Currently, I only know dictation is active because the Cancel and OK buttons appear. Without any reaction to my voice, it feels like I'm talking into the void.

I don't actually need live transcription. Just seeing that the microphone is picking up my speech would make a huge difference.

I'm dictating this feedback using PixelBoard too. Thanks for making this available on other devices!

One more observation. I installed the keyboard on my Samsung Galaxy S20 FE running Android 13, and there the voice input has a nice animated color indicator in the long bar above the keys. On my Galaxy Tab S6 running Android 12, that indicator is missing.

I noticed almost the same difference earlier with the exact same version of Gboard. On Android 13, when I tapped the microphone button, the keyboard stayed on screen and voice input worked directly inside it. On Android 12, the keyboard disappeared and the standard Google Voice Typing window appeared instead.

So it looks like the difference is related to the Android version rather than the device or keyboard version.

Would it be possible to add some kind of fallback voice-input indicator for Android 12, so the keyboard could stay visible and still show that the microphone is listening? I understand that if the required API simply does not exist on Android 12, this might require a separate implementation or may not be possible at all.


### Community Comments:

> **@Akshayykadam** (2026-10-14T15:01:29Z):
>
> Hi @Wolfsaf,
> 
> Thank you so much for the fantastic feedback! It is great to hear that Rambler dictation with Russian is performing so well for your daily typing, auto-punctuation, and conversational style.
> 
> ### Why the difference exists between Android 12 and Android 13
> Your observation is **100% spot-on**. The difference in behavior is directly tied to changes Google made between Android 12 (API 31/32) and Android 13+ (API 33+):
> 
> 1. **Android 13+ (In-Keyboard Assistant UI)**:
>    - Google introduced new Assistant Voice Typing / Next-Generation Assistant (NGA) IPC protocols in Android 13.
>    - This allows Gboard to keep the keyboard completely visible while the Google App renders the native colored light bar / live waveform directly inside the suggestion strip.
> 
> 2. **Android 12 (Legacy Speech Architecture)**:
>    - On Android 12 and below, Google's speech recognition relies on legacy `SpeechRecognizer` / VoiceIME service bindings.
>    - While PixelBoard successfully unlocks the Rambler processing pipeline on Android 12 (which is why your Russian dictation and cleanup work so cleanly), Gboard's native UI layer falls back to the basic listening state (just the Cancel / OK buttons) because the in-keyboard animated Assistant lightbar component is hard-gated by Google to Android 13+ system APIs.
> 
> ### Feasibility of a Custom Fallback Indicator
> Building a custom microphone activity / waveform indicator for Android 12 would require:
> - Direct access to the live microphone audio stream or `onRmsChanged(float rmsdB)` audio levels.
> - Because speech recognition runs out-of-process inside the Google App / `GoogleAsrService`, Gboard does not directly handle the raw audio stream.
> - Creating a separate audio capture pipeline alongside the active speech recognizer would trigger Android microphone concurrency conflicts (`AudioRecord` contention), and injecting custom canvas visualizer views into Gboard's native layout would require significant, fragile bytecode rewrites.
> 
> Because of this system limitation, we unfortunately cannot easily backport the animated waveform or build a custom audio level indicator on Android 12. 
> 
> We will keep an eye on upstream Gboard updates to see if Google exposes any lighter-weight listening callbacks that we could hook for Android 12. Thank you again for such a detailed and technically insightful issue!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
