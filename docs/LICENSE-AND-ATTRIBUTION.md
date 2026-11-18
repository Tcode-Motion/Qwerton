# ⚖️ NovaBoard: Legal, Licensing & Attribution Compliance Report

> **Comprehensive copyright audit, copyleft compliance (GPLv3), and proprietary asset boundary analysis.**

---

## 1. Upstream License Architecture

The patch framework and runtime extension are licensed under the **GNU General Public License v3.0 (GPLv3)**:

```
NovaBoard - Gboard Enhancement & Custom Keyboard Framework
Copyright (C) 2026 NovaBoard Contributors
Based on PixelBoard by Akshay Kadam (@Akshayykadam)
Based on Gboard patch framework by Jason Wu (@jasonwu1994)

This program is free software: you can redistribute it and/or modify
it under the terms of the GNU General Public License as published by
the Free Software Foundation, either version 3 of the License, or
(at your option) any later version.
```

---

## 2. Component Licensing Breakdown

| Subsystem / Component | License | Copyright Holder / Origin | Distribution Requirements |
| :--- | :--- | :--- | :--- |
| **`pixelboard-patches/patches/`** | GNU GPL-3.0 | Akshay Kadam, Jason Wu | Source code must remain open under GPL-3.0. Modifications must be marked. |
| **`pixelboard-patches/extensions/`** | GNU GPL-3.0 | Akshay Kadam | Source code must remain open under GPL-3.0. |
| **`tools/patcher.jar`** | GNU GPL-3.0 | Morphe App / ReVanced Team | Open-source bytecode patch engine. |
| **`tools/sanitize_apk_resources.py`** | GNU GPL-3.0 | PixelBoard Contributors | Open-source build utility. |
| **`build.ps1` / `build.sh`** | GNU GPL-3.0 | NovaBoard / PixelBoard Contributors | Build automation scripts. |
| **Google Gboard Base APK** | Proprietary | Google LLC | **Proprietary Commercial Binary**. Not covered by GPLv3! |
| **Google Sans Flex Font** | Proprietary / Google Font License | Google LLC | Embedded keycap font asset. |
| **Gemini Rambler Speech Models** | Proprietary | Google LLC | Neural weights and on-device split libraries. |

---

## 3. The Proprietary Binary vs. Open Source Boundary

> [!CAUTION]
> ### Crucial Legal Boundary: Never Conflate the Patch with the Base App
> The GPL-3.0 license in this repository applies **strictly to our original source code, bytecode patch definitions, and injected runtime extension**. It does **NOT** grant any license or right to re-license, sell, or redistribute Google's proprietary Gboard binaries, native `.so` libraries, or trademarked assets.

### Key Rules for Safe & Legal Distribution:
1. **Never commit stock Gboard APKs into Git**:
   - `input/gboard.apk` is ignored via `.gitignore`.
   - Never host or store proprietary Google APKs in public GitHub repositories.
2. **Recommended Distribution Model (Self-Patching)**:
   - The safest legal distribution method (identical to ReVanced and Morphe) is to publish **the compiled patch bundle (`.mpp`) and the automated build scripts**.
   - End users provide their own legally obtained stock Gboard APK from Google Play, and the script applies the patches locally on the user's machine.
3. **Trademark Restrictions**:
   - Do not name your final application "Google Keyboard", "Gboard Mod", or "PixelBoard".
   - Use an independent, distinctive name (such as `NovaBoard`) and custom app icons.
   - Do not claim official endorsement by Google or Alphabet Inc.

---

## 4. Upstream Attribution Notices

In accordance with Section 4 and 5 of the GNU General Public License v3.0, the following attribution notices must remain preserved in all source code headers and in the application's **About / Legal** page:

```
Acknowledgements & Third-Party Credits:
- Akshay Kadam (@Akshayykadam) - Maintainer of PixelBoard patch framework
- Jason Wu (@jasonwu1994) - Original Gboard patch architecture
- Francisco Valentim Castilho (@franciscovalentim) - Rambler rotation grace period state machine
- AnhDuck (@AnhDuck) - Extended clipboard retention slider and localization
- The Morphe & ReVanced Open Source Communities - Patcher engine and ARSCLib tooling
```

---

## 5. User Privacy & Cloud Data Handling

- **Local-First Operation**: NovaBoard does not introduce any telemetry, user tracking, or keylogging services.
- **Microphone & Speech**: Audio during Rambler voice typing is streamed solely to Android's configured speech service or processed locally on-device.
- **AI Writing Tools**: In-line proofreading and rewriting requests communicate with Google's Gboard server backend via encrypted HTTPS (`https://`). No personal typing data is intercepted or stored on third-party proxy servers.
