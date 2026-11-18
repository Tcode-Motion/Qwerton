# 🔄 Upstream Synchronization & Conflict Resolution Guide

> **A deterministic, step-by-step operational guide for pulling upstream PixelBoard improvements safely into NovaBoard.**

---

## 🎯 The Core Synchronization Philosophy

When maintaining a customized downstream derivative of an upstream project, the greatest danger is **silent regression**: an automated merge or rebase overwriting your custom UI, custom features, or branding.

To prevent this, NovaBoard enforces a **non-destructive, branch-isolated synchronization policy**:
1. **Never sync directly into `main` or `develop`.**
2. **Never force-push (`--force`) to any branch.**
3. **Never automatically accept upstream changes in custom UI zones.**
4. **Always create an isolated, timestamped sync branch (`upstream-sync-YYYYMMDD-HHMMSS`).**
5. **Always audit the diff report before attempting a merge.**

---

## 🛠️ The 5-Step Synchronization Workflow

```mermaid
flowchart TD
    A["Step 1: Fetch Upstream Metadata<br/>(sync-upstream.ps1 -Action Fetch)"] --> B["Step 2: Check Status & Counts<br/>(sync-upstream.ps1 -Action Status)"]
    B --> C["Step 3: Generate Diff & Risk Report<br/>(sync-upstream.ps1 -Action Report)"]
    C --> D{"Review File Risk Categories"}
    D -->|Only Core Patches Changed| E["Low Risk Sync"]
    D -->|Extension / UI Files Changed| F["High Attention Sync (Manual Review)"]
    E & F --> G["Step 4: Execute Safe Merge<br/>(sync-upstream.ps1 -Action Sync)"]
    G --> H{"Merge Result?"}
    H -->|Clean Merge (No Conflicts)| I["Step 5: Verification Build<br/>(build.ps1 -VerifyOnly)"]
    H -->|Conflicts Detected| J["Manual Conflict Resolution<br/>(Follow Conflict Policy)"]
    J --> I
    I --> K["Merge Sync Branch into develop"]
```

---

## 📋 Operational Command Reference

All synchronization operations are automated through our native PowerShell script `scripts/sync-upstream.ps1` (or `scripts/sync-upstream.sh` on POSIX systems).

### 1. Fetch Upstream Changes
Fetches the latest commits, branches, and version tags from the official PixelBoard repository without modifying your local working tree:
```powershell
.\scripts\sync-upstream.ps1 -Action Fetch
```

### 2. Check Ahead / Behind Status
Displays the number of commits your current branch is ahead of or behind upstream:
```powershell
.\scripts\sync-upstream.ps1 -Action Status
```

### 3. Generate Subsystem Risk Report
Analyzes the commit logs and categorizes changed files into **Core Patches**, **Extension UI**, **Build Tools**, and **Configs**:
```powershell
.\scripts\sync-upstream.ps1 -Action Report
```

### 4. Initiate Safe Synchronization
Creates an isolated branch, e.g. `upstream-sync-20261118-173000`, and runs a non-fast-forward merge with `--no-commit`:
```powershell
.\scripts\sync-upstream.ps1 -Action Sync
```

### 5. Abort an Ongoing Sync
If you encounter messy conflicts or want to start over, abort safely:
```powershell
.\scripts\sync-upstream.ps1 -Action Abort
```

---

## ⚠️ Conflict Resolution Manual Policy

If Git flags a conflict during `sync-upstream.ps1 -Action Sync`, Git pauses and prints the list of conflicted files.

### Standard Subsystem Resolution Rules:

| Conflicted Subsystem | Typical Conflict Cause | Recommended Resolution Policy |
| :--- | :--- | :--- |
| **`pixelboard-patches/extensions/...`**<br>(e.g. `GboardPatchesSettingsActivity.java`) | Upstream added a new setting; you customized UI styling. | **Protect Local UI**. Retain custom layout, styles, and themes. Port *only* the new underlying functional preference logic from upstream. |
| **`pixelboard-patches/patches/...`**<br>(e.g. `GboardPatchRegistry.kt`) | Upstream updated patch bytecode signatures for a newer Gboard build. | **Accept Upstream**. Upstream signatures are tuned to match obfuscated Gboard method bytecode. |
| **`options.json` / `patches-bundle.json`** | Upstream changed app display name or patch version. | **Keep Local Branding**. Maintain custom app name (`NovaBoard`) and package name while updating the patch version number. |
| **`tools/` & `build.*`** | Upstream changed packaging script. | **Preserve Windows Fixes**. Keep our cross-platform `.exe`/`.bat` fixes in `sanitize_apk_resources.py` and native `build.ps1`. |

### Step-by-Step Conflict Resolution Procedure:
1. Identify the conflicted files:
   ```powershell
   git status
   ```
2. Open each conflicted file in VS Code / Antigravity IDE. Review the conflict markers:
   ```java
   <<<<<<< HEAD (Your Custom Code)
   // Your custom UI styling and theme colors
   =======
   // Upstream's new setting additions
   >>>>>>> upstream/main
   ```
3. Carefully merge the functional logic without discarding your custom UI.
4. Stage resolved files:
   ```powershell
   git add <resolved-file>
   ```
5. Complete the merge commit:
   ```powershell
   git commit -m "sync: resolved upstream merge conflicts in <subsystem>"
   ```
6. Run full verification:
   ```powershell
   .\build.ps1 -VerifyOnly
   ```
7. When verified, merge into your active development branch:
   ```powershell
   git checkout develop
   git merge --no-ff upstream-sync-<timestamp>
   ```
