# Issue #35: Autocorrect needs improvement

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Compatibility issue`
- **Priority**: `Medium`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @Benestinlinson
- **Created**: 2026-10-14T16:48:59Z
- **Updated**: 2026-10-14T18:53:03Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/35
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
In normal case a keyboard should learn the users usage pattern and words they frequently use, For example the Google keyboard official build just only takes few days like four or five days maximum for studying users frequently used words and usage patterns in normal case, So the Google keyboard will suggest the words which we try to type when we just type the first two letters of the word. Also the Google keyboard will automatically suggest the emojis which we use with that specific words. But on this pixelboard it is taking too much time to learn the new words and also it is not suggesting as correct as Google keyboard does, But still the pixelboard is suggesting the frequently used words but still it's not consistent like it is not always showing like that. Sometimes it will correctly suggest and sometimes it will not suggest correctly. It is not consistent, it's unstable. The autocorrect should be improved with the latest update. Also It is not showing the commonly used emojis with the typed words and also it is not automatically showing the words when we type the first two letters which we use very frequently. So I think the pixelboard should be improved in the case of autocorrection. And that glide to type is also inconsistent, sometimes it will show the correct words we try to type but sometimes it will show wrong words.




### Community Comments:

> **@Akshayykadam** (2026-10-14T18:53:03Z):
>
> Hey @Benestinlinson,
> 
> Thanks so much for pointing this out! You were completely right because of the renamed package, Gboard was falling back to a slow learning threshold (it required typing a word 4 times before remembering it), and the emoji prediction and glide gesture decoders were turned off by default.
> 
> I just fixed all of this in the new **[PixelBoard v18.4.1-V3](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V3)** update:
> 
> - Words you frequently use are now learned immediately and suggested right after typing the first 2 letters.
> - Emojis matching your typed words will now automatically pop up in the suggestion strip.
> - Autocorrect and glide typing are much more stable and accurate now (fixed the gesture touch decoder).
> 
> You can grab the updated APK directly here:
> [**PixelBoard-18.4.1-V3.apk**](https://github.com/Akshayykadam/PixelBoard/releases/download/v18.4.1-Stable-V3/PixelBoard-18.4.1-V3.apk)
> 
> Give it a spin and let me know how the typing feels now!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
