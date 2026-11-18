# Issue #112: Word 365 for Android Bug?

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @injainja
- **Created**: 2026-10-29T08:39:11Z
- **Updated**: 2026-10-30T06:28:30Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/112
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi,

I’ve noticed a bug that I can’t reliably reproduce, but it happens fairly often when using Word for Android (Microsoft 365).

When I open an existing document containing text and place the cursor somewhere to dictate additional text, things often don’t work as expected. Sometimes only the last word appears, sometimes the dictated text ends up in a different location in the document, and sometimes everything works just fine.

Interestingly, once it starts working properly, it continues to work reliably until the next time.

Unfortunately, I haven’t been able to narrow down the cause, but perhaps this information is useful, or maybe other users have experienced something similar.

Best regards!


### Community Comments:

> **@injainja** (2026-10-29T19:15:18Z):
>
> I’ve now conducted some further tests and can reproduce the issue quite reliably.
> 
> When I open a ".dotx" document template, place the cursor anywhere in the document, and immediately start voice recognition, the screen remains blank and nothing is inserted.
> 
> However, if I first type one or two characters and then start voice recognition, the recognized text is inserted correctly, but the characters I typed beforehand are overwritten.

> **@injainja** (2026-10-30T06:02:51Z):
>
> I've continued experimenting, and the issue occurs in both mobile and desktop view.
> 
> There is another related phenomenon: whenever I make another voice input in that same line, the cursor jumps back to the very beginning of the document. I then scroll down again and continue typing, but as soon as I make another voice input, it jumps back to the top again.
> 
> Interestingly, if I tap somewhere else in the document, for example at the very bottom, and then make a voice input, the dictated text is still inserted at the position where the previous voice input was inserted. The cursor then jumps back to the very beginning of the document again.
> 
> So it seems that the insertion point remains fixed at the last voice input position, even when I manually move the cursor elsewhere.

> **@injainja** (2026-10-30T06:28:30Z):
>
> Video:
> 
> https://youtube.com/shorts/BmzZCvrZuzw


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
