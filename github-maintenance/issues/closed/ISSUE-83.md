# Issue #83: Bengali voice input is transcribed in Roman script (Banglish) instead of Bengali script

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @Rabby-XQ
- **Created**: 2026-10-23T13:20:54Z
- **Updated**: 2026-10-24T05:56:47Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/83
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
When I speak in Bengali using voice typing, the output appears in Roman script instead of Bengali script.
Steps to reproduce:
Set the voice input language to Bengali (Bangladesh).
Tap the microphone and say "কেমন আছো?"
Observe the transcribed text.
Expected behavior:
The text should appear in Bengali script: কেমন আছো?
Actual behavior:
The text appears in Roman script: Kemon acho?
Additional context:
The speech is recognized correctly, but the script is wrong. It looks like the Bengali words are processed by the English model, or transliterated afterwards.
Native Bengali voice typing on my keyboard produces correct Bengali script.


### Community Comments:

> **@shakil42051** (2026-10-23T19:28:45Z):
>
> Honestly, I've also noticed this thing, when I speak in Bengali, the words don't come out directly in Bengali, but the English text of the words comes out in Bengali.

> **@Akshayykadam** (2026-10-24T05:56:47Z):
>
> Unfortunately, Bengali support depends on Google's underlying voice typing engine, which currently doesn't provide the required support. I'll consider adding it if Google enables it in the future.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
