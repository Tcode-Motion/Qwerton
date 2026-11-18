# 🤝 NovaBoard: Contributing Guidelines

> **Coding standards, patch authoring rules, and review workflows for contributors.**

---

## 1. Codebase Philosophy

1. **Minimal Surface Area**: Do not modify stock Gboard bytecode unless strictly necessary to unlock or repair a feature.
2. **Programmatic View Creation**: All user interface elements in `pixelboard-patches/extensions/` must be constructed programmatically in Java to prevent resource ID conflicts with obfuscated Gboard layouts.
3. **Upstream Respect**: Maintain clean separation between upstream sync points and downstream custom code.

---

## 2. Directory & Language Standards

| Subsystem | Language | Purpose & Coding Rules |
| :--- | :--- | :--- |
| `pixelboard-patches/patches/` | **Kotlin** | Bytecode AST transformations. Use Morphe patch DSL (`resourcePatch`, `bytecodePatch`). Follow official Kotlin code style. |
| `pixelboard-patches/extensions/`| **Java (Android)** | Injected runtime library. Use pure Android framework APIs. Maintain backward compatibility down to Android 10 (API 29). |
| `scripts/` | **PowerShell / Bash** | Automation scripts. Maintain cross-platform parity between `.ps1` and `.sh`. |
| `docs/` | **Markdown** | Architecture and technical guides. Include Mermaid diagrams for complex interactions. |

---

## 3. How to Author a New Bytecode Patch

1. Identify the target class or method in Gboard by decompressing the base APK with JADX / APKTool.
2. Create a new Kotlin patch file in `pixelboard-patches/patches/src/main/kotlin/.../features/<feature>/`:
   ```kotlin
   package com.akshaykadam.pixelboard.patches.gboard.features.myfeature

   import com.akshaykadam.pixelboard.patches.shared.bytecodePatch

   val gboardMyCustomPatch = bytecodePatch(
       name = "My Custom Patch",
       description = "Custom functionality description.",
   ) {
       // Search for method signature and inject Smali / Dex instructions
   }
   ```
3. Register the patch in `GboardPatchRegistry.kt` and add it to `patches-list.json`.
4. Rebuild the patch bundle:
   ```powershell
   .\build.ps1 -Rebuild
   ```

---

## 4. How to Extend the Settings Dashboard

To add a new setting or toggle:
1. Open `pixelboard-patches/extensions/extension/src/main/java/.../settings/GboardPatchesSettingsActivity.java`.
2. Locate the appropriate category section (e.g. `createVoiceSection()` or `createGeneralSection()`).
3. Instantiate a new switch or action card using the existing helper methods:
   ```java
   View myToggleCard = createSwitchCard(
       context,
       "My New Feature",
       "Enables custom keyboard behavior",
       "pref_key_my_new_feature",
       true, // default value
       (buttonView, isChecked) -> {
           // Handle toggle event
       }
   );
   containerLayout.addView(myToggleCard);
   ```

---

## 5. Pre-Submission Checklist

Before creating a commit or pull request, verify:
- [ ] `./build.ps1 -VerifyOnly` passes with zero errors.
- [ ] No hardcoded personal paths, keys, or secrets are present.
- [ ] Code compiles cleanly without deprecated API warnings on API 29–36.
- [ ] Meaningful commit messages following Conventional Commits (`feat:`, `fix:`, `sync:`).
