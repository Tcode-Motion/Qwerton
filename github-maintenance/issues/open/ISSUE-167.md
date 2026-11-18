# Issue #167: Bug] Rambler voice input appends duplicate text instead of replacing when editing mid-sentence

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @amod19s
- **Created**: 2026-11-14T11:51:57Z
- **Updated**: 2026-11-16T17:46:37Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/167
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
### Description
When using **Rambler** voice input in PixelBoard to edit existing text mid-sentence (such as replacing or adding a word), PixelBoard fails to replace the original text. Instead, it retains the original sentence and appends the newly dictated/edited text immediately after it, resulting in duplicate and nonsensical sentences. This significantly impacts workflow in the latest update.

*(Note: This appears to be the opposite behavior of #134, where existing text was unexpectedly overwritten—here, mid-sentence edits fail to replace and cause duplication.)*

### Steps to Reproduce
1. Dictate or type a complete sentence into a text field using PixelBoard with Rambler active (e.g., `"I will meet you at the office tomorrow"`).
2. Place the cursor mid-sentence or attempt a voice edit to replace or insert a word (e.g., changing `"office"` to `"station"`).
3. Complete the Rambler dictation session.

### Expected Behavior
The targeted word or phrase should be replaced cleanly in place (e.g., `"I will meet you at the station tomorrow"`).

### Actual Behavior
The original sentence remains intact and the edited version is appended immediately after it, creating duplicated text (e.g., `"I will meet you at the office tomorrow I will meet you at the station tomorrow"`).

### Environment
- **PixelBoard Version:** 1.3.4
- **Device:** Google Pixel 10 Pro XL
- **Android Version:** Android 17 (Security Patch: October 5, 2026)



### Community Comments:

> **@Akshayykadam** (2026-11-14T15:12:02Z):
>
> Thanks for reporting this! I have addressed the issue in commit b67ef21, and the fix will be included in the next update.

> **@gmjh123** (2026-11-16T17:46:37Z):
>
> I also have this exact same problem. Additionally, in Gmail, there is a prompt to come up with Help me to write swipe. In the current version of Pixel board, it isn't possible to remove this, and it inserts the words "Help me to write swipe". And after that, everything I write has a copy of what I previously wrote and then adds the extra sentence underneath it.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
