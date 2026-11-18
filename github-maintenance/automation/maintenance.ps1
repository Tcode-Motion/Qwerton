<#
.SYNOPSIS
    NovaBoard - Master GitHub Maintenance Automation CLI
.DESCRIPTION
    Automates GitHub issue scanning, pull request ingestion, dossier generation,
    verification, and safe branch merging.
.PARAMETER Action
    Scan    : Fetch latest issues and PRs from upstream GitHub API.
    Analyse : Re-run classification and generate updated dossiers and reports.
    Plan    : Generate a structured fix plan for an issue or PR.
    Verify  : Run compilation, toolchain preflight, and wiring verification.
    Report  : Display the current live maintenance dashboard in the console.
    Sync    : Merge the verified maintenance branch into develop.
.PARAMETER IssueNumber
    The target GitHub issue or PR number (required for -Action Plan).
#>

[CmdletBinding()]
param (
    [ValidateSet("Scan", "Analyse", "Plan", "Verify", "Report", "Sync")]
    [string]$Action = "Report",

    [int]$IssueNumber
)

$ErrorActionPreference = "Stop"
$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$RepoRoot = (Get-Item "$ScriptDir\..\..").FullName
Set-Location $RepoRoot

function Write-Header ($text) {
    Write-Host "`n========================================================" -ForegroundColor Cyan
    Write-Host " 🛠️ $text" -ForegroundColor Cyan
    Write-Host "========================================================`n" -ForegroundColor Cyan
}

switch ($Action) {
    "Scan" {
        Write-Header "Scanning GitHub Issues & PRs from Akshayykadam/PixelBoard"
        $cacheDir = "$RepoRoot\github-maintenance\automation\cache"
        if (-not (Test-Path $cacheDir)) { New-Item -ItemType Directory -Path $cacheDir | Out-Null }

        Write-Host "Fetching issues from GitHub API via gh CLI..." -ForegroundColor Yellow
        $issuesJson = gh issue list --repo Akshayykadam/PixelBoard --state all --limit 500 --json number,title,body,state,author,createdAt,updatedAt,closedAt,labels,assignees,comments,url
        [System.IO.File]::WriteAllText("$cacheDir\raw_issues.json", $issuesJson, [System.Text.Encoding]::UTF8)

        Write-Host "Fetching pull requests from GitHub API..." -ForegroundColor Yellow
        $prsJson = gh pr list --repo Akshayykadam/PixelBoard --state all --limit 500 --json number,title,body,state,author,createdAt,updatedAt,closedAt,mergedAt,labels,assignees,comments,url,headRefName,baseRefName
        [System.IO.File]::WriteAllText("$cacheDir\raw_prs.json", $prsJson, [System.Text.Encoding]::UTF8)

        Write-Host "✅ Ingestion complete. Running analysis..." -ForegroundColor Green
        & python "$RepoRoot\scripts\build_github_maintenance_db.py"
    }

    "Analyse" {
        Write-Header "Executing Classification Engine & Analysis Suite"
        & python "$RepoRoot\scripts\build_github_maintenance_db.py"
        Write-Host "✅ Dossiers, inventories, and analytical reports updated!" -ForegroundColor Green
    }

    "Plan" {
        if (-not $IssueNumber) {
            Write-Error "Please provide an issue or PR number with -IssueNumber <id>"
        }
        Write-Header "Generating Fix Plan for Issue #$IssueNumber"
        $planDir = "$RepoRoot\github-maintenance\fixes\planned"
        if (-not (Test-Path $planDir)) { New-Item -ItemType Directory -Path $planDir | Out-Null }

        $planFile = "$planDir\FIX-$IssueNumber.md"
        $planContent = @"
# 🎯 Fix Plan: Issue #$IssueNumber

- **Target Issue**: #$IssueNumber
- **Date Created**: $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')
- **Target Branch**: maintenance/github-issues-integration

---

## 1. Problem Statement & Root Cause
[Detailed description of the bug or requirement]

## 2. Affected Subsystems & Source Files
- [List modified files]

## 3. Proposed Fix & Code Changes
[Explain code diffs or porting strategy]

## 4. Verification & Regression Test Plan
- [ ] Build preflight: .\build.ps1 -VerifyOnly
- [ ] Patch compilation: .\build.ps1 -Rebuild
- [ ] Manual verification checklist
"@
        [System.IO.File]::WriteAllText($planFile, $planContent, [System.Text.Encoding]::UTF8)
        Write-Host "✅ Fix plan template created at: $planFile" -ForegroundColor Green
    }

    "Verify" {
        Write-Header "Running Build & Wiring Verification"
        if (Test-Path "$RepoRoot\build.ps1") {
            & "$RepoRoot\build.ps1" -VerifyOnly
        }
        Write-Host "`nChecking Git working tree cleanliness..." -ForegroundColor Yellow
        $status = git status --porcelain
        if ($status) {
            Write-Host "ℹ️ Uncommitted changes present in maintenance branch:" -ForegroundColor Yellow
            $status | ForEach-Object { Write-Host "   $_" }
        } else {
            Write-Host "✅ Maintenance branch working tree is completely clean." -ForegroundColor Green
        }
    }

    "Report" {
        Write-Header "NovaBoard GitHub Maintenance Dashboard"
        $dashboardPath = "$RepoRoot\github-maintenance\dashboard.md"
        if (Test-Path $dashboardPath) {
            Get-Content $dashboardPath | Select-Object -First 45 | ForEach-Object { Write-Host $_ }
            Write-Host "`n... (See full dashboard at: $dashboardPath)" -ForegroundColor Cyan
        } else {
            Write-Warning "Dashboard not found. Run -Action Scan or -Action Analyse."
        }
    }

    "Sync" {
        Write-Header "Safely Merging Maintenance Branch into Develop"
        $currentBranch = (git branch --show-current).Trim()
        if ($currentBranch -ne "maintenance/github-issues-integration") {
            Write-Error "You must be on 'maintenance/github-issues-integration' to run Sync. Currently on '$currentBranch'."
        }

        $status = git status --porcelain
        if ($status) {
            Write-Error "Please commit or stash changes before syncing into develop:`n$status"
        }

        Write-Host "Checking out develop branch..." -ForegroundColor Yellow
        git checkout develop

        Write-Host "Merging maintenance/github-issues-integration with --no-ff..." -ForegroundColor White
        git merge --no-ff -m "merge(maintenance): integrate verified github issues and PR fixes into develop" maintenance/github-issues-integration

        if ($LASTEXITCODE -eq 0) {
            Write-Host "✅ Successfully merged maintenance branch into develop!" -ForegroundColor Green
            Write-Host "Running post-merge verification..." -ForegroundColor Yellow
            & "$RepoRoot\build.ps1" -VerifyOnly
        } else {
            Write-Error "Merge conflict detected. Resolve conflicts or run 'git merge --abort'."
        }
    }
}
