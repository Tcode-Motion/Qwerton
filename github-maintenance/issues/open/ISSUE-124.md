# Issue #124: [Bug] Missing "Fix it" grammar chips and inaccurate next-word predictions on v1.3.3

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @Giorgio800
- **Created**: 2026-10-31T14:23:13Z
- **Updated**: 2026-10-31T14:24:13Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/124
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
### Describe the bug
Despite updating to **v1.3.3**, I am still not getting the "Fix it" / grammar correction chips. For example, when typing incorrect phrases like *"He have it"*, no automatic grammar suggestions appear above the keyboard.

Additionally, next-word predictions are frequently inaccurate or irrelevant, particularly when using a bilingual layout (Italian/English).

This is a follow-up to closed issue #109.

### Steps to Reproduce
1. Update to PixelBoard v1.3.3 with Italian & English keyboard layout enabled.
2. Type a sentence with a grammatical error in English (e.g., "He have it").
3. Observe that no "Fix it" chip or inline grammar correction appears in the suggestion bar.

### Environment
- **PixelBoard Version:** v1.3.3
- **Languages / Layout:** Italian & English (IT · EN)
- **Build:** ReVanced / Custom build

### Expected Behavior
- Inline grammar corrections ("Fix it") should show up automatically above the keyboard.
- Next-word suggestions should accurately adapt to the active typing language.

<img width="1267" height="1365" alt="Image" src="https://github.com/user-attachments/assets/58619bc7-2eb3-4b6e-a7fa-de379b35af99" />


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
