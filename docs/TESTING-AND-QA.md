# 🧪 NovaBoard: Testing Foundation & Quality Assurance Suite

> **Comprehensive test execution matrix, automated verification checks, regression procedures, and bug tracking templates.**

---

## 1. Test Verification Matrix

| Test Suite | Scope & Target Subsystem | Execution Method | Pass Criteria |
| :--- | :--- | :--- | :--- |
| **1. Build Verification** | `build.ps1 -VerifyOnly` | Automated CLI | Java 21, Android SDK build-tools, and Python detected cleanly. |
| **2. Patch Recompilation** | `.\build.ps1 -Rebuild` | Gradle CLI | `.mpp` patch bundle compiles with exit code 0. |
| **3. Resource Sanitization**| `sanitize_apk_resources.py` | Python CLI | Restores binary XMLs, `zipalign` succeeds, `apksigner verify` outputs `VERIFIED`. |
| **4. Package Installation** | `adb install -r output/PixelBoard.apk` | ADB Shell | Package installed cleanly without `INSTALL_FAILED_CONFLICTING_PROVIDER` or signature errors. |
| **5. IME Registration** | `adb shell ime list -a` | ADB Shell | `com.novaboard.app/.LatinIME` listed as enabled input method. |
| **6. Touch & Glide Typing** | Manual EditText interaction | Interactive Manual | Keypress renders character within 16ms; gesture trails render smoothly. |
| **7. Suggestion Strip Undo** | Autocorrect single word | Interactive Manual | Undo button appears in strip; 1 tap reverts autocorrected word. |
| **8. Rambler Voice Dictation**| Mic activation in noisy environment | Device Microphone | Filters filler words ("um", "ah"); retains mid-sentence edits. |
| **9. Display Rotation Guard** | 90° device rotation while speaking | Physical Device | Dictation holds session open across 1.5s grace period without abort. |
| **10. AI Writing Tools** | Trigger ✨ Writing Tools on text | Interactive Manual | Returns suggestions across 4 tones within 3 seconds. |
| **11. Extended Clipboard** | Copy 5 text snippets; reboot device | Device Reboot | All 5 clips retained in clipboard history after reboot. |
| **12. Side-by-Side Coexist** | Type on stock Gboard, then switch | System IME Switcher | Both keyboards switch seamlessly with zero state corruption. |

---

## 2. Regression Testing Procedure After Upstream Sync

Whenever new commits or releases are pulled from upstream via `scripts/sync-upstream.ps1`:
```mermaid
flowchart TD
    A["1. Complete Merge in Sync Branch"] --> B["2. Run ./build.ps1 -VerifyOnly"]
    B --> C["3. Recompile Patch Bundle (./build.ps1 -Rebuild)"]
    C --> D["4. Apply Patches to input/gboard.apk"]
    D --> E["5. Deploy to Device (adb install -r)"]
    E --> F["6. Execute 10-Point Sanity Check"]
    F --> G{"All Tests Pass?"}
    G -->|Yes| H["Merge Sync Branch into develop"]
    G -->|No| I["File Bug Report using Template below & Resolve"]
```

---

## 3. Bug Tracking Template

When filing an issue in your repository, use the following template:

```markdown
### 🐛 Bug Report

**Summary**: 
[Brief description of the failure]

**Subsystem Affected**:
- [ ] Core Input / Touch
- [ ] Rambler Voice Dictation
- [ ] AI Writing Tools
- [ ] Extended Clipboard
- [ ] Settings UI / Customization
- [ ] Build & Packaging

**Environment Details**:
- **Android Version**: [e.g. Android 14 / API 34]
- **Device Model**: [e.g. Pixel 8 / Samsung Galaxy S23]
- **Base Gboard Version**: [e.g. 18.6.3.1002251336]
- **NovaBoard Version**: [e.g. 1.0.0-dev]

**Steps to Reproduce**:
1. Open any app with an input field.
2. Tap...
3. Observe...

**Expected Behavior**:
[What should happen]

**Actual Behavior**:
[What actually happened, including logcat output]

**Logcat Trace**:
```shell
adb logcat -d -s GboardNova:* AndroidRuntime:*
```
```

---

## 4. Test Report Template

```markdown
# 📋 NovaBoard Quality Assurance Execution Report

**Date of Execution**: YYYY-MM-DD  
**Tester**: [Name / Agent]  
**Target Build**: output/NovaBoard-vX.X.X.apk (Commit: [Git Hash])  
**Target Device**: [Device Model] running Android [Version]  

### Summary of Results:
- **Total Tests Executed**: 12
- **Passed**: 12
- **Failed**: 0
- **Blocked**: 0

### Test Execution Details:
| Test ID | Test Name | Status | Observed Behavior |
| :--- | :--- | :--- | :--- |
| TC-01 | Build Verification | PASS | All toolchains verified in 1.2s. |
| TC-02 | Patch Compilation | PASS | `.mpp` built cleanly. |
| TC-03 | APK Signing | PASS | Verified with `apksigner verify`. |
| TC-04 | Installation | PASS | Installed side-by-side with stock Gboard. |
| TC-05 | IME Activation | PASS | Activated in Android settings. |
| TC-06 | Keycap Input | PASS | Latency < 16ms. |
| TC-07 | Undo Autocorrect | PASS | Reverted text accurately. |
| TC-08 | Rambler Voice | PASS | Filtered filler words smoothly. |
| TC-09 | Rotation Grace | PASS | Audio remained active through 90° rotation. |
| TC-10 | AI Writing Tools | PASS | Proofreading chips rendered in strip. |
| TC-11 | Clipboard Retention | PASS | Retained clips past reboot. |
| TC-12 | Coexistence | PASS | Stock keyboard untouched. |

**Verdict**: 🟢 RELEASE CANDIDATE APPROVED
```
