# Issue #85: Feature Request: Support Personal Dictionary Words in Rambler Voice Typing

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @naman29nd
- **Created**: 2026-10-24T09:15:14Z
- **Updated**: 2026-10-24T14:14:33Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/85
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi Akshay! 👋

First of all, thank you so much for creating PixelBoard! I genuinely appreciate the work you've put into this project. Rambler voice typing works flawlessly on my phone, and I've also tested it on two or three other Android devices with equally great results. It's an amazing project, and I'm really glad I came across it!

I wanted to suggest a small improvement that could make the experience even better for users who rely on voice typing regularly.

Would it be possible to integrate the Personal Dictionary with Rambler voice typing?

Currently, PixelBoard allows us to add custom words to the Personal Dictionary, but those words don't seem to be recognised correctly when using Rambler dictation.

For example, my brand name is GEBA. I've added this word to my personal dictionary, and when I dictate it using WhisperFlow, it correctly transcribes it as "GEBA". However, when I say the same word using PixelBoard's Rambler, it often comes out as "GIBA".

It would be incredibly useful if Rambler could take custom dictionary words into account, either during transcription or through a post-processing correction step, if technically feasible.

I believe this could be especially helpful for people who frequently dictate brand names, people's names, technical terminology, or other uncommon words.

Of course, I understand that Rambler's underlying implementation may have limitations, so I'm not sure how feasible this would be. I just thought it might be a worthwhile improvement to explore.

Thank you again for your fantastic work on PixelBoard! I've already starred the repository and enabled notifications because I'm looking forward to seeing how this project evolves. Really appreciate what you're doing for the Android community! ❤️


### Community Comments:

> **@Akshayykadam** (2026-10-24T14:14:33Z):
>
> Hi @naman29nd! 
> 
> Thank you so much for the kind words, the support, and for testing PixelBoard across multiple devices! 
> This is a great feature request. Here’s a quick look at why this happens and how we can tackle it:
> 
> * **Keyboard vs. Voice Engine:** Standard typing uses Gboard's local engine (`Delight5`), which reads your Personal Dictionary directly. Rambler voice typing, however, runs through Google's closed ASR/Gemini speech model, which doesn't support custom hotword/phrase biasing from the client side like Whisper does.
> 
> While we can't alter the live acoustic decoding, **post-processing is definitely possible in PixelBoard**. 
> 
> We already intercept incoming Rambler text spans before they are committed via [`GboardRamblerDictationRuntime`](https://github.com/Akshayykadam/PixelBoard/blob/main/pixelboard-patches/extensions/extension/src/main/java/com/akshaykadam/pixelboard/extension/rambler/GboardRamblerDictationRuntime.java). We could potentially:
> 1. Load entries from Android's `UserDictionary` / Gboard personal dictionary.
> 2. Apply a lightweight phonetic / fuzzy matcher (e.g. Double Metaphone / edit distance) so words like `"GIBA"` automatically correct to `"GEBA"`.
> 3. Support direct dictionary shortcut expansion after dictation ends.
> 
> The main challenge is balancing accuracy to avoid false positives on common words. I’ll keep this issue open as an **enhancement** to experiment with a dictionary post-processing pass in an upcoming update.
> 
> Thanks again for the great suggestion!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
