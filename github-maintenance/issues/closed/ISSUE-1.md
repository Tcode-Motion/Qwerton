# Issue #1: Password manager

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Documentation issue`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @dula34
- **Created**: 2026-09-20T11:02:03Z
- **Updated**: 2026-10-12T20:27:42Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/1
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
External password managers (Safe in Cloud) do not offer password auto-fill when I have the cursor in the credential form. I use patched version via morphe


### Community Comments:

> **@bruglet** (2026-09-20T17:34:47Z):
>
> Want to confirm that in-line autofill (the one where options appear as a suggestion card in the keyboard itself) is not working with PixelBoard for Bitwarden, it uses the overlay instead.

> **@Akshayykadam** (2026-09-26T02:26:47Z):
>
> Hi @dula34 and @bruglet,
> 
> Thank you for reporting this and providing the clarification regarding the overlay fallback!
> 
> Here is a breakdown of what is happening under the hood and how to get autofill working reliably with external password managers like Bitwarden and SafeInCloud.
> 
> ---
> 
> ### Technical Explanation: Why the Overlay is Used Instead of Inline Chips
> 
> In Android 11+, autofill uses a two-tier presentation model:
> 1. **Inline Autofill**: Suggestion chips rendered directly within the keyboard suggestion strip (`InlineSuggestionsRequest`).
> 2. **Dropdown / Overlay Autofill**: A system-level floating menu rendered over or below the text field.
> 
> If any stage of the inline handshake fails between the OS, the password manager, and the keyboard, Android automatically falls back to the floating overlay (or fails to show suggestions if the provider does not provide fallback views).
> 
> In PixelBoard, this typically occurs due to one of three reasons:
> 
> 1. **Accessibility Service Conflict (Most Common)**:
>    - External password managers often prompt users to enable the **Accessibility Service** in Android Settings.
>    - When an Accessibility service is active on Android, the OS Autofill framework automatically disables inline suggestions for security reasons unless the IME explicitly specifies `android:supportsInlineSuggestionsWithTouchExploration="true"`. Because stock Gboard only declares standard inline support, Android suppresses keyboard chips and reverts to the floating overlay.
> 2. **OEM ROM Security on Non-System IMEs**:
>    - Stock Gboard (`com.google.android.inputmethod.latin`) runs as a privileged system IME. PixelBoard is renamed to `com.akshaykadam.pixelboard` to allow side-by-side installation.
>    - Some OEM ROMs (e.g., Samsung One UI, Xiaomi MIUI/HyperOS) treat sideloaded IMEs with higher scrutiny on secure password fields (`textPassword`) and enforce overlay presentation instead of allowing third-party keyboards to host credential chips.
> 3. **Suggestion Strip Setting**:
>    - Gboard's internal `DeviceIntelligenceExtension` checks whether the suggestion strip is enabled. If Gboard's suggestion strip is disabled, it will immediately decline the inline autofill request.
> 
> ---
> 
> ### Troubleshooting & Steps to Restore Functionality
> 
> #### For Bitwarden:
> 1. **Check Bitwarden Autofill Settings**:
>    - Go to **Bitwarden > Settings > Auto-fill**.
>    - Make sure **Auto-fill Service** is enabled and set as your system default.
>    - Enable **Use Inline Autofill**.
>    - **Crucial test**: If **Use Accessibility** is turned ON, try temporarily toggling **Accessibility OFF**. Many users find that turning off Bitwarden's Accessibility Service immediately restores inline suggestions on the keyboard strip.
> 2. **Battery Optimization**:
>    - Ensure Bitwarden is set to **Unrestricted** battery usage in Android Settings so the autofill binder does not get terminated in the background.
> 
> #### For Safe In Cloud:
> 1. **Enable Android Autofill Framework**:
>    - In **Android Settings > System > Languages & input > Autofill service** (or *Passwords & accounts*), ensure **Safe In Cloud** is selected as the default autofill service.
>    - In Safe In Cloud, ensure autofill via Android Autofill API is enabled rather than relying strictly on the legacy accessibility overlay.
> 
> #### For PixelBoard:
> - Ensure the suggestion strip is visible:
>   - Open **PixelBoard Settings > Text correction > Show suggestion strip** $\to$ **ON**.
> 
> ---
> 
> ### What We're Doing on the PixelBoard End
> 
> We are testing a resource/manifest enhancement to declare:
> ```xml
> android:supportsInlineSuggestionsWithTouchExploration="true"

> **@dula34** (2026-09-26T05:31:02Z):
>
> Hi @Akshayykadam,
> 
> Thanks for the detailed breakdown!
> I went through all the troubleshooting points on my side:
> Device: Google Pixel (stock Android)
> 
> Accessibility Services: Completely disabled across the whole system
> 
> Suggestion Strip: Enabled in PixelBoard settings
> 
> Autofill Provider: SafeInCloud set via the standard Android Autofill framework
> 
> To help narrow this down, I also tested Microsoft SwiftKey (installed as a standard third-party IME) alongside the stock Gboard on the exact same setup. Both display the inline suggestions from SafeInCloud properly, which suggests the OS and the password manager do support inline presentation for non-system keyboards here.
> Is there any way we could debug this together or collect relevant logs from the autofill handshake?

> **@alincornel** (2026-10-12T20:27:42Z):
>
> I think I found the actual root cause of this, and it's not the accessibility, OEM or suggestion-strip settings. That also explains @dula34's case: on a clean Pixel setup, SwiftKey and stock Gboard work, but PixelBoard doesn't.
> 
> In Gboard, inline autofill chips are requested and rendered by the `DeviceIntelligenceExtension` module. That module is only loaded when the Phenotype flag `enable_device_intelligence` is on. Its compiled-in default is `false`, and stock Gboard gets it turned on server-side. Because PixelBoard uses a renamed package (`com.akshaykadam.pixelboard`), it never receives that server config. The module never loads, `onCreateInlineSuggestionsRequest` returns `null`, and Android falls back to the overlay.
> 
> Fix in #24: force `enable_device_intelligence` to `true` in the existing flag-getter hook.
> 
> **Tested on a Samsung Galaxy Z Fold7, Android 17, with Bitwarden.** Before the fix it showed only the overlay. With the fix the suggestions appear as inline chips in the keyboard strip, like in stock Gboard.
> 
> @Akshayykadam could you reopen this issue until #24 is merged? It isn't fixed in the current release.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
