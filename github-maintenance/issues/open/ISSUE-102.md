# Issue #102: Rambler dictation outputs English when Arabic keyboard is active (depends on language list)

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Compatibility issue`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @hashim7771
- **Created**: 2026-10-26T04:20:43Z
- **Updated**: 2026-10-29T14:56:10Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/102
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Title: Rambler dictation outputs English when Arabic keyboard is active (depends on language list)

Description
With Arabic selected as the active keyboard language, Rambler voice typing transcribes into English instead of Arabic. Standard voice typing works in Arabic, and Google lists Arabic as a supported Rambler language, so this looks specific to how PixelBoard selects the dictation language.

Observed behavior
- With only Arabic in the PixelBoard language list: dictation always comes out in English.
- When English was also in the list/active: dictation came out in Arabic.
- After removing English again: it went back to English output.
So the dictation language does not seem to follow the active keyboard language. It may depend on the language list order or a stored default instead.

Expected behavior
Rambler should dictate in the language of the currently active keyboard (Arabic), as it does with Standard voice typing.

Steps to reproduce
1. Install PixelBoard and enable it as the default keyboard.
2. Set Voice typing > Dictation type to Rambler.
3. Keep only Arabic in the language list and switch to the Arabic layout.
4. Tap the mic and speak a full sentence in Arabic.
5. The text is typed in English.

Environment
- PixelBoard version: [fill in]
- Phone model / Android version: [fill in]
- System language: [fill in]
- Region/country: [fill in]

Related issues
#74 (non-English voice input only works in English), #11 (Rambler returns Latin text for Bengali), #93 (per-language voice typing mode based on active keyboard language).

Happy to test any build or provide logs.


### Community Comments:

> **@cryptoniumzee** (2026-10-29T14:56:10Z):
>
> I see this behavior also but not 100% of the time. But I would second the suggestion that the dictation should always return in the language of the selected keyboard. Because when I select the Arabic keyboard, I very often get dictation in languages that sometimes are not even selected—sometimes in Turkish, sometimes in other languages that I do not recognize.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
