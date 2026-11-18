# Issue #90: ​[Bug/Feature] Voice commands broken (v1.3.0+) & Auto-translate idea

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @anis-mondal
- **Created**: 2026-10-25T03:51:31Z
- **Updated**: 2026-10-25T15:42:43Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/90
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi Akshay, thanks for creating PixelBoard! I have a bug report and a feature request:

1. Bug: Contextual Voice Commands Stopped Working 
Since v1.3.0, post-dictation commands like "Translate to Bengali" or "Fix grammar" no longer edit the previously dictated text. Rambler now just types the command literally instead of executing it.

​2. Feature Request: Auto-Translate for Unsupported Languages
For unsupported languages like Bengali: If the Bengali keyboard layout is active, could PixelBoard automatically send a background prompt to translate Rambler's English transcription into Bengali before inserting the text?


### Community Comments:

> **@Akshayykadam** (2026-10-25T15:17:33Z):
>
> Hey @anis-mondal,
> 
> Thank you for the detailed feedback and for supporting PixelBoard!
> 
> Here is the update on both points:
> 
> ---
> 
> ### 1. Bug Fix: Contextual Voice Commands ("Translate to...", "Fix grammar", etc.)
> **This is officially fixed in the new [PixelBoard v1.3.2](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.2) release!**
> 
> #### What happened:
> In v1.3.0, when we added verbatim transcript restoration to stop Rambler from generating conversational AI answers to spoken sentences, it checked `intent != 0`. This inadvertently caught contextual commands (`INTENT_REWRITE` = 3, `INTENT_EDIT` = 1, `INTENT_EDIT_HISTORY` = 2) and overwrote them with the literal spoken words.
> 
> In **v1.3.2**, we isolated verbatim restoration strictly to `INTENT_COMPOSE` (intent 4). All contextual commands like **"Translate to Bengali"**, **"Fix grammar"**, **"Clear that"**, and **"Undo"** are now allowed to pass through and execute natively on previously dictated text.
> 
> #### How to update:
> - **Direct In-App Update (Easiest)**:
>   Open **PixelBoard Settings** ➔ Scroll down to the bottom ➔ Tap **PixelBoard updates** ➔ Check for updates & install directly.
> - **Manual APK Download**: [PixelBoard-1.3.2.apk](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.2/PixelBoard-1.3.2.apk)
> - **Morphe Patch Bundle**: [patches-1.3.2.mpp](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.2/patches-1.3.2.mpp)
> 
> ---
> 
> ### 2. Feature Request: Auto-Translate for Unsupported Languages (Bengali, etc.)
> This is a really thoughtful idea. 
> 
> However, now that contextual commands are restored in **v1.3.2**, you can seamlessly use:
> > Dictate in English ➔ immediately follow up with **"Translate to Bengali"**
> 
> ---
> 
> Please update to **v1.3.2** and let us know if your contextual commands are working properly again!

> **@anis-mondal** (2026-10-25T15:42:43Z):
>
> Thank you so much for the quick update! I have installed v1.3.2 and the voice commands are working perfectly now. Great work!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
