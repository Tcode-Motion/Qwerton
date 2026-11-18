# 🔄 GitHub Maintenance Standard Operating Procedure (SOP)

> **Step-by-step workflow for scanning upstream changes, planning fixes, verifying implementations, and merging into develop.**

---

## 📋 The 6-Stage Operational Workflow

```mermaid
flowchart TD
    A["Stage 1: Scan<br/>(maintenance.ps1 -Action Scan)"] --> B["Stage 2: Analyse<br/>(maintenance.ps1 -Action Analyse)"]
    B --> C["Stage 3: Plan Fix<br/>(maintenance.ps1 -Action Plan -IssueNumber X)"]
    C --> D["Stage 4: Implement Code Changes<br/>(On maintenance branch)"]
    D --> E["Stage 5: Verify<br/>(maintenance.ps1 -Action Verify)"]
    E --> F{"All Checks Pass?"}
    F -->|Yes| G["Stage 6: Sync to develop<br/>(maintenance.ps1 -Action Sync)"]
    F -->|No| H["Fix Errors / Revert"]
```

### Stage 1: Scan
Connects to GitHub API via GitHub CLI (`gh`). Fetches new issues, closed issues, and pull requests since last ingestion. Updates offline raw cache.

### Stage 2: Analyse
Runs the classification engine (`scripts/build_github_maintenance_db.py`). Generates updated dossiers, CSV matrices, duplicate clusters, security audits, and the live Markdown dashboard.

### Stage 3: Plan
Generates an architectural fix proposal in `github-maintenance/fixes/planned/FIX-<number>.md`, outlining affected files, upstream PR diff, risks, and test cases.

### Stage 4: Implement
Developers make targeted code adjustments strictly on `maintenance/github-issues-integration`.

### Stage 5: Verify
Runs toolchain preflight (`build.ps1 -VerifyOnly`) and Gradle checks to verify that bytecode patches and injected extensions compile cleanly without regressions.

### Stage 6: Sync
Safely merges `maintenance/github-issues-integration` into `develop` using a structured non-fast-forward merge commit.
