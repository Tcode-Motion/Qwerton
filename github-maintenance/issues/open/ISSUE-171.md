# Issue #171: Autocorrect does not learn and does not respect dictionary

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @stanlrt
- **Created**: 2026-11-17T14:52:25Z
- **Updated**: 2026-11-17T14:57:09Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/171
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Note: this is a bug also present in the original Gboard since at least 1 year.

If I "teach" autocorrect that _ig_ is a valid word (and should not be corrected to _if_) by pressing the left item of the suggestion strip, Gboard/PixelBoard never learns and keeps correcting, forever.

Even if I add _ig_ to the "All languages" dictionary, it keeps correcting.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
