# Issue #148: Key labels not middle-aligned

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @furstyferret-dev
- **Created**: 2026-11-09T10:51:08Z
- **Updated**: 2026-11-14T05:27:26Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/148
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
<img width="1060" height="1005" alt="Image" src="https://github.com/user-attachments/assets/bea98c8e-1797-4f83-8bdc-0ba6f6a81ca6" />

Since updated to version 1.3.3.


### Community Comments:

> **@Akshayykadam** (2026-11-14T05:27:26Z):
>
> Hi @furstyferret-dev ! Thanks for reporting this.
> 
> ### Why this happens
> In Gboard, keys on the top row (`Q`–`P`) share space with the small number hints (`1`–`0`) at the top, which pushes the main letters slightly toward the bottom. The other rows don't have hints, so their letters sit in the vertical center.
> 
> Starting in version 1.3.3, the combination of the new **Google Sans** font (which has slightly taller letters) and **rounded keycaps** makes this height difference much more noticeable.
> 
> ### Quick workarounds
> If you want all rows to look evenly centered:
> 1. **Enable Number Row** (*Recommended*): Go to **Gboard Settings → Preferences → Number row**. This moves the numbers to their own row and centers the top-row letters just like the other rows.
> 2. **Turn off Rounded Keys**: In PixelBoard settings, turning off rounded keycaps gives the letters more vertical room.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
