# Issue #15: Voice button in different place

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @adrianratajczak
- **Created**: 2026-10-12T10:49:49Z
- **Updated**: 2026-10-14T14:35:50Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/15
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi, first of all, thanks for the app—it works great! However, I'm having an issue with the current button placement and usability. The button is so close to the edge that I can't use it comfortably, especially while on the move. I noticed that I don't use language switching, and the long-press action on the spacebar is free. Would it be possible to add an option to trigger dictation via a long-press on the spacebar, or place the icon to the right of the spacebar at the expense of a narrower space key?


### Community Comments:

> **@Akshayykadam** (2026-10-14T14:35:50Z):
>
> Hi @adrianratajczak,
> 
> Glad to hear the app and voice typing are working great for you!
> 
> Remapping the spacebar long-press or inserting an extra key next to the spacebar would require invasive modifications to Gboard's native XML layout templates and gesture dispatch pipelines across dozens of language layouts. To keep PixelBoard stable and as close to stock Gboard as possible, I avoid rewriting core keyboard layouts.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
