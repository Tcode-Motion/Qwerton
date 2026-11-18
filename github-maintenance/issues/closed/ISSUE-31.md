# Issue #31: Bad allign of the text

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @pokorny-mi
- **Created**: 2026-10-13T17:53:07Z
- **Updated**: 2026-10-14T19:35:52Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/31
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi,

I’m using the Air Bank mobile banking app. When I try to transfer money from one account to another, I encounter this issue.

I haven’t noticed this behavior in any other app, only in this one, and only when following these specific steps.

I suspect that the long text strings in the app’s suggestion options cause alignment issues with the keyboard. The text in the last option is wrapped character by character, causing the row to become excessively tall.

Thanks for a fix. 

<img width="3000" height="4000" alt="Image" src="https://github.com/user-attachments/assets/bc0d9b01-c765-4256-a461-d3bb0a592ec5" />


### Community Comments:

> **@Akshayykadam** (2026-10-14T14:24:55Z):
>
> Hi @pokorny-mi,
> 
> Thank you for reporting this and providing the clear photo!
> 
> ### What is happening here
> Looking closely at the layout boundary in your photo:
> - **PixelBoard's interface** begins at the dark top toolbar (with the icons for Menu, Stickers, GIF, Clipboard, Settings, Theme, Mic) and includes the numeric keypad below it.
> - **The light-colored area above the keyboard**—which contains `500 CZK`, `1 000 CZK`, `3 000 CZK`, and the vertically wrapped `5 000 CZK`—is rendered entirely by the **Air Bank app itself** as its preset transfer amount chips, not by PixelBoard.
> 
> ### Why does this occur?
> 1. The Air Bank app lays out these 4 preset amount buttons horizontally in a single row.
> 2. Depending on your device's screen width and system **Display / Font Size** scaling, all 4 buttons together exceed the available horizontal width of the screen.
> 3. Because the Air Bank app layout does not have horizontal scrolling (`HorizontalScrollView`) or flex wrapping enabled on that row, the 4th button (`5 000 CZK`) gets squeezed into whatever tiny remaining width is left on the right edge.
> 4. Android's text renderer then forces the text in the 4th button to wrap character-by-character:
>    ```text
>    5
>    0
>    0
>    0
>    C
>    Z
>    K

> **@pokorny-mi** (2026-10-14T16:43:01Z):
>
> Hi, thanks a lot for your answer. I did't notice that there is the same behaviour at GBoard keyboard. So, thanks. I am a new big fan of your keyboard. 

> **@Akshayykadam** (2026-10-14T19:15:44Z):
>
> @pokorny-mi Haha, glad to hear that! Thanks a lot for the support, really appreciate it! ❤️
> 
> I’ve also updated the app with some more changes, so give it a shot! https://github.com/Akshayykadam/PixelBoard/releases/download/v18.4.1-Stable-V3/PixelBoard-18.4.1-V3.apk
> 
> 
> 
> Also, by any chance, if you are on Google Pixel, please also check out this. I have also created a patch to unlock the Pixel 11's Camera Looks and Creator Studio.
> 
> https://www.reddit.com/r/pixel_phones/s/n2kgA8TMti


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
