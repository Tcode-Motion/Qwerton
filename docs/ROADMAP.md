# 🗺️ NovaBoard: Project Roadmap & Development Milestones

> **Staged development roadmap from architectural foundation to full independent keyboard release.**

---

## 📅 Roadmap Overview

```mermaid
timeline
    title NovaBoard Development Milestones
    Milestone 1 : Complete Two-Repo Setup : Reverse Engineering Audit : Windows 11 Build Engine : Sync Automation
    Milestone 2 : Brand Identity & Logo : Package ID Finalization : Configurable Naming
    Milestone 3 : Settings UI Redesign : Material 3 Design System : Live Preview Engine
    Milestone 4 : Multi-Provider AI Engine : Local Ollama Bridge : Custom Tone Presets
    Milestone 5 : Theme Engine Evolution : OLED Pure Black : Animated Dynamic Keys
    Milestone 6 : Automated CI/CD : GitHub Actions Pipeline : Public Release (v1.0.0)
```

---

## 🎯 Milestone Breakdown

### 🟢 Milestone 1: Architectural Foundation & Tooling (CURRENT STAGE - COMPLETED)
- [x] Reverse-engineer upstream PixelBoard v1.3.5 and Gboard v18.6.3 bytecode architecture.
- [x] Establish the clean Two-Repository architecture (`01-UPSTREAM-PIXELBOARD/` and `02-MY-KEYBOARD/`).
- [x] Protect upstream reference mirror with `ORIGINAL-DO-NOT-EDIT.md` and read-only safeguards.
- [x] Implement deterministic, non-destructive upstream synchronization scripts (`sync-upstream.ps1` and `sync-upstream.sh`).
- [x] Develop native Windows 11 PowerShell build system (`build.ps1`) with SDK auto-detection.
- [x] Fix cross-platform Windows `.exe`/`.bat` execution in `tools/sanitize_apk_resources.py`.
- [x] Author 14 technical documentation specifications with Mermaid architecture diagrams.

---

### 🟡 Milestone 2: Independent Branding & Identity (NEXT UP)
- [ ] Select final project brand name and permanent application logo.
- [ ] Finalize custom application package name (e.g. `com.novaboard.app`).
- [ ] Update `options.json`, `patches-bundle.json`, and `keyboard.config.json` with final identity.
- [ ] Design custom adaptive app icon and notification status drawables.

---

### 🟡 Milestone 3: Complete UI/UX Redesign
- [ ] Establish modern design system tokens (typography, corner radii, elevation, paddings).
- [ ] Redesign `GboardPatchesSettingsActivity.java` with modular card components.
- [ ] Implement enhanced real-time keyboard preview (`GboardKeyboardPreviewController.java`).
- [ ] Design streamlined first-launch onboarding & keyboard activation walkthrough.

---

### 🔵 Milestone 4: Multi-Provider AI Writing Assistant
- [ ] Decouple `GboardAiWritingToolsRuntime.java` from exclusive Google Gboard server backend.
- [ ] Add support for custom AI provider endpoints (OpenAI API, Anthropic Claude, Gemini API, or local Ollama).
- [ ] Implement user-configurable API key entry in Settings with `EncryptedSharedPreferences`.
- [ ] Add custom tone presets (e.g. *Technical*, *Academic*, *Bullet-Points*, *Pirate*).

---

### 🔵 Milestone 5: Advanced Themes & Expressive Keycaps
- [ ] Implement high-contrast OLED Pure Black theme (`#000000` true blacks for battery savings).
- [ ] Support dynamic keycap border animations and reactive tap ripples.
- [ ] Add customizable sound packs and haptic feedback intensity curves.

---

### 🟣 Milestone 6: Automated CI/CD & Production Release
- [ ] Set up GitHub Actions CI workflow for compiling `.mpp` patch bundles on every commit.
- [ ] Implement automated release tagging and in-app updater endpoint synchronization.
- [ ] Publish standalone `.mpp` patch bundles and setup guides for the community.
