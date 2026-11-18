# Issue #36: Rambler direct speaking

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @pokorny-mi
- **Created**: 2026-10-14T16:50:13Z
- **Updated**: 2026-11-10T14:50:13Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/36
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi, I’m from the Czech Republic, so my native language is Czech. I’ve set Czech as my primary language for voice dictation, but about 50% of the time, Rambler transcribes my speech into Slovak instead.

Is it a bug between my phone and my hands, or is there something else I can do to fix it? 😄

Thanks,
Michal


### Community Comments:

> **@Akshayykadam** (2026-10-15T12:53:40Z):
>
> Hi @pokorny-mi 
> 
> Haha, definitely not a bug between your phone and your hands! 
> 
> Because Czech and Slovak are closely related West Slavic languages with high mutual intelligibility and overlapping vocabulary/phonetics, Google's **Rambler multilingual Language Identification (LID)** engine can sometimes aggressively misclassify your speech into Slovak.
> 
> Here are a few steps to lock Rambler strictly into Czech:
> 
> ### 1. Remove Slovak from Secondary Keyboard & System Languages
> If Slovak is added anywhere on your device, Gboard’s multilingual auto-detection will try to predict between Czech and Slovak on the fly:
> - Go to **PixelBoard Settings > Languages** and make sure only **Czech (Čeština)** is active (or ensure Slovak is removed if present).
> - Check your Android system **Settings > System > Languages & region** and verify Slovak isn't listed as a secondary system language.
> 
> ### 2. Check Voice Typing Primary Language
> - Open **PixelBoard Settings > Voice typing**.
> - If you see a **Languages** or **Offline speech** preference, ensure **Čeština** is explicitly set as the default/primary voice language.
> 
> ### 4. Pro-Tip for Rambler's Audio Classifier
> Because Rambler uses real-time acoustic context to identify languages, starting your utterance with distinct Czech phonetics or common Czech particles (e.g., words containing *ř*, *ě*, *ů*, or characteristic Czech intonation) will immediately lock the model into the Czech tokenizer from the very first word!
> 
> Hope this helps! Let me know how it goes! 🇨🇿

> **@pokorny-mi** (2026-11-10T14:50:13Z):
>
> I have completed all the troubleshooting steps you recommended. However, voice recognition still transcribes my speech in the wrong language, such as Ukrainian, Polish, Slovak, etc., instead of Czech.
> 
> There should be a strict rule requiring voice recognition to use only the languages explicitly selected in the language settings. It should not automatically detect or switch to other languages that have not been selected.
> 
> Please fix this issue.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
