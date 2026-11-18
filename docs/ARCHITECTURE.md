# 🏛️ NovaBoard: System Architecture & Technical Specification

> **Comprehensive architectural design of the bytecode transformation, runtime injection, and synchronization engine.**

---

## 1. High-Level System Architecture

NovaBoard decouples keyboard innovation into three cleanly partitioned layers:
1. **The Base Engine (Stock Gboard)**: Provides input connection routing, gesture tracking, layout metrics, and platform IME integration.
2. **The AST Bytecode Transformation Layer (`pixelboard-patches/patches`)**: Morphe-driven patch definitions that modify DEX bytecode during packaging to disable signature verification, rename package authority, and wire runtime extension hooks.
3. **The Injected Runtime Extension (`pixelboard-patches/extensions`)**: Compiled Java/Android runtime package (`.rve`) containing the user-facing settings dashboard, AI writing tools client, Rambler state machine, and in-app updater.

```mermaid
graph TD
    subgraph Host ["Build Host Environment (Windows 11)"]
        BaseAPK["Stock Gboard APK<br/>(v18.6.3.100 arm64-v8a)"]
        PatchesSrc["Patches Source<br/>(Kotlin AST Transforms)"]
        ExtSrc["Extension Source<br/>(Java / Android Views)"]
        PatcherJar["patcher.jar<br/>(Morphe/ReVanced Engine)"]
        Sanitizer["sanitize_apk_resources.py<br/>(zipalign + apksigner)"]
    end

    subgraph BuildPipeline ["Automated Build Pipeline (build.ps1)"]
        PatchesSrc -->|Gradle Compilation| MPP["Patches Bundle (.mpp)"]
        ExtSrc -->|Gradle Extension Task| RVE["Runtime Extension (.rve)"]
        RVE --> MPP
        BaseAPK & MPP --> PatcherJar
        PatcherJar --> RawAPK["Unsanitized Patched APK"]
        RawAPK --> Sanitizer
        Sanitizer --> FinalAPK["Final Signed Coexisting APK"]
    end

    subgraph RuntimeEngine ["Target Android Device (API 29-36)"]
        FinalAPK --> IME["Android InputMethodManager"]
        IME --> CoreIME["Gboard Core Engine (Obfuscated)"]
        CoreIME -->|Hook Invocation| InjectedRVE["Injected Runtime (.rve)"]
        InjectedRVE --> SettingsUI["NovaBoard Settings Activity"]
        InjectedRVE --> AIWriting["AI Writing Tools Controller"]
        InjectedRVE --> RamblerVoice["Rambler Dictation Engine"]
    end
```

---

## 2. In-Depth Android Keyboard Input Flow

When a user taps an input field in any Android application, the following interaction sequence occurs:

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant App as Host Application (e.g. Chat/Browser)
    participant IMM as Android InputMethodManager
    participant GboardCore as NovaBoard Patched Engine
    participant Ext as Injected Runtime Extension (.rve)
    participant ASR as Speech / Rambler Engine
    participant Server as AI Backend

    User->>App: Focuses on EditText
    App->>IMM: startInputView()
    IMM->>GboardCore: onCreateInputView()
    GboardCore->>Ext: GboardLifecycleDelegate.onInputStarted()
    
    rect rgb(30, 30, 40)
        Note over GboardCore,Ext: Touch & Typing Event Pipeline
        User->>GboardCore: Key Tap or Glide Trace
        GboardCore->>GboardCore: Next-Word Prediction / Language Model
        GboardCore->>Ext: Check Active Undo / Suggestion Strip State
        Ext-->>GboardCore: Inject Undo Chip if Autocorrect Triggered
        GboardCore->>App: InputConnection.commitText()
    end

    opt Voice Dictation (Rambler Mode)
        User->>GboardCore: Taps Microphone Icon
        GboardCore->>Ext: Activate Rambler Voice Pipeline
        Ext->>ASR: Stream Audio (1.5s Rotation Grace Period Active)
        ASR-->>Ext: Return Raw Recognized Tokens with Fillers
        Ext->>Ext: Strip Filler Words ("um", "ah") & Preserve Mid-Sentence Diffs
        Ext->>App: InputConnection.setComposingText()
    end

    opt AI Writing Assistant
        User->>GboardCore: Taps ✨ Writing Tools Icon
        GboardCore->>Ext: GboardAiWritingToolsRuntime.openPromptDialog()
        Ext->>User: Display Tone Chips (Casual, Professional, Concise, Emotive)
        User->>Ext: Selects "Professional"
        Ext->>Server: Evaluate Template & Request Rephrase
        Server-->>Ext: Return Suggested Rewrite
        Ext->>User: Display Clickable Suggestion Chips
        User->>Ext: Taps Suggestion Chip
        Ext->>App: InputConnection.commitText(replacement)
    end
```

---

## 3. Gemini Rambler Natural Voice Dictation State Machine

The Rambler dictation system filters speech disfluencies and handles device display rotation seamlessly:

```mermaid
stateDiagram-v2
    [*] --> Idle: App Launched / Keyboard Idle
    
    Idle --> Initializing: Mic Icon Pressed
    Initializing --> Listening: Microphone Granted & SpeechRecognizer Bound
    
    state Listening {
        [*] --> StreamingAudio
        StreamingAudio --> FillerFiltering: Raw Speech Tokens Received
        FillerFiltering --> StreamingAudio: Stripped ("um", "ah", "err")
    }
    
    Listening --> RotationGrace: Configuration Change (Device Rotated)
    state RotationGrace {
        [*] --> TimerRunning: Start 1500ms Grace Period
        TimerRunning --> RestoreSession: Gboard Input Data Re-created (<80ms)
    }
    RestoreSession --> Listening: Dictation Resumed Without Audio Abort
    TimerRunning --> Aborted: Grace Period Expired (>1500ms)
    
    Listening --> TextCommitted: User Taps Keyboard / Speaks Final Sentence
    TextCommitted --> Idle: InputConnection Updated
    Aborted --> Idle: Session Teardown
```

---

## 4. AI Writing Tools Request & Prompt Evaluation Workflow

```mermaid
flowchart TD
    A["User triggers ✨ Writing Tools in Suggestion Strip"] --> B["Extract Selected Text or Current Sentence"]
    B --> C{"Text Length & Token Sanity Check"}
    C -->|Empty / Whitespace| D["Show 'Please select text' Toast"]
    C -->|Valid Text| E["Evaluate Gboard Prompt Template"]
    E --> F["Prepare JSON Payload with Tone Parameters"]
    F --> G["Dispatch to Google Gboard Server Backend"]
    G --> H{"Server Response Status"}
    H -->|200 OK with Candidates| I["Parse Rewritten Suggestions"]
    H -->|Timeout / Network Error| J["Fallback Gracefully (Offline Cache / User Alert)"]
    I --> K["Render Interactive Suggestion Chips in Strip"]
    K --> L["User Clicks Chosen Suggestion"]
    L --> M["Perform Atomic InputConnection Replacement"]
```

---

## 5. Build, Sanitization & Packaging Pipeline

```mermaid
flowchart LR
    subgraph Step1 ["1. Patch Compilation"]
        A1["Kotlin Patches Source"] --> B1["Gradle :patches:buildAndroid"]
        A2["Java Runtime Extension"] --> B1
        B1 --> C1["PixelBoard.mpp (Bundle)"]
    end

    subgraph Step2 ["2. Bytecode Modification"]
        C1 --> D1["patcher.jar Engine"]
        S1["Stock Gboard APK"] --> D1
        O1["options.json (Config)"] --> D1
        K1["pixelboard.keystore"] --> D1
        D1 --> E1["Patched APK"]
    end

    subgraph Step3 ["3. Resource Sanitization & Signing"]
        E1 --> F1["tools/sanitize_apk_resources.py"]
        F1 --> G1["Restore Pristine Binary XMLs"]
        G1 --> H1["Android SDK zipalign"]
        H1 --> I1["Android SDK apksigner (v2/v3)"]
        I1 --> J1["Final Verified APK"]
    end
```

---

## 6. Feature Dependency Matrix

```mermaid
graph TD
    CoreGboard["Stock Gboard Engine Base"] --> SigBypass["Add Gboard Signature Bypass Patch"]
    CoreGboard --> PkgRename["Package Rename Patch (Coexistence)"]
    
    SigBypass --> ExtCarrier["Extension Carrier Patch"]
    PkgRename --> ExtCarrier
    
    ExtCarrier --> SettingsPatch["Gboard Patches Settings Patch"]
    
    SettingsPatch --> VoiceTyping["Advanced Voice Typing Patch"]
    SettingsPatch --> AIWriting["AI Writing Tools Patch"]
    SettingsPatch --> ClipPatch["Extended Clipboard Patch"]
    SettingsPatch --> M3Styling["Material 3 Expressive Styling"]
    
    VoiceTyping --> RamblerEngine["Rambler Dictation Engine & Rotation Guard"]
    AIWriting --> WritingRuntime["Writing Tools Server Runtime"]
    ClipPatch --> ClipSlider["24h/30d Clipboard Retention Slider"]
    M3Styling --> RoundedKeys["Rounded Keycaps & Sans Flex Font"]
```
