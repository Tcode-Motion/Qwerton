# Issue #17: Clipboard is always empty

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Documentation issue`
- **Priority**: `Low`
- **Subsystem**: `Extended Clipboard`
- **Author**: @carburano
- **Created**: 2026-10-12T12:49:26Z
- **Updated**: 2026-10-14T14:20:53Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/17
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Copy actions are not being saved to the clipboard. The most recent item appears as a quick suggestion, but opening the clipboard shows it is always empty.


### Community Comments:

> **@d0x360** (2026-10-12T22:04:45Z):
>
> Interesting. I just double-checked myself and I'm not having any issues there. I'm on a Pixel 10 Pro XL, not that that should matter.

> **@andreyyaremenko** (2026-10-12T23:26:01Z):
>
> On the Pixel 9 Pro XL everything is ok too. I compiled it from the Gboard apk and the patch using Morphe.

> **@carburano** (2026-10-14T06:06:51Z):
>
> I think it's working only on Pixel devices. I own Vivo X300 Ultra and Galaxy Fold8 and it doesn't work

> **@Akshayykadam** (2026-10-14T14:20:53Z):
>
> Hi @carburano,
> 
> This issue affecting Samsung One UI and Vivo (OriginOS / FuntouchOS) devices has been resolved in **[PixelBoard v18.4.1-V2 (Patch Bundle v1.0.6)](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V2)**.
> 
> Implemented a hook on `onStartInputView` to guarantee `ClipboardManager` listener initialization and sync copied text directly into the clipboard drawer history, bypassing OEM background clipboard suppression.
> 
> Please update to **v18.4.1-V2** and let us know if your clipboard history syncs properly now!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
