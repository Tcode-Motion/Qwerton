# Issue #131: [Bug] Rambler Voice Typing converts Bengali speech into English text after switching to Bangla

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @cbamit
- **Created**: 2026-11-02T05:17:01Z
- **Updated**: 2026-11-08T10:36:32Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/131
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
After switching the keyboard language to Bangla (Bengali), enabling Rambler voice typing and speaking in Bengali results in English text being typed instead of Bengali text.

Steps to Reproduce

1. Open the keyboard.
2. Switch the keyboard language to Bangla (Bengali).
3. Enable Rambler voice typing.
4. Speak something in Bengali.
5. Observe the transcribed text.

Expected Behavior

When the keyboard language is set to Bangla, Rambler should recognize Bengali speech and convert it into Bengali text.

Actual Behavior

Despite selecting Bangla as the keyboard language, Rambler transcribes Bengali speech into English text (English characters).

Impact

This makes Bengali voice typing inconvenient and prevents users from properly using voice input in their native language.

Additional Information

- Keyboard language: Bangla (Bengali)
- Pixelboard Version: 1.3.3
- Input method: Rambler Voice Typing
- Spoken language: Bengali
- Issue type: Voice input / Language recognition


### Community Comments:

> **@ujaRHR** (2026-11-08T10:36:32Z):
>
> Seems like the Rambler mode only supports Latin characters for now. But after writing your message in Banglish, you can just say "write in Bangla", and the whole message will be converted into Bangla characters.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
