#!/usr/bin/env bash
# ==============================================================================
# Upstream Synchronization Automation Script (POSIX / Bash)
# ==============================================================================
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
cd "$REPO_ROOT"

ACTION="${1:-Status}"
TARGET_BRANCH="${2:-upstream/main}"

function print_header() {
    echo -e "\n========================================================"
    echo -e " $1"
    echo -e "========================================================\n"
}

case "$ACTION" in
    Fetch|fetch)
        print_header "Fetching from upstream"
        git fetch upstream --tags --prune
        echo "Fetch complete."
        ;;
    Status|status)
        print_header "Upstream Synchronization Status"
        CURRENT_BRANCH="$(git branch --show-current)"
        echo "Current Branch: $CURRENT_BRANCH"
        COUNTS="$(git rev-list --left-right --count "$CURRENT_BRANCH...$TARGET_BRANCH" 2>/dev/null || true)"
        if [[ -n "$COUNTS" ]]; then
            AHEAD=$(echo "$COUNTS" | awk '{print $1}')
            BEHIND=$(echo "$COUNTS" | awk '{print $2}')
            echo "Ahead: $AHEAD | Behind: $BEHIND (relative to $TARGET_BRANCH)"
        fi
        ;;
    Report|report)
        print_header "Upstream Change & Conflict Risk Analysis Report"
        CURRENT_BRANCH="$(git branch --show-current)"
        echo "Analyzing differences between '$CURRENT_BRANCH' and '$TARGET_BRANCH'..."
        git log "$CURRENT_BRANCH..$TARGET_BRANCH" --oneline -n 20
        echo -e "\n--- Changed Files ---"
        git diff --name-status "$CURRENT_BRANCH...$TARGET_BRANCH"
        ;;
    Sync|sync)
        print_header "Initiating Controlled Upstream Synchronization"
        if [[ -n "$(git status --porcelain)" ]]; then
            echo "Error: Working directory has uncommitted changes! Please commit or stash them first."
            exit 1
        fi
        CURRENT_BRANCH="$(git branch --show-current)"
        TIMESTAMP="$(date +%Y%m%d-%H%M%S)"
        SYNC_BRANCH="upstream-sync-$TIMESTAMP"
        echo "Creating isolated branch: $SYNC_BRANCH"
        git checkout -b "$SYNC_BRANCH"
        if git merge --no-commit --no-ff "$TARGET_BRANCH"; then
            git commit -m "sync: integrated $TARGET_BRANCH into $SYNC_BRANCH ($TIMESTAMP)"
            echo "Merge succeeded cleanly on $SYNC_BRANCH."
        else
            echo "Merge conflict detected! Please resolve conflicts manually or run: ./scripts/sync-upstream.sh Abort"
        fi
        ;;
    Abort|abort)
        print_header "Aborting In-Progress Upstream Synchronization"
        git merge --abort || true
        echo "Merge aborted."
        ;;
    *)
        echo "Usage: ./scripts/sync-upstream.sh [Fetch|Status|Report|Sync|Abort] [target_branch]"
        exit 1
        ;;
esac
