# 🎯 Implemented Fix: PR #169 - Globe Key Multilingual Duplicate Skipping

- **Target PR**: Upstream PR #169 (`Akshayykadam/PixelBoard/pull/169`)
- **Status**: `IMPLEMENTED & VERIFIED`
- **Target Branch**: `maintenance/github-issues-integration`
- **Commits Cherry-Picked**:
  - `972d810`: `feat: skip duplicate multilingual entries when cycling with the globe key`
  - `3df692f`: `test: cover language-cycle dedupe runtime, setting and patch wiring`
- **Author**: Community Contributor (`@Claude` via Anthropic)
- **Reviewed by**: Senior Reverse Engineering & Android Architecture Agent

---

## 1. Problem Statement & User Impact
When multilingual typing is configured in Gboard (e.g. English + German and German + English), Gboard generates distinct `ImeDef` records for each permutation. When the user taps the globe (`🌐`) key to cycle through available languages, Gboard cycles through both "English + German" and "German + English" sequentially, despite both layouts typing identically.
This results in redundant, frustrating extra taps for bilingual and multilingual users.

---

## 2. Technical Implementation Details
The fix consists of four tightly-scoped components:
1. **Runtime Filter (`GboardLanguageCycleRuntime.java`)**:
   - Intercepts Gboard 18.6.3 `Lozt;->t(ZLozd;)` (the `switchToNextInputMethodEntry` method).
   - Injects a deduplication check that inspects the language tag (`i`), active secondary entries (`k`), and keyboard layout variant (`q`).
   - If an entry's primary and secondary language sets match an already-encountered entry in the active rotation, `nextEntry()` advances to the next distinct language group.
   - Fallback Safety: If any exception occurs or if reflection fails, the method returns Gboard's stock next-entry lookup without crashing.
2. **Settings Preference (`GboardLanguageCycleSettings.java`)**:
   - Stores user toggle preference under `pref_key_skip_duplicate_multilingual_pairs`. Defaults to `true`.
3. **Settings UI Toggle (`GboardPatchesSettingsActivity.java`)**:
   - Adds "Skip duplicate language pairs" switch card with localized subtitles under the Language / General settings category.
4. **Bytecode AST Patch (`GboardLanguageCycleDedupePatch.kt`)**:
   - Target class: `Lozt;`
   - Target method: `t(ZLozd;)Loyq;`
   - Replaces the invocation of `Lqyf;->g(Loyq;Z)Loyq;` with `Lcom/akshaykadam/pixelboard/extension/language/GboardLanguageCycleRuntime;->nextEntry(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;`.
5. **Runtime ABI Wiring (`RuntimeAbi.kt`)**:
   - Registers `LANGUAGE_CYCLE_RUNTIME_NEXT_ENTRY`.

---

## 3. Files Modified & Added
```
pixelboard-patches/
  ├── extensions/extension/src/
  │   ├── main/java/.../extension/language/GboardLanguageCycleRuntime.java (NEW)
  │   ├── main/java/.../extension/settings/GboardLanguageCycleSettings.java (NEW)
  │   ├── main/java/.../extension/settings/GboardPatchesSettingsActivity.java (+13 lines)
  │   ├── main/settings-text/gboard_settings_text.xml (+42 localized lines)
  │   └── test/java/.../language/GboardLanguageCycleRuntimeTest.java (NEW)
  └── patches/src/
      ├── main/kotlin/.../features/language/GboardLanguageCycleDedupePatch.kt (NEW)
      ├── main/kotlin/.../shared/GboardPatchesSettingsPatch.kt (+2 lines)
      ├── main/kotlin/.../shared/runtimeabi/RuntimeAbi.kt (+1 line)
      └── test/kotlin/.../features/language/GboardLanguageCycleDedupePatchSourceTest.kt (NEW)
```

---

## 4. Security & Architecture Assessment
- **Malicious Code Check**: None. The logic operates strictly in-memory on language tags.
- **Permissions Check**: Zero additional Android permissions requested.
- **Network Check**: Zero network calls introduced.
- **Blast Radius**: Strictly scoped to the globe key cycling path. Long-press language picker, speech dictation, and typing connection are unaffected.
