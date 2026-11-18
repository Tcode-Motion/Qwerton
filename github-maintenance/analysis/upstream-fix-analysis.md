# 🧩 Upstream Fix Audit & Baseline Verification (v1.3.5)

> **Detailed audit of fixes delivered in official PixelBoard releases and their verification status in NovaBoard.**

---

| Issue ID | Upstream Commit / PR | Fixed Feature | Verification in NovaBoard Source |
| :--- | :--- | :--- | :--- |
| **#168** | Commit `417ff1f` | Native Split Readiness Gate | Verified in `pixelboard-patches/patches/.../advancedvoice/` |
| **#165** / **#146**| PR #165 | 1.5s Rotation Grace Period | Verified in `GboardAdvancedVoiceRuntime.java` |
| **#167** | Issue #167 | Speech Diff Mid-Sentence | Verified in speech replacement delta logic |
| **#154** | Issue #154 | Anti-Drift Language Lock | Proactive parallel ASR disabled in Rambler policy |
| **#166** | Issue #166 | Clipboard Reinsertion Fix | Text duplication on dictation start eliminated |
| **#129** | PR #129 | 24h Retention & 100 Clips | Verified in `GboardClipboardDefaultRetentionPatch.kt` |
| **#108** | PR #108 | Voice Toolbar Minimize Key | Verified in `GboardRamblerMinimizeKeyPatch.kt` |
| **#94** | PR #94 | Personal Dictionary Keys | Verified in `GboardExpressionCorpusPatchState.kt` |
