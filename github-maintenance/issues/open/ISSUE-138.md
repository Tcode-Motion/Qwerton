# Issue #138: Large pasted text auto-modifies without user prompt & Tone Rewrite outputs feel robotic/unnatural

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `AI Writing Tools`
- **Author**: @Narendraparidwal
- **Created**: 2026-11-04T13:00:43Z
- **Updated**: 2026-11-10T05:03:39Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/138
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
There are two major issues regarding the text manipulation and generative rewriting features in Gboard (Pixel Keyboard):
​Unprompted Auto-Modification on Pasting Large Text:
Whenever a long paragraph of text is pasted into an input field/chat box, the keyboard frequently auto-transcribes, refreshes, or modifies the text's tone without any manual trigger or confirmation from the user. Large clipboard inputs should stay strictly intact unless the user explicitly taps "Proofread" or an AI action chip.
​Subpar Quality and Natural Flow in Tone Rewriting:
The current tone adaptation (Professional, Casual, Friendly, etc.) produces sentences that feel overly literal, stiff, and "raw." In comparison, third-party generative keyboards (such as Type Smart AI on the Google Play Store) generate far more natural, fluent, and context-aware outputs. Gboard's underlying tone transformation model needs tuning to output human-like, coherent prose rather than rigid, mechanical rephrasings.

App Name: PixelBoard  
​Installed Version: v1.3.3  
​Base Gboard Version: v18.5.3 (Release)  
​Package Name: com.akshaykadam.pixelboard  
​Author: Akshay Kadam (@Akshayykadam)  
​Device: Lava Storm 5G
​Android Version: Android 14


### Community Comments:

> **@Akshayykadam** (2026-11-10T05:03:39Z):
>
> Hi @Narendraparidwal ,
> 
> Thanks for reporting this issue! This has been addressed and fixed in the latest **PixelBoard v1.3.4** release.
> 
> You can check out the full release details and download the updated build here:
> 
> - [**Release Notes (v1.3.4)**](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.4)
> - [**Direct APK Download (PixelBoard-1.3.4.apk)**](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.4/PixelBoard-1.3.4.apk)
> 
> Please give this version a try and let us know if everything works smoothly for you. Thanks for your support!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
