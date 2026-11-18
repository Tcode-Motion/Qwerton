<#
.SYNOPSIS
    Controlled Upstream Synchronization Script for Independent Keyboard Project
.DESCRIPTION
    Safely inspects, reports, and merges upstream PixelBoard changes into custom branches
    with zero risk of silently overwriting custom implementations.
.PARAMETER Action
    Status  : Compare local branch with upstream without altering any files.
    Fetch   : Fetch latest commits and tags from upstream.
    Report  : Generate detailed report of changed files, commits, and risk zones.
    Sync    : Create an isolated sync branch and attempt safe non-fast-forward merge.
    Abort   : Safely abort an in-progress merge and return to clean branch state.
    Verify  : Run project build/test verification after a merge.
#>

[CmdletBinding()]
param (
    [ValidateSet("Status", "Fetch", "Report", "Sync", "Abort", "Verify")]
    [string]$Action = "Status",

    [string]$TargetBranch = "upstream/main",

    [switch]$DryRun
)

$ErrorActionPreference = "Stop"
$RepoRoot = Split-Path -Parent $PSScriptRoot
Set-Location $RepoRoot

function Write-Header ($text) {
    Write-Host "`n========================================================" -ForegroundColor Cyan
    Write-Host " $text" -ForegroundColor Cyan
    Write-Host "========================================================`n" -ForegroundColor Cyan
}

function Assert-CleanGitWorkingTree {
    $status = git status --porcelain
    if ($status) {
        Write-Error "Working directory has uncommitted changes! Please commit or stash them before syncing:`n$status"
    }
}

switch ($Action) {
    "Fetch" {
        Write-Header "Fetching from upstream repository"
        git fetch upstream --tags --prune
        Write-Host "Fetch complete. Run '.\scripts\sync-upstream.ps1 -Action Status' to see differences." -ForegroundColor Green
    }

    "Status" {
        Write-Header "Checking Upstream Synchronization Status"
        $currentBranch = (git branch --show-current).Trim()
        Write-Host "Current Branch: $currentBranch" -ForegroundColor Yellow

        # Check if upstream remote exists
        $upstreamUrl = git remote get-url upstream 2>$null
        if (-not $upstreamUrl) {
            Write-Error "Remote 'upstream' is not configured! Please configure 'upstream' to point to PixelBoard."
        }
        Write-Host "Upstream URL  : $upstreamUrl" -ForegroundColor Gray

        # Commits ahead and behind
        $counts = git rev-list --left-right --count "$currentBranch...$TargetBranch" 2>$null
        if ($counts) {
            $parts = $counts -split '\s+'
            $ahead = $parts[0]
            $behind = $parts[1]
            Write-Host "Branch Status : Ahead: $ahead | Behind: $behind (relative to $TargetBranch)" -ForegroundColor White
            if ([int]$behind -gt 0) {
                Write-Host "⚠️  There are $behind upstream commits available to integrate!" -ForegroundColor Yellow
                Write-Host "Run '.\scripts\sync-upstream.ps1 -Action Report' to inspect changes." -ForegroundColor Cyan
            } else {
                Write-Host "✅ You are fully up to date with $TargetBranch." -ForegroundColor Green
            }
        } else {
            Write-Warning "Could not compare with $TargetBranch. Have you fetched upstream yet? Try '-Action Fetch'."
        }

        # Check for unmerged / conflicted files
        $conflicts = git diff --name-only --diff-filter=U
        if ($conflicts) {
            Write-Host "`n⚠️ ACTIVE MERGE CONFLICTS DETECTED IN:" -ForegroundColor Red
            $conflicts | ForEach-Object { Write-Host "   - $_" -ForegroundColor Red }
            Write-Host "Resolve conflicts manually or run '.\scripts\sync-upstream.ps1 -Action Abort' to cancel." -ForegroundColor Yellow
        }
    }

    "Report" {
        Write-Header "Upstream Change & Conflict Risk Analysis Report"
        $currentBranch = (git branch --show-current).Trim()
        
        Write-Host "Analyzing differences between local '$currentBranch' and '$TargetBranch'..." -ForegroundColor Gray
        
        # New commits upstream
        Write-Host "`n--- [1] New Commits Upstream ---" -ForegroundColor Yellow
        $commits = git log "$currentBranch..$TargetBranch" --oneline -n 20
        if ($commits) {
            $commits | ForEach-Object { Write-Host "  $_" -ForegroundColor White }
        } else {
            Write-Host "  No new upstream commits." -ForegroundColor Green
        }

        # Changed files
        Write-Host "`n--- [2] Changed Files by Subsystem ---" -ForegroundColor Yellow
        $changedFiles = git diff --name-status "$currentBranch...$TargetBranch"
        if (-not $changedFiles) {
            Write-Host "  No file changes detected." -ForegroundColor Green
            return
        }

        $corePatches = @()
        $extensionUI = @()
        $buildTools  = @()
        $configs     = @()
        $others      = @()

        $changedFiles | ForEach-Object {
            $line = $_.Trim()
            if ($line -match "^[A-Z]\s+(.+)$") {
                $status = $Matches[0].Substring(0, 1)
                $path = $Matches[1]
                
                if ($path -like "pixelboard-patches/patches/*") {
                    $corePatches += [PSCustomObject]@{ Status = $status; Path = $path }
                } elseif ($path -like "pixelboard-patches/extensions/*") {
                    $extensionUI += [PSCustomObject]@{ Status = $status; Path = $path }
                } elseif ($path -like "tools/*" -or $path -like "build.*") {
                    $buildTools += [PSCustomObject]@{ Status = $status; Path = $path }
                } elseif ($path -like "options.json" -or $path -like "patches-bundle.json") {
                    $configs += [PSCustomObject]@{ Status = $status; Path = $path }
                } else {
                    $others += [PSCustomObject]@{ Status = $status; Path = $path }
                }
            }
        }

        Write-Host "`n  [Core DEX/SMALI Patches] ($($corePatches.Count) files):" -ForegroundColor Cyan
        $corePatches | ForEach-Object { Write-Host "    [$($_.Status)] $($_.Path)" }

        Write-Host "`n  [Extension & Settings UI] ($($extensionUI.Count) files) -- ⚠️ CHECK FOR CUSTOM OVERWRITES:" -ForegroundColor Magenta
        $extensionUI | ForEach-Object { Write-Host "    [$($_.Status)] $($_.Path)" }

        Write-Host "`n  [Build Scripts & Tools] ($($buildTools.Count) files):" -ForegroundColor Blue
        $buildTools | ForEach-Object { Write-Host "    [$($_.Status)] $($_.Path)" }

        Write-Host "`n  [Configuration Files] ($($configs.Count) files):" -ForegroundColor Yellow
        $configs | ForEach-Object { Write-Host "    [$($_.Status)] $($_.Path)" }

        Write-Host "`n--- [3] Recommended Action ---" -ForegroundColor White
        Write-Host "To integrate safely without touching '$currentBranch', run:" -ForegroundColor Green
        Write-Host "  .\scripts\sync-upstream.ps1 -Action Sync`n" -ForegroundColor White
    }

    "Sync" {
        Write-Header "Initiating Controlled Upstream Synchronization"
        Assert-CleanGitWorkingTree

        $currentBranch = (git branch --show-current).Trim()
        $timestamp = (Get-Date).ToString("yyyyMMdd-HHmmss")
        $syncBranch = "upstream-sync-$timestamp"

        Write-Host "Creating isolated synchronization branch: $syncBranch" -ForegroundColor Yellow
        git checkout -b $syncBranch

        Write-Host "Attempting merge with $TargetBranch (--no-commit --no-ff)..." -ForegroundColor White
        
        $mergeOutput = git merge --no-commit --no-ff $TargetBranch 2>&1
        $mergeExit = $LASTEXITCODE

        if ($mergeExit -ne 0) {
            Write-Host "`n❌ MERGE CONFLICT DETECTED!" -ForegroundColor Red
            Write-Host "Git stopped merge safely to allow manual conflict resolution." -ForegroundColor Yellow
            
            $conflicts = git diff --name-only --diff-filter=U
            Write-Host "`nConflicted Files:" -ForegroundColor Red
            $conflicts | ForEach-Object { Write-Host "   - $_" -ForegroundColor Red }

            Write-Host "`nResolution Instructions:" -ForegroundColor Cyan
            Write-Host "1. Open the conflicted files listed above."
            Write-Host "2. Choose which changes to keep (protect your custom UI & branding!)."
            Write-Host "3. Mark resolved files: git add <filename>"
            Write-Host "4. Complete merge commit: git commit -m 'sync: merge $TargetBranch into $syncBranch'"
            Write-Host "5. Verify build: .\build.ps1"
            Write-Host "6. If everything passes, merge $syncBranch into develop."
            Write-Host "Or to abandon this sync completely: .\scripts\sync-upstream.ps1 -Action Abort" -ForegroundColor Magenta
        } else {
            Write-Host "✅ Merge succeeded with NO conflicts!" -ForegroundColor Green
            Write-Host "Committing integration..." -ForegroundColor White
            git commit -m "sync: integrated $TargetBranch into $syncBranch ($timestamp)"
            Write-Host "Sync branch '$syncBranch' created and committed successfully." -ForegroundColor Green
            Write-Host "Next steps:" -ForegroundColor Yellow
            Write-Host "1. Run verification build: .\build.ps1"
            Write-Host "2. Switch back: git checkout $currentBranch"
            Write-Host "3. Merge verified sync: git merge --no-ff $syncBranch"
        }
    }

    "Abort" {
        Write-Header "Aborting In-Progress Upstream Synchronization"
        git merge --abort 2>$null
        $currentBranch = (git branch --show-current).Trim()
        Write-Host "Merge successfully aborted. Working tree restored to clean state on '$currentBranch'." -ForegroundColor Green
    }

    "Verify" {
        Write-Header "Verifying Build & Wiring Integrity"
        if (Test-Path "build.ps1") {
            & ".\build.ps1" -VerifyOnly
        } else {
            Write-Host "Running Gradle verification..." -ForegroundColor Yellow
            Set-Location "$RepoRoot\pixelboard-patches"
            .\gradlew.bat test
            Set-Location $RepoRoot
        }
    }
}
