# 🛠️ NovaBoard: GitHub Maintenance & Issue Database

> **Systematic issue discovery, pull request auditing, bug fix tracking, and safe branch integration platform.**

---

## 🏛️ Architecture & Directory Overview

```
github-maintenance/
├── README.md                          # This architecture guide & operating procedures
├── dashboard.md                       # Synchronized metrics dashboard of all issues & PRs
├── issue-inventory.json               # Full structured inventory with categorization
├── issue-inventory.csv                # Tabular spreadsheet export for triage
├── pr-inventory.json                  # Pull request security audit and status ledger
├── issues/
│   ├── open/                          # Individual dossiers for all 69 open issues
│   ├── closed/                        # Individual dossiers for all 86 closed issues
│   ├── duplicates/                    # Clustered duplicate reports
│   ├── unresolved/                    # Active confirmed bugs under investigation
│   └── resolved/                      # Verified resolved issues in baseline
├── pull-requests/
│   ├── open/                          # 7 active upstream community PRs
│   ├── merged/                        # 7 upstream merged PRs in history
│   └── closed/                        # 4 rejected or unmerged community PRs
├── analysis/
│   ├── issue-analysis.md              # Domain-by-domain architectural impact analysis
│   ├── duplicate-analysis.md          # Root cause clustering
│   ├── security-analysis.md           # Security, permission, and token exposure audits
│   ├── compatibility-analysis.md      # Android version & OEM skin breakdown
│   └── upstream-fix-analysis.md       # Audit of v1.3.5 baseline fixes
├── fixes/
│   ├── planned/                       # Fix proposals and architectural designs
│   ├── implemented/                   # Implemented code diffs on maintenance branch
│   └── verified/                      # Completed verification reports
├── reports/
│   ├── test-reports/                  # Static analysis & test execution logs
│   ├── build-reports/                 # Build & wiring verification outputs
│   └── integration-reports/           # Final integration report into develop
└── automation/
    ├── maintenance.ps1                # Master PowerShell maintenance automation CLI
    ├── maintenance_engine.py          # Data ingestion and classification engine
    ├── configuration.json             # Automation parameters & thresholds
    └── workflow.md                    # Standard operating procedure documentation
```

---

## 🛡️ The Three-Part Git Workflow

1. **Repository 1 (`01-UPSTREAM-PIXELBOARD/`)**:
   - Strictly read-only reference mirror. Never modified, never committed to.
2. **Branch 2 (`develop` in `02-MY-KEYBOARD/`)**:
   - Your primary active development branch. Holds custom branding, features, and UI.
3. **Branch 3 (`maintenance/github-issues-integration` in `02-MY-KEYBOARD/`)**:
   - The dedicated scratchpad branch where issue fixes and pull requests are analyzed, implemented, and verified before merging into `develop`.

---

## 🚦 Issue Lifecycle States

```
DISCOVERED ──► ANALYSED ──► REPRODUCED ──► FIX PLANNED ──► IMPLEMENTED ──► TESTING ──► VERIFIED ──► INTEGRATED
```

Additional terminal states:
- `ALREADY FIXED`: Issue verified as resolved in the v1.3.5 baseline.
- `BLOCKED`: Requires missing upstream bindings or external dependencies.
- `NEEDS HUMAN REVIEW`: Subjective design or feature request requiring user guidance.
- `REJECTED`: Incompatible with NovaBoard's decoupled architecture or custom UI.

---

## ⌨️ Automation Commands (`maintenance.ps1`)

Run automated maintenance tasks using the native PowerShell automation CLI:

```powershell
# Ingest latest issues and PRs from GitHub API
.\github-maintenance\automation\maintenance.ps1 -Action Scan

# Re-run categorization, security audits, and analytical reports
.\github-maintenance\automation\maintenance.ps1 -Action Analyse

# Generate a fix plan for a specific issue
.\github-maintenance\automation\maintenance.ps1 -Action Plan -IssueNumber 169

# Run compilation and wiring verification on implemented fixes
.\github-maintenance\automation\maintenance.ps1 -Action Verify

# View real-time synchronization dashboard
.\github-maintenance\automation\maintenance.ps1 -Action Report

# Safely integrate verified maintenance branch into develop
.\github-maintenance\automation\maintenance.ps1 -Action Sync
```
