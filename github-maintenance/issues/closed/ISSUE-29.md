# Issue #29: Feature Request: Swipe-to-Switch Languages and Configurable Clipboard History Duration

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Extended Clipboard`
- **Author**: @vortexnode
- **Created**: 2026-10-13T11:09:07Z
- **Updated**: 2026-10-14T14:28:01Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/29
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi! Thanks for your work on PixelBoard. I have two feature requests that would make the keyboard even more convenient to use.

1. Switch languages by swiping on the spacebar

Could you add the ability to switch between configured keyboard languages by swiping left or right on the spacebar, similar to the functionality available in some other keyboard apps?

This would be especially useful for multilingual users who frequently switch between languages and prefer gestures over tapping the language switch key.

Ideally, this could be enabled or disabled in the settings.

2. Increase the clipboard history duration

Currently, clipboard items appear to expire after one hour. Would it be possible to increase this limit or make it configurable?

For example, options such as 1 hour, 6 hours, 12 hours, 24 hours, or never expire would be great. Even a longer fixed duration would be an improvement.

I understand that both features may require changes to the underlying Gboard code, so I would appreciate it if you could let me know whether they are technically feasible.

Thanks again for maintaining PixelBoard!


### Community Comments:

> **@injainja** (2026-10-14T04:27:25Z):
>
> Swiping on the space bar is not the ideal place because that is already taken up by the cursor movement.
> An expiration time for the clipboard would be great.

> **@vortexnode** (2026-10-14T11:54:12Z):
>
> Not quite. Moving the cursor through text is a matter of "pressing the space bar and dragging it," but what I'm asking for is implemented in many keyboards, such as the Samsung keyboard. And it doesn't interfere with movement at all. So, swiping the spacebar changes the language, and holding down the spacebar and moving it moves the cursor. That would be great. 

> **@Akshayykadam** (2026-10-14T14:28:00Z):
>
> Hi @vortexnode,
> 
> Thank you for the thoughtful suggestions and for taking the time to share your feedback!
> 
> PixelBoard's core philosophy is to keep the keyboard experience as close to clean, stock Gboard as possible focusing primarily on unlocking native Pixel-exclusive capabilities (AI Writing Tools, Material 3 Belka styling, Advanced Voice Typing) and resolving compatibility constraints for the standalone package.
> 
> Adding custom spacebar gesture overrides (which in stock Gboard is dedicated to cursor navigation) or modifying internal clipboard expiration retention engines would require heavy invasive modifications to Gboard's native input pipelines. This introduces maintenance overhead across upstream Gboard releases and moves away from our goal of maintaining a minimal, stock Gboard experience.
> 
> > **Tip for clipboard history**: If you need certain copied items to stay permanently without expiring after an hour, you can use Gboard's native **Pin** feature in the clipboard drawer pinned items remain indefinitely until manually unpinned or deleted.
> 
> I appreciate the suggestion, but to keep PixelBoard clean and aligned with stock Gboard behavior, I won't be implementing these custom features. Closing this for now, but thank you again for your support and feedback!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
