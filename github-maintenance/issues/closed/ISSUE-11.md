# Issue #11: Bangla/Bengali voice input does not work

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @saaiful
- **Created**: 2026-10-12T04:45:50Z
- **Updated**: 2026-10-12T06:21:50Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/11
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
When using Bengali voice typing in rambler mode, it doesn't work properly. It types Bangla in phonetic/latin, not in Bengali font. But the normal Gboard Bangla dictation feature does work, that types in proper Bengali.


### Community Comments:

> **@Akshayykadam** (2026-10-12T06:21:48Z):
>
> Hi @saaiful ,
> 
> Thanks for reporting this! This is a known limitation with Google's Rambler (Agentic Dictation) neural speech model rather than a bug in PixelBoard.
> 
> Why this happens:
> Rambler vs. Standard ASR Engines:
> Standard Voice Typing (Works): Uses Google's traditional speech recognition pipeline (GoogleAsrService / S3 ASR), which has mature acoustic models explicitly trained to output native Bengali script (বাংলা হরফ, e.g., "কেমন আছেন").
> 
> Rambler Mode (Outputs Latin Phonetics): Rambler is Google’s Gemini-powered dictation model designed for conversational speech cleanup (filler word removal, false starts, auto-punctuation). Google has currently trained native script generation only for Tier-1 languages (English, German, French, Spanish, Japanese, etc.). For Indic languages like Bengali, the Rambler model pipeline defaults to English/Latin phonetic transcription (transliterating sounds into Banglish like "kemon achen" or "ami bhalo achi").
> 
> Model Weights vs. Patch Scope:
> PixelBoard patches bytecode, feature flags (enable_agentic_dictation, etc.), and gating checks to unlock Rambler across devices. However, the actual speech-to-text token generation is performed inside Google's proprietary on-device/cloud neural network weights. Since Google hasn't baked native Bengali script decoding into the Rambler model yet, patches cannot force it to produce Bengali Unicode characters.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
