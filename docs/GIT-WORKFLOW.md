# 🌳 NovaBoard: Git Workflow & Branching Architecture

> **Complete Git branch model, remote topology, commit conventions, and repository protection rules.**

---

## 1. Remote Topology

NovaBoard uses a strict asymmetric remote architecture to guarantee that custom code can never accidentally be pushed upstream:

```
                  ┌──────────────────────────────────────────┐
                  │    Official Upstream GitHub Repository   │
                  │   https://github.com/Akshayykadam/       │
                  │              PixelBoard                  │
                  └────────────────────┬─────────────────────┘
                                       │
                               git fetch upstream
                              (PUSH DISABLED ⛔)
                                       │
                                       ▼
                  ┌──────────────────────────────────────────┐
                  │          Local Workstation Repo          │
                  │              02-MY-KEYBOARD              │
                  └────────────────────┬─────────────────────┘
                                       │
                                git push origin
                              (FULL RW ACCESS ✅)
                                       │
                                       ▼
                  ┌──────────────────────────────────────────┐
                  │       Your Private / Personal GitHub     │
                  │               Repository                 │
                  │   https://github.com/your-username/      │
                  │              my-keyboard                 │
                  └──────────────────────────────────────────┘
```

### Remote Verification:
In `02-MY-KEYBOARD`, remotes are configured as:
```powershell
git remote -v
```
Output:
```
origin    https://github.com/your-username/my-keyboard.git (fetch)
origin    https://github.com/your-username/my-keyboard.git (push)
upstream  https://github.com/Akshayykadam/PixelBoard.git (fetch)
upstream  NO_PUSH_ALLOWED (push)
```
> [!NOTE]
> Even if a developer accidentally types `git push upstream main`, Git will reject the push immediately because the push URL is mapped to `NO_PUSH_ALLOWED`.

---

## 2. Branching Model

```mermaid
gitGraph
    commit id: "v1.3.5 Base"
    branch develop
    checkout develop
    commit id: "Init NovaBoard Arch"
    commit id: "Modular Branding Config"
    branch feature/redesign-settings
    checkout feature/redesign-settings
    commit id: "New Card Layout"
    commit id: "Material 3 Colors"
    checkout develop
    merge feature/redesign-settings id: "Merge Settings UI"
    branch upstream-sync-20261120
    checkout upstream-sync-20261120
    commit id: "Pull Upstream v1.3.6"
    checkout develop
    merge upstream-sync-20261120 id: "Integrate Upstream Fixes"
    checkout main
    merge develop id: "Release v1.0.0-dev" tag: "v1.0.0-dev"
```

### Branch Roles & Responsibilities:

| Branch | Purpose & Rules | Protection Level |
| :--- | :--- | :--- |
| **`main`** | Production-ready, stable releases. Every commit is tagged and deployable. | Highly Protected. No direct commits; merge only from `develop`. |
| **`develop`** | Active integration branch. Where completed features and verified syncs land. | Protected. Direct commits allowed only for minor configuration. |
| **`upstream-sync`** / `upstream-sync-<ts>` | Ephemeral sandbox branches used exclusively to pull and verify upstream PixelBoard changes. | Temporary. Deleted after merging cleanly into `develop`. |
| **`feature/<name>`** | Isolated feature development (e.g. `feature/dark-oled-theme`, `feature/ai-ollama-bridge`). | Scratch / Developer. Merged into `develop` via pull request. |
| **`hotfix/<name>`** | Emergency fixes targeting production issues on `main`. | Temporary. Merged into both `main` and `develop`. |

---

## 3. Commit Message Standards

All commits must follow the **Conventional Commits** specification:

```
<type>(<scope>): <short description in present tense>

[optional body explaining motivation and context]

[optional footer referencing issues or upstream PRs]
```

### Types:
- `feat`: A new user-facing feature or enhancement (e.g. `feat(settings): add OLED black theme toggle`).
- `fix`: A bug fix (e.g. `fix(rambler): prevent audio session drop on rapid rotation`).
- `sync`: Integrating upstream changes (e.g. `sync(upstream): integrate PixelBoard v1.3.6 patch bundle`).
- `refactor`: Code reorganization without functional changes (e.g. `refactor(ui): extract preview card component`).
- `build`: Changes affecting build scripts or dependencies (e.g. `build(win): optimize zipalign detection in build.ps1`).
- `docs`: Documentation updates (e.g. `docs(sync): add conflict resolution guide`).

---

## 4. Feature Development Cycle

1. **Start from clean `develop`**:
   ```powershell
   git checkout develop
   git pull origin develop
   ```
2. **Create a feature branch**:
   ```powershell
   git checkout -b feature/custom-theme-engine
   ```
3. **Develop and commit**:
   ```powershell
   git commit -m "feat(theme): add dynamic Material You keycap accenting"
   ```
4. **Verify locally**:
   ```powershell
   .\build.ps1 -VerifyOnly
   ```
5. **Merge into `develop`**:
   ```powershell
   git checkout develop
   git merge --no-ff feature/custom-theme-engine
   git branch -d feature/custom-theme-engine
   ```
6. **Push to your remote**:
   ```powershell
   git push origin develop
   ```
