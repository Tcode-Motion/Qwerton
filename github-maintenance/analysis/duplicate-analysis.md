# 🔍 Duplicate Issue Clustering & Correlation Analysis

> **Identification of recurring bug reports, duplicate user queries, and root cause clusters.**

---

## 1. Cluster A: Display Orientation & Voice Typing Aborts
- **Root Cause**: Gboard destroys input views on device rotation, tearing down extension contexts.
- **Reported In**:
  - Issue #146: Voice typing stops when rotating screen.
  - Issue #165: PR addressing rotation grace period.
  - Issue #148: Keyboard restarts on fold/unfold.
- **Status in NovaBoard**: **Resolved in v1.3.5 Baseline** via 1500ms rotation grace period state machine.

---

## 2. Cluster B: Rambler Mid-Sentence Speech Duplication
- **Root Cause**: Speech diff calculation during in-line voice replacement overwriting or prepending text.
- **Reported In**:
  - Issue #167: Appends duplicate text instead of replacing when editing mid-sentence.
  - Issue #166: Reinserts clipboard items on dictation start.
  - Issue #158: Voice typing inserts repeated words after punctuation.
- **Status in NovaBoard**: Partially mitigated in v1.3.5; requires cursor-boundary synchronization.

---

## 3. Cluster C: Language Drift & ASR Locale Fallbacks
- **Root Cause**: Google speech ASR parallel decoding drifting to neighboring languages (e.g. Czech -> Slovak, Persian -> English).
- **Reported In**:
  - Issue #154: Voice dictation drifts to Slovak when speaking Czech.
  - Issue #172: Incorrect language recognition in Persian-English voice typing.
  - Issue #95: Bengali-only selector needed.
- **Status in NovaBoard**: Strict language policy enforced in v1.3.5; PR #169 enhances globe key cycling.
