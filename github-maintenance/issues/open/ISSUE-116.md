# Issue #116: [Feature Request] Support native Devanagari script output for Hindi in Rambler dictation mode

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @pardesi79
- **Created**: 2026-10-29T14:56:06Z
- **Updated**: 2026-11-18T04:26:16Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/116
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi Akshay,
First of all, thank you so much for your continuous work on PixelBoard. I am visually impaired, and I rely heavily on TalkBack and voice typing for my daily work and college assignments. The recent TalkBack navigation and accessibility improvements in your latest version have made a huge positive difference in my day-to-day workflow. Truly appreciate your dedication to making this project accessible!
I am writing to share a suggestion regarding the voice dictation feature in your latest version.
Suggestion / Feature Request:
Currently, when dictating in Hindi using the Gemini "Rambler" voice typing mode, the engine transcribes speech phonetically into the Roman/Latin script (e.g., writing "namaste aap kaise ho") instead of native Hindi Devanagari script ("नमस्ते आप कैसे हो").
Key Observations:
 * Flawless English Support: The English voice typing under Rambler mode works exceptionally well. It cleans up hesitations, pauses, and filler words naturally, just like modern LLM-based dictation tools (similar to Wispr Flow).
 * Issue with Hindi Output: When speaking Hindi, even though the spoken words are recognized accurately, they are mapped to Latin characters rather than Devanagari script.
 * Difference with Standard Mode: Switching the dictation mode to 'Standard' does write in Devanagari, but doing so disables Rambler's intelligent features—such as automatic punctuation, hesitation removal, and smart phrasing—which are crucial for efficient dictation.
 * Layout Verification: Even when the keyboard layout is strictly set to pure Hindi (हिन्दी) instead of Hinglish (ABC -> हिन्दी), Rambler continues to output in Roman script.
Proposed Improvement:
Could you please consider adding support, a patch rule, or a toggle that forces native Devanagari script mapping whenever Hindi dictation is detected under Rambler mode?
This enhancement would make PixelBoard an indispensable tool for students and users who need to dictate academic material, notes, and messages in native Hindi without losing the benefits of Rambler's AI cleanup.
Thank you once again for your incredible contribution to the Android community and for supporting accessibility.



---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
