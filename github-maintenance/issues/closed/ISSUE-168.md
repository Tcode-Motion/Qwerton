# Issue #168: 18.6.3: Advanced Voice Typing falls back to regular dictation (plain mic icon)

- **Status**: `CLOSED` (ALREADY FIXED)
- **Category**: `Already fixed`
- **Priority**: `Low`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @tripfish
- **Created**: 2026-11-14T17:03:20Z
- **Updated**: 2026-11-15T11:23:37Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/168
- **Baseline Fix Note**: Native split readiness gate check for Gboard 18.6.3

---

## Description
With PixelBoard 1.3.4 on Gboard 18.6.3.1002251336-release-arm64-v8a, voice typing (standard) never runs as Smart Dictation. The mic shows the plain grey pulse instead of the coloured Assistant glow ring.

**Steps to reproduce**
1. Install PixelBoard 1.3.4 (Gboard 18.6.3.1002251336-release-arm64-v8a).
2. PixelBoard → Advanced settings: "Enable Advanced Voice Typing" ON.
3. Voice typing settings: "Use voice typing" ON, "Dictation type" → "Standard", and in its settings "Advanced features" ON. (If "Dictation type" is missing, see #153; then "Advanced features" is directly on the Voice typing page.)
4. Restart the keyboard, open any text field, tap the mic.

**Expected:** Smart Dictation with the coloured Assistant glow ring.
**Actual:** Regular dictation with the plain grey mic. Logcat:

```
EligibilityChecker: Dictation is not enabled because native split is not loaded. [SD]
KeyboardEligibilityNotifier: Keyboard notified that eligibility=NON_ELIGIBLE_NATIVE_SPLIT_UNAVAILABLE [SD]
NgaStateManager: ... Setting the client type to regular dictation for fallback [SDG]
```

**Cause**
Same as #50. In 18.6.3 the readiness gate is `Lsmi;->a()Z`. `GboardAdvancedVoice1803ZhTwPatch` only matches `Lssi;` and `Lslc;` and then returns silently, so the built APK never calls `after1803NativeSplitReadiness`.

**Fix**
Add the 18.6.3 candidate:

```kotlin
} ?: findMutableMethodOrNull(
    GboardMethodTarget("Lsmi;", "a", emptyList(), "Z"),
)?.takeIf { method ->
    val body = method.implementation?.instructions.orEmpty()
    body.any { it.isMethodReference("Lqfl;->e(Lqfh;)Z") } &&
        body.any { it.isFieldReference("Locf;->b:Lqfh;") }
}
```

Tested on Galaxy S25 Ultra (Android 17): with the fix, Smart Dictation and the coloured mic ring work again.

Side note: because of the silent `return@execute`, this regression produces no patching error. A failure or warning when no readiness gate matches would catch the next rename.



### Community Comments:

> **@Akshayykadam** (2026-11-15T11:23:37Z):
>
> Hey @tripfish, thanks for the detailed report! I have fixed this in `main`.
> 
> In Gboard 18.6.3, Google changed the obfuscated native split check method, causing Advanced Voice Typing to fall back to basic dictation. The patcher has been updated to hook the new 18.6.3 gate, and the patch bundle has been rebuilt.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
