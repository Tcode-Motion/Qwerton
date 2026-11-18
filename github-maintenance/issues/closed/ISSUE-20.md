# Issue #20: Can't patch version 18.4.1 Morphe.

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `AI Writing Tools`
- **Author**: @Nessunissimo
- **Created**: 2026-10-12T13:35:34Z
- **Updated**: 2026-10-14T14:44:01Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/20
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Here is the log:


Pacchetto: com.google.android.inputmethod.latin
Versione: 18.4.1.985164140-release-arm64-v8a
Patch: 17
Patch non riuscita: AI Writing Tools
Origine: Gboard Patches 3.12.0
Origine: PixelBoard Patches 1.0.5
Manager: 1.35.1-dev.1
Patcher: 1.15.1
Librerie: rimosse
Android: 16 (API 36)


app.morphe.patcher.patch.PatchException: The patch "AI Writing Tools" depends on "BytecodePatch@124888526", which raised an exception:
app.morphe.patcher.patch.PatchException: Could not find Lrzb;->v()Lvvw;
	at app.morphe.patcher.Patcher$invoke$1.invokeSuspend$execute(SourceFile:102)
	at app.morphe.patcher.Patcher$invoke$1.invokeSuspend$execute(SourceFile:84)
	at app.morphe.patcher.Patcher$invoke$1.invokeSuspend(SourceFile:120)
	at app.morphe.patcher.Patcher$invoke$1.invoke(SourceFile:0)
	at app.morphe.patcher.Patcher$invoke$1.invoke(SourceFile:0)
	at kotlinx.coroutines.flow.SafeFlow.collectSafely(SourceFile:57)
	at kotlinx.coroutines.flow.AbstractFlow.collect(SourceFile:226)
	at app.morphe.manager.patcher.Session.applyPatchesVerbose(SourceFile:69)
	at app.morphe.manager.patcher.Session.run(SourceFile:117)
	at app.morphe.manager.patcher.runtime.process.PatcherProcess$start$1.invokeSuspend(SourceFile:137)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(SourceFile:34)
	at kotlinx.coroutines.DispatchedTask.run(SourceFile:100)
	at kotlinx.coroutines.scheduling.CoroutineScheduler.runSafely(SourceFile:586)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.executeTask(SourceFile:807)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(SourceFile:717)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(SourceFile:704)
Caused by: java.lang.IllegalStateException: Could not find Lrzb;->v()Lvvw;
	at dev.jason.gboardpatches.patches.gboard.shared.GboardMethodTarget.resolve(GboardTargetBinding.kt:27)
	at dev.jason.gboardpatches.patches.gboard.shared.GboardMethodTarget.resolve(GboardTargetBinding.kt:24)
	at dev.jason.gboardpatches.patches.gboard.shared.GboardBytecodeUtilsKt.findMutableMethodOrThrow(GboardBytecodeUtils.kt:68)
	at dev.jason.gboardpatches.patches.gboard.features.writingtools.GboardAiWritingToolsFlagValuePatchKt.gboardAiWritingTools1803AutoFixRoutePatch$lambda$0$0(GboardAiWritingToolsFlagValuePatch.kt:86)
	at dev.jason.gboardpatches.patches.gboard.features.writingtools.GboardAiWritingToolsFlagValuePatchKt.$r8$lambda$j9W3n_ojPqZzfcSmkBrwlw1_OeU(GboardAiWritingToolsFlagValuePatch.kt:0)
	at dev.jason.gboardpatches.patches.gboard.features.writingtools.GboardAiWritingToolsFlagValuePatchKt$9.invoke(D8$$SyntheticClass:0)
	at app.morphe.patcher.patch.Patch.execute(SourceFile:120)
	at app.morphe.patcher.patch.BytecodePatch.execute$morphe_patcher(SourceFile:264)
	at app.morphe.patcher.Patcher$invoke$1.invokeSuspend$execute(SourceFile:96)
	... 15 more

	at app.morphe.patcher.Patcher$invoke$1.invokeSuspend$execute(SourceFile:87)
	at app.morphe.patcher.Patcher$invoke$1.invokeSuspend(SourceFile:120)
	at app.morphe.patcher.Patcher$invoke$1.invoke(SourceFile:0)
	at app.morphe.patcher.Patcher$invoke$1.invoke(SourceFile:0)
	at kotlinx.coroutines.flow.SafeFlow.collectSafely(SourceFile:57)
	at kotlinx.coroutines.flow.AbstractFlow.collect(SourceFile:226)
	at app.morphe.manager.patcher.Session.applyPatchesVerbose(SourceFile:69)
	at app.morphe.manager.patcher.Session.run(SourceFile:117)
	at app.morphe.manager.patcher.runtime.process.PatcherProcess$start$1.invokeSuspend(SourceFile:137)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(SourceFile:34)
	at kotlinx.coroutines.DispatchedTask.run(SourceFile:100)
	at kotlinx.coroutines.scheduling.CoroutineScheduler.runSafely(SourceFile:586)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.executeTask(SourceFile:807)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(SourceFile:717)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(SourceFile:704)



### Community Comments:

> **@andreyyaremenko** (2026-10-12T23:28:46Z):
>
> Your patch failed during bytecode modification (Could not find Lrzb;->v()Lvvw;), not during installation.
> You have two conflicting patch sources loaded at the same time: Gboard Patches (dev.jason) and PixelBoard Patches (Akshayykadam). They conflict on the AI Writing Tools hook.
> Fix:
> Go to Morphe Manager -> Patches tab and delete/unload Gboard Patches 3.12.0. Keep ONLY PixelBoard Patches.
> Make sure you're using the clean Gboard 18.4.1 arm64-v8a .apkm directly from APKMirror.
> Select only the PixelBoard patch and hit Patch.
> It will compile cleanly once you remove the conflicting patch source.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
