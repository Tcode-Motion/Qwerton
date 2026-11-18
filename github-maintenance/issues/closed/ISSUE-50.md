# Issue #50: 18.4.1: Advanced Voice Typing falls back to basic dictation (no auto punctuation, plain mic icon) on Pixel 8 Pro

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @andrewmatten
- **Created**: 2026-10-17T10:57:41Z
- **Updated**: 2026-10-18T05:14:25Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/50
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
**Problem**
On Pixel 8 Pro, with Rambler off, Dictation type = Standard and "Enable Advanced Voice Typing" ON, PixelBoard 18.4.1 gives basic dictation only: no automatic punctuation and the plain mic icon. Stock Gboard (same build, 18.4.1.985164140-release-arm64-v8a, same phone) shows the Google-coloured mic and punctuates automatically.

**Cause**
In 18.4.1 the native dictation readiness gate is `slc.a()` (requires the `DictationFeatureSplit_Installed` marker and a successful `dictation_jni` load). The Advanced Voice patch only hooks the 18.0.3 method `scn.a()`, so on 18.4.1 `slc.a()` is unpatched. `libdictation_jni.so` is present in the APK, but in a fused (non-Play-split) install the marker is absent, so the gate rejects enhanced dictation (`NON_ELIGIBLE_NATIVE_SPLIT_UNAVAILABLE`).

**Fix**
Hook `Lslc;->a()Z` (guarded by its `qeq.e(qem)` call and `oco.b` field reference) and have it return true once `NativeLibHelper.c("dictation_jni", false)` succeeds. Patch attached (two files, applies cleanly to HEAD).

**Testing**
Built from this patch (re-packaged under a different package id to install alongside the original): enhanced dictation with auto punctuation and the coloured mic now work on Pixel 8 Pro, Android 17 (security update 5 October 2026), Gboard 18.4.1. Happy to share logs if useful.

Thanks for the project.

<details><summary>Patch (2 files, <code>git apply --check</code> passes on HEAD)</summary>

```diff
--- a/pixelboard-patches/extensions/extension/src/main/java/com/akshaykadam/pixelboard/extension/advancedvoice/GboardAdvancedVoice1803Runtime.java
+++ b/pixelboard-patches/extensions/extension/src/main/java/com/akshaykadam/pixelboard/extension/advancedvoice/GboardAdvancedVoice1803Runtime.java
@@ -129,18 +129,21 @@
             return stockResult;
         }
         try {
-            Handles handles = handles(runtimeClassLoader());
-            boolean nativeLoaded = readMemoizedNativeReadiness(
-                    handles.nativeReadinessSupplierField,
-                    handles.nativeReadinessSupplierMethod);
-            boolean promoted = GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(
-                    Boolean.valueOf(stockResult), nativeLoaded);
-            if (promoted) {
-                logInfo("promoted scn#a() after dictation_jni load succeeded");
+            // Fused APKs can contain the JNI library without a Play split marker.
+            // Avoid the unrelated, version-specific fields in Handles.
+            Class<?> helper = Class.forName(
+                    "com.google.android.libraries.inputmethod.nativelib.NativeLibHelper",
+                    false, runtimeClassLoader());
+            Method load = helper.getDeclaredMethod("c", String.class, boolean.class);
+            load.setAccessible(true);
+            boolean nativeLoaded = Boolean.TRUE.equals(
+                    load.invoke(null, "dictation_jni", false));
+            if (nativeLoaded) {
+                logInfo("promoted fused native split readiness after dictation_jni load succeeded");
             }
-            return promoted;
+            return nativeLoaded;
         } catch (Throwable failure) {
-            logError("18.0.3 native split readiness check failed", failure);
+            logError("fused native split readiness check failed", failure);
             return stockResult;
         }
     }
--- a/pixelboard-patches/patches/src/main/kotlin/com/akshaykadam/pixelboard/patches/gboard/features/advancedvoice/GboardAdvancedVoice1803ZhTwPatch.kt
+++ b/pixelboard-patches/patches/src/main/kotlin/com/akshaykadam/pixelboard/patches/gboard/features/advancedvoice/GboardAdvancedVoice1803ZhTwPatch.kt
@@ -8,6 +8,7 @@
 import com.akshaykadam.pixelboard.patches.gboard.shared.findMutableMethodOrThrow
 import com.akshaykadam.pixelboard.patches.gboard.shared.findMutableMethodOrNull
 import com.akshaykadam.pixelboard.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
+import com.akshaykadam.pixelboard.patches.gboard.shared.isFieldReference
 import com.akshaykadam.pixelboard.patches.gboard.shared.isMethodReference
 import com.akshaykadam.pixelboard.patches.gboard.shared.returnInstructionIndices
 import com.akshaykadam.pixelboard.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
@@ -59,6 +60,19 @@
     dependsOn(gboardPatchesExtensionCarrierPatch)
 
     execute {
+        // Verified against 18.4.1.985164140-release-arm64-v8a.
+        // Keep the old locale/MDD hooks restricted to their 18.0.3 targets.
+        val fusedReadiness = findMutableMethodOrNull(
+            GboardMethodTarget("Lslc;", "a", emptyList(), "Z"),
+        )?.takeIf { method ->
+            val body = method.implementation?.instructions.orEmpty()
+            body.any { it.isMethodReference("Lqeq;->e(Lqem;)Z") } &&
+                body.any { it.isFieldReference("Loco;->b:Lqem;") }
+        }
+        if (fusedReadiness != null) {
+            fusedReadiness.applyNativeSplitReadiness()
+            return@execute
+        }
         if (findMutableMethodOrNull(GboardAdvancedVoice1803Targets.nativeSplitReadiness) == null) {
             return@execute
         }

```
</details>



### Community Comments:

> **@Akshayykadam** (2026-10-18T05:14:25Z):
>
> Hi @andrewmatten,
> 
> Thank you for the top-tier diagnosis and for providing a clean, ready-to-apply patch!
> 
> You hit the nail on the head: 18.4.1 shifted the readiness gate to `slc.a()`, and because fused non-Play-split APKs lack the split marker, the gate rejected enhanced dictation with `NON_ELIGIBLE_NATIVE_SPLIT_UNAVAILABLE` even though `libdictation_jni.so` is bundled right in the APK.
> 
> ### What was merged:
> - Applied the `slc.a()` hook guarded by `Lqeq;->e(Lqem;)Z` and `Loco;->b` in `GboardAdvancedVoice1803ZhTwPatch.kt`.
> - Updated `GboardAdvancedVoice1803Runtime.java` to invoke `NativeLibHelper.c("dictation_jni", false)` directly, promoting native split readiness whenever the library loads successfully.
> - Added reflection and bytecode pattern tests in the test suite to prevent regressions on future base updates.
> 
> This has been merged, verified, and compiled into the latest build (**v18.4.1-V7 / Patch v1.2.0**). Standard enhanced dictation with automatic punctuation and the Google-colored mic is now fully operational on fused installs. Closing this issue as resolved.
> 
> Thanks again for contributing this fix!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
