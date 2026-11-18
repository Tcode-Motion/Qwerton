# Issue #127: Bug: Banglish Transliteration Stops Working After Typing an English Word

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Multilingual & Locales`
- **Author**: @thesakibalhasan
- **Created**: 2026-11-01T01:24:29Z
- **Updated**: 2026-11-15T11:39:50Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/127
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
When using Banglish input, the keyboard correctly converts English letters into Bengali. However, if I type an English word once, the transliteration seems to stop working.
Even when I continue typing in Banglish, the keyboard keeps showing English text instead of converting it into Bengali.
Expected Behavior: Banglish transliteration should continue working even after typing an English word, allowing users to mix Bengali and English naturally in the same sentence.
Actual Behavior: Once an English word is typed, all subsequent input remains in English until the input mode is manually switched.


### Community Comments:

> **@Plaban56** (2026-11-02T11:46:52Z):
>
> same issue! while typing Bengali if i input  one English word then whatever i want to type in Bengali it only uses English. switching back and fourth also doent help.

> **@thesakibalhasan** (2026-11-15T11:39:50Z):
>
> But I have a solution. You will notice that you can write Bengali even by drawing. When you cannot write Bengali even by typing Bengali, then writing some Bengali on the drawing will return to the Bengali keyboard. Only then will you be able to write Bengali again.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
