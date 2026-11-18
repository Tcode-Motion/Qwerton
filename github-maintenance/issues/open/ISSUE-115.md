# Issue #115: Feature request: option to always show the main suggestion in the center slot

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @xaviergonz
- **Created**: 2026-10-29T11:11:21Z
- **Updated**: 2026-10-29T11:11:21Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/115
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
**What happens now**

As in stock Gboard, where the main suggestion appears in the suggestion strip depends on whether the word I typed is correct:

- If the typed word is correct, it appears in the **left** slot.
- If it's misspelled, the correction appears in the **center** slot.

So the suggestion I'm most likely to tap moves between the left and the center, and I have to look at the strip every time before tapping.

**What I'd like**

An option to always put the main suggestion in the **center** slot, whether the typed word is correct or not. SwiftKey works this way, so the thumb always goes to the same place:

- Correct word, now: `[typed word] [suggestion] [suggestion]`
- Correct word, with the option: `[suggestion] [typed word] [suggestion]`
- Misspelled word: unchanged (correction in the center)

**Why**

This is the one thing that keeps me from using Gboard. It could be a toggle in PixelBoard's Advanced Settings, off by default, so Gboard's normal behaviour stays the same for everyone else.



---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
