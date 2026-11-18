# 🎨 NovaBoard: UI/UX Redesign Inventory & Design System Specification

> **Comprehensive UI inventory, screen flow analysis, and modern design system foundation for NovaBoard's redesign.**

---

## 1. UI Screen & Component Inventory

| Screen / Component | Existing Upstream State | Issues & Critique | Redesign Direction (NovaBoard) |
| :--- | :--- | :--- | :--- |
| **1. First Launch & Setup** | System default IME dialog | Utilitarian, jarring step-by-step | Multi-stage illustrated card wizard with live status indicators |
| **2. Onboarding Flow** | None (direct into settings) | No introduction to Rambler or AI | 3-step carousel: Enable -> Select -> Try Natural Voice |
| **3. Activation Instructions**| Plain text dialog | Unclear for OEM skins (MIUI/OneUI)| OEM-aware visual guide (One UI, Pixel, HyperOS tabs) |
| **4. Default Keyboard View** | Stock Gboard with Belka keys | Keycaps feel generic stock | Custom pill keycaps, variable Sans Flex weight, micro-elevation |
| **5. Keyboard Toolbar** | Crowded icon strip | Fixed icons, poor customization | Modular dock with drag-to-reorder action pills |
| **6. Voice Typing Interface** | Stock Google mic overlay | Fades too quickly on silence | Glowing dynamic waveform bar with clear filler-removal badge |
| **7. AI Writing Assistant** | Basic popup dialog | Minimal feedback during generation | Floating sparkle card with instant tone toggle chips & diff highlights |
| **8. Clipboard Manager** | 100-item vertical list | Hard to navigate long history | Tabbed layout: "Recent", "Pinned", "Screenshots", with search bar |
| **9. Language Selection** | Deeply nested in settings | Requires 3 taps to change layout | Quick-switch globe modal with recent language pins |
| **10. Theme Selection** | Static list of colors | No live keyboard preview | Real-time interactive preview canvas with OLED true black |
| **11. Settings Dashboard** | 5,200 lines in single Java file | Giant monolithic scrolling list | Categorized card hierarchy: Voice, AI, Typing, Appearance |
| **12. Advanced Settings** | Monolithic switch list | Overwhelming for casual users | Progressive disclosure with collapsible "Expert Mode" sections |
| **13. About & Legal Page** | Plain text links | Cluttered attribution | Clean card layout showing build hash, GPL-3.0, and contributor credits |
| **14. Privacy & Permissions**| Generic Android dialogs | Unclear why mic/clipboard needed | Transparent permission cards explaining exact data flow |
| **15. In-App Updater** | Basic download notification | Progress bar often unreadable | Modern bottom sheet with release changelog and one-tap install |

---

## 2. NovaBoard Design System Foundation

### 1. Typography Hierarchy
Utilizes **Google Sans Flex** variable font:
- **Display**: Google Sans Flex Medium, 24sp, Line Height 32sp (Headers, Onboarding titles)
- **Title**: Google Sans Flex Medium, 18sp, Line Height 24sp (Card titles, Section headers)
- **Body Large**: Google Sans Flex Regular, 16sp, Line Height 22sp (Main setting labels)
- **Body Medium**: Google Sans Flex Regular, 14sp, Line Height 20sp (Secondary descriptions)
- **Label / Chip**: Google Sans Flex SemiBold, 12sp, Line Height 16sp (Tone chips, keycaps)

### 2. Color Palette & Theming Tokens

```mermaid
graph LR
    subgraph DarkTheme ["OLED Dark Theme (Default)"]
        D_BG["Surface: #121212"]
        D_Card["Card: #1E1E24"]
        D_Accent["Primary Accent: #9D4EDD"]
        D_Key["Keycap: #2B2B36"]
        D_Text["Text: #F8F9FA"]
    end

    subgraph LightTheme ["Clean Minimal Light Theme"]
        L_BG["Surface: #F8F9FA"]
        L_Card["Card: #FFFFFF"]
        L_Accent["Primary Accent: #7B2CBF"]
        L_Key["Keycap: #E9ECEF"]
        L_Text["Text: #212529"]
    end
```

### 3. Component Architecture & Spacing
- **Corner Radii**:
  - Keycaps: `12dp` rounded rectangle (Belka Expressive).
  - Setting Cards: `16dp` continuous squircle corners.
  - Suggestion Chips: `20dp` pill capsules.
  - Bottom Sheets: `24dp` top corner radius.
- **Spacing Grid**:
  - Micro: `4dp` (Key gap, chip internal margin)
  - Small: `8dp` (List item padding, toolbar spacing)
  - Medium: `16dp` (Card interior padding, screen margins)
  - Large: `24dp` (Section separation)
- **Motion & Micro-Interactions**:
  - Key Press: `scale(0.96)` for 60ms with cubic-bezier `(0.2, 0.0, 0.0, 1.0)`.
  - Suggestion Chip Inset: Fade and slide from bottom `+8dp` over 120ms.
  - Haptic Feedback: Distinct crisp haptic click via `VibrationEffect.createPredefined(EFFECT_CLICK)`.
