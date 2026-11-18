# Issue #93: Bengali-only voice mode choice in language settings (Standard/Rambler)

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @akashmahedy
- **Created**: 2026-10-25T08:22:41Z
- **Updated**: 2026-10-25T09:03:19Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/93
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Related: #83 and #80. Implementation: **PR #95**.

### Requested behavior

In **Settings → Languages → বাংলা → Language settings**, show a **Voice typing** choice with **Standard / Rambler**.

- Show it only for Bengali, including Bangladesh and India; hide it for English, Chinese and every other language.
- Default to **Standard**. Save the user's choice across layouts and restarts, separately per Bengali region.
- Apply that choice when the active keyboard is Bengali, even when the global dictation mode differs. Preserve the global selection and other languages' behavior.
- Explain that Standard is intended for Bengali-script dictation, while Rambler may still return Roman text with its present backend.

### Code and integration

PR #95 includes the native per-language UI hook, persisted settings, selected-input-language routing, explicit engine/flag overrides, English/Bengali labels and regression tests. The [implementation guide](https://github.com/akashmahedy/PixelBoard/blob/feat/bengali-voice-choice/docs/bengali-voice-choice.md) documents exact native anchors, source files, behavior and device checks.

Focused checks: UI 8/8, policy/settings/routing 29/29 and hook fixtures 4/4. Real APK methods were patched and serialized offline. Full project tests are blocked by the declared Morphe Gradle plugin dependency; Android UI, microphone and recognition-output checks remain pending. The PR is a draft for those checks.

Sources distinguishing ordinary Bengali recognition from advanced support: [Google's Bengali dictation announcement](https://blog.google/products-and-platforms/products/search/type-less-talk-more/), [advanced voice typing language list](https://support.google.com/gboard/answer/11197787?hl=en).



---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
