#!/usr/bin/env python3
"""
Generates the comprehensive Qwerton Brand Identity Presentation & Audit document.
Outputs to:
  - 02-MY-KEYBOARD/docs/QWERTON_LOGO_CONCEPTS.md
"""

import os
import json

CONCEPTS_DIR = "02-MY-KEYBOARD/branding/concepts"
OUTPUT_DOC = "02-MY-KEYBOARD/docs/QWERTON_LOGO_CONCEPTS.md"

# Import CONCEPTS from generator
from generate_concept_svgs import CONCEPTS

def generate_markdown():
    lines = []
    lines.append("# QWERTON: BRAND IDENTITY SYSTEM & LOGO CONCEPT PRESENTATION")
    lines.append("## Stage 1: Identity Audit & Concept Design Sheet\n")
    lines.append("**Target App Name:** `Qwerton`  ")
    lines.append("**Target Package / Application ID:** `com.keyboard.qwerton`  ")
    lines.append("**Status:** Review & Selection Phase (**Hard Hold Active** — No production icons or packages replaced until user selection)  ")
    lines.append("**Target Environment:** Android 10 - 16+ (Material You Adaptive Icons, Themed Vector Icons, Subpixel OLED Displays)\n")
    lines.append("---\n")

    lines.append("## 1. COMPREHENSIVE REPOSITORY IDENTITY AUDIT REPORT\n")
    lines.append("An exhaustive scan of the repository was conducted to identify every location where the legacy app identity, package ID, name, icons, and metadata reside. The table below outlines every affected file and the precise update plan for **Stage 2** (post-selection).\n")

    audit_table = """
| Subsystem / Location | Current Value / State | Target Stage 2 Value | Mechanism & Impact |
| :--- | :--- | :--- | :--- |
| **`keyboard.config.json`** | `"appName": "PixelBoard"`, `"applicationId": "com.google.android.inputmethod.latin"` | `"appName": "Qwerton"`, `"applicationId": "com.keyboard.qwerton"` | Master configuration file driving dynamic builds via `build.ps1 -ApplyConfig`. |
| **`options.json`** (`pixelboard-patches/...`) | `"app_display_name": "PixelBoard"`, `"package_name": "com.google.android.inputmethod.latin"` | `"app_display_name": "Qwerton"`, `"package_name": "com.keyboard.qwerton"` | Controls default patch options in the Morphe patcher engine during APK reconstitution. |
| **`Constants.kt`** (`pixelboard-patches/...`) | `APP_NAME = "PixelBoard"`, `PATCH_VERSION = "v1.4.0"` | `APP_NAME = "Qwerton"`, `PATCH_VERSION = "v2.0.0-qwerton"` | Central Kotlin constants referenced across patch logic and logging. |
| **`GboardPackageRenameResourcePatch.kt`** | Default package option `com.google.android.inputmethod.latin` | Default package option `com.keyboard.qwerton` | Replaces Android package identity, updates `<manifest package="...">`, renames content provider authorities (`.inputcontent`, `.fileprovider`), and replaces icons. |
| **Launcher Icons: Mipmap Folders** (`.../icons/mipmap-*`) | Legacy PixelBoard icon PNGs (mdpi, hdpi, xhdpi, xxhdpi, xxxhdpi) | Generated rasterized PNGs of selected Qwerton logo at exact density scales | Applied to legacy Android launcher home screens and settings lists. |
| **Adaptive Foreground Vector** (`.../icons/drawable_0x7f080516.xml`) | Legacy PixelBoard vector drawable | Android XML vector `<vector>` of selected Qwerton foreground glyph (108x108dp viewport) | Primary adaptive icon layer rendered on Android 8.0+ devices. |
| **Adaptive Background Vector** (`.../icons/drawable/ic_launcher_background.xml`) | Dark gradient `#1E1F22` | Coordinated Qwerton background plane / radial underglow | Background layer for adaptive squircle/circle clipping. |
| **Monochrome Themed Icon** (`.../icons/drawable/ic_launcher_monochrome.xml`) | Legacy single-color vector | Pure monochrome vector of selected Qwerton glyph | Powers Android 13+ dynamic Material You launcher icon theming. |
| **Settings Strings** (`.../gboard_settings_text.xml`) | `"PixelBoard Settings"`, `"PixelBoard is a modified..."` | `"Qwerton Settings"`, `"Qwerton is an independent Android keyboard..."` | In-app settings preferences header, about dialog, and feature descriptions. |
| **`build.ps1` & `build.sh`** | Default `-TargetPackage "com.google.android.inputmethod.latin"`, `-AppName "PixelBoard"` | Default `-TargetPackage "com.keyboard.qwerton"`, `-AppName "Qwerton"` | Host build scripts orchestration. |
| **`README.md` & Root Documentation** | PixelBoard references and documentation | Qwerton standalone branding and setup instructions | Public repository documentation. |
"""
    lines.append(audit_table)
    lines.append("\n---\n")

    lines.append("## 2. DESIGN PHILOSOPHY & BRAND ARCHETYPES\n")
    lines.append("Qwerton is engineered as a **premier, standalone physical-feeling typing instrument** for Android. Rather than adopting generic AI sparkles or gradient spheres, every concept is rooted in the tactile craft of keyboards:\n")
    lines.append("- **The Keycap**: Physical depth, dish concavity, sculpt, and bevels.\n")
    lines.append("- **The Switch**: Cross-stems, actuation points, light-beams, and tactile break points.\n")
    lines.append("- **The Velocity**: Glide paths, insertion cursors, text carets, and haptic acoustic feedback.\n")
    lines.append("- **The Typographic 'Q'**: A decisive circular bowl terminating in an engineered, assertive tail.\n\n")

    lines.append("---\n")
    lines.append("## 3. THE 12 ORIGINAL LOGO CONCEPTS (+ 1 HOMAGE CONCEPT)\n")

    for i, c in enumerate(CONCEPTS, 1):
        cid = c["id"]
        cname = c["name"]
        archetype = c["archetype"]
        desc = c["desc"]
        colors = c["colors"]

        lines.append(f"### Concept {i:02d}: {cname}")
        lines.append(f"**Archetype:** *{archetype}*  ")
        lines.append(f"**Design Rationale:** {desc}\n")

        lines.append("**Color Specifications:**")
        lines.append(f"- **Primary Core:** `{colors['primary']}` | **Accent:** `{colors['accent']}` | **Dark Canvas:** `{colors['dark_bg']}` | **Light Canvas:** `{colors['light_bg']}`\n")

        # Read SVGs
        with open(os.path.join(CONCEPTS_DIR, f"{cid}_icon_dark.svg"), "r", encoding="utf-8") as f:
            svg_dark = f.read().replace("\n", " ").strip()
        with open(os.path.join(CONCEPTS_DIR, f"{cid}_icon_light.svg"), "r", encoding="utf-8") as f:
            svg_light = f.read().replace("\n", " ").strip()
        with open(os.path.join(CONCEPTS_DIR, f"{cid}_icon_mono.svg"), "r", encoding="utf-8") as f:
            svg_mono = f.read().replace("\n", " ").strip()
        with open(os.path.join(CONCEPTS_DIR, f"{cid}_combined_dark.svg"), "r", encoding="utf-8") as f:
            svg_combo_dark = f.read().replace("\n", " ").strip()

        # Scaled versions for small size preview
        svg_48 = svg_dark.replace('width="120" height="120"', 'width="48" height="48"')
        svg_24 = svg_dark.replace('width="120" height="120"', 'width="24" height="24"')

        lines.append("| Dark Theme Icon (120px) | Light Theme Icon (120px) | Monochrome (Android 13+) | Small Form (48px / 24px) |")
        lines.append("| :---: | :---: | :---: | :---: |")
        lines.append(f"| {svg_dark} | {svg_light} | {svg_mono} | {svg_48}<br><br>{svg_24} |")
        lines.append("")
        lines.append("**Combined Brandmark & Wordmark:**\n")
        lines.append(f"<div align=\"center\">\n\n{svg_combo_dark}\n\n</div>\n")
        lines.append("---\n")

    lines.append("## 4. ANALYSIS OF USER'S REFERENCE IMAGES & CONCEPT 13 INTEGRATION\n")
    lines.append("The user uploaded 4 reference images showcasing an illuminated 3D keycap with a prominent black 'Q' and vivid electric cyan wedge tail, floating above an illuminated dark keyboard matrix.\n")
    lines.append("### Key Visual Strengths of the Reference:\n")
    lines.append("1. **Instant Legibility:** The bold circular bowl of the 'Q' with the solid cyan angular tail creates an unmistakable glyph that reads instantly even from across the room.\n")
    lines.append("2. **High Tactile Contrast:** The white/pearl keycap face set against dark blue/black chassis provides maximum luminance contrast.\n")
    lines.append("3. **Contextual Storytelling:** The subtle keyboard base immediately signals 'Keyboard' without needing text explanation.\n\n")

    lines.append("### How Concept 13 Translates This into Android Adaptive Icon Standards:\n")
    lines.append("- **Adaptive Foreground Layer (`res/drawable/ic_launcher_foreground.xml`):** The isolated elevated keycap face (108dp circle with 72dp safe zone), rendering the bold black Q and cyan wedge tail on white enamel.\n")
    lines.append("- **Adaptive Background Layer (`res/drawable/ic_launcher_background.xml`):** The deep navy matrix with subtle ambient underglow and faint key grid lines.\n")
    lines.append("- **Monochrome Layer (`res/drawable/ic_launcher_monochrome.xml`):** Vector contour of the keycap perimeter and Q glyph for Android 13/14/15 Material You dynamic color palette theming.\n\n")

    lines.append("---\n")
    lines.append("## 5. SELECTION & NEXT STEPS (HARD HOLD IN EFFECT)\n")
    lines.append("> [!IMPORTANT]\n")
    lines.append("> **NO CODE MODIFICATIONS OR ICON OVERWRITES HAVE BEEN APPLIED YET.**\n")
    lines.append("> We are strictly observing the user's instructions: design, audit, present, and wait for explicit selection.\n\n")
    lines.append("### How to Select Your Preferred Concept:\n")
    lines.append("Please reply with your preferred choice:\n")
    lines.append("- **Example A:** `I choose Concept 13 (The Illuminated Hyper-Keycap)`\n")
    lines.append("- **Example B:** `I choose Concept 04 (The Terminal Cursor)`\n")
    lines.append("- **Example C:** `I choose Concept 13, but modify the background to obsidian black`\n\n")
    lines.append("Once you confirm your choice, we will immediately initiate **Stage 2: Full Application of Identity & Packaging**:\n")
    lines.append("1. Generate full density mipmap icon drawables (`mdpi`, `hdpi`, `xhdpi`, `xxhdpi`, `xxxhdpi`).\n")
    lines.append("2. Generate Android Adaptive Icon XML (`ic_launcher_foreground.xml`, `ic_launcher_background.xml`, `ic_launcher_monochrome.xml`).\n")
    lines.append("3. Update `keyboard.config.json` with app name `Qwerton` and package ID `com.keyboard.qwerton`.\n")
    lines.append("4. Update `options.json`, `Constants.kt`, and `gboard_settings_text.xml`.\n")
    lines.append("5. Build, verify, and package the release.\n")

    content = "\n".join(lines)
    with open(OUTPUT_DOC, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Presentation document written successfully to {OUTPUT_DOC}")

if __name__ == "__main__":
    generate_markdown()
