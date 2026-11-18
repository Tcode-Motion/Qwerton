# 🧠 Deep Technical Issue Analysis & Architecture Impact

> **Comprehensive domain-by-domain assessment of open community issues against NovaBoard's decoupled architecture.**

---

## 1. Multilingual Language Cycling (PR #169)
- **Problem**: When a user configures multiple English variants or bilingual pairs, pressing the globe (`🌐`) key cycles through duplicate language layouts redundantly.
- **Solution**: PR #169 introduces a distinct language tag filter in the IME switcher loop.
- **Architectural Impact**: Minimal blast radius, fully isolated to extension runtime switcher. Recommended for immediate integration.

## 2. Rambler Mid-Sentence Speech Edit (Issue #167)
- **Problem**: When issuing a voice replacement command (*"replace X with Y"*), pre-existing surrounding text is occasionally duplicated if the cursor position shifts during ASR finalization.
- **Solution**: Cursor position snapshotting before speech delta application.

## 3. Quick Insert Toolbar Component (Issue #170)
- **Problem**: Quick Insert candidate injection in the suggestion strip fails on specific input connection types.
- **Solution**: Fallback to standard input connection commit when custom chip container is unattached.
