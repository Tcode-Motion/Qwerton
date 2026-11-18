# Issue #60: Emoji design?

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @hamishc66
- **Created**: 2026-10-19T03:17:30Z
- **Updated**: 2026-10-28T11:18:23Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/60
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hey there, I really love this app. I'm actually writing this issue using the Rambler feature on the app right now.

Anyway, I was just wondering, I'm on a Pixel and the normal Google emojis look quite good. But on Pixelboard, the emojis seem to be quite strange. They look fake almost, in my opinion.

I was just thinking maybe in a future version it would be really cool if you added an option to change emoji styles, or even auto-detecting if it was Samsung or Google or any other OEM to set the emojis to match the OEM's emojis.

I just think that would be cool because it looks a bit weird when I type an emoji and then it looks completely different in my text because of how my phone renders it. I know that developing apps is hard and I really appreciate this.


### Community Comments:

> **@Akshayykadam** (2026-10-28T11:18:23Z):
>
> Hi @hamishc66,
> 
> Thank you so much for the kind words! It's awesome to hear you're enjoying Rambler.
> 
> ### Why emojis look different
> 
> PixelBoard doesn't modify or replace any emoji designs it uses Google's standard **Noto Color Emoji** font bundled with Gboard (via Android's `EmojiCompat` library). 
> 
> The difference you're seeing happens because:
> 1. **In the keyboard**: Gboard displays Google's official Noto emoji set.
> 2. **In the text box**: Many apps (like WhatsApp, Twitter, etc.) or OEM systems render typed text using their own custom font or the device's system font, which can look different from what appears on the keyboard.
> 
> ### Can we add selectable emoji styles (iOS, Samsung, etc.)?
> 
> While this would be a really cool feature, bundling custom emoji font packs (like Apple iOS, Samsung, or JoyPixels) directly into the keyboard adds significant file size (~30–50 MB per font pack) and can lead to missing glyphs when new Unicode emojis are released.
> 
> That said, thank you for the thoughtful suggestion! We'll keep exploring whether lightweight font-switching or system-font matching is feasible in future releases without bloating the app.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
