# Issue #48: [Accessibility] "Open features menu" grid is inaccessible via Screen Reader linear swipe (Window Focus/Event issue).

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @mohamedtechnology
- **Created**: 2026-10-17T01:56:23Z
- **Updated**: 2026-10-18T05:59:58Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/48
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi Akshay, amazing work on PixelBoard bypassing the AI hardware locks!

I'm reporting a critical accessibility issue inherited from the base Gboard APK regarding the "Open features menu" (the grid containing features like Text editing, Translate, One-handed mode, etc.).

**The Bug:**
When the features grid is opened, screen reader users (TalkBack/Jieshuo) cannot swipe linearly to navigate the buttons. The entire area behaves like a dead zone. 

However, after running a deep node inspection, the buttons *do* exist perfectly in the Accessibility Tree:
- `className: android.widget.Button`
- `contentDescription: Text editing` (and others)
- `focusable: true`
- `clickable: true`

**The Root Cause:**
The issue lies in the Window/Container state. The accessibility node log shows:
`AccessibilityWindowInfo[... type=TYPE_INPUT_METHOD... focused=false, active=false]`
    
When the UI swaps from the main keyboard to the features grid, the new view container does not request accessibility focus, nor does it fire an `AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED`. Because the parent window loses active focus, screen readers completely skip its children during linear swipe navigation.

**Proposed Fix:**
Since you are already deep into the code, could you patch this view transition? Explicitly sending a `TYPE_WINDOW_STATE_CHANGED` event or forcing the parent container to call `requestAccessibilityFocus()` when the menu opens should fix it.

Fixing this Google-inherited spaghetti code would make a massive difference for visually impaired users relying on your mod!

<!-- Failed to upload "Screenshot_20261017_045224.jpg" -->

<img width="1080" height="2392" alt="Image" src="https://github.com/user-attachments/assets/562aa5df-59b7-4eac-b916-fba3a35fb200" />


### Community Comments:

> **@Akshayykadam** (2026-10-18T05:14:17Z):
>
> Hi @mohamedtechnology,
> 
> First off, huge thank you for the incredible diagnosis and deep node inspection! Having the exact accessibility tree logs and root cause made fixing this so much cleaner.
> 
> You were spot-on: Google’s base implementation swaps the view hierarchy to `AccessPointsPanel` / `AccessPointsPanelV2` without notifying the accessibility framework, leaving the window unfocused and TalkBack treating the panel as a dead zone.
> 
> ### What was patched:
> 1. **Window State Notification**: Hooked `onVisibilityChanged` across `AccessPointsPanel`, `AccessPointsPanelV2`, and `AccessPointsPanelViewPage` to dispatch `AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED` as soon as the panel becomes visible.
> 2. **Accessibility Pane Title**: Sets `setAccessibilityPaneTitle` ("More options" / features menu) and enforces `IMPORTANT_FOR_ACCESSIBILITY_YES` so screen readers recognize the container as an active interactive pane.
> 3. **Automated Focus Traversal**: Added an accessibility focus dispatcher that traverses the panel and calls `ACTION_ACCESSIBILITY_FOCUS` on the first accessible feature button (e.g., Text Editing / Translate). Linear swiping now navigates cleanly across the entire grid without skipping.
> 
> This fix is committed, verified, and compiled into the latest build (**v18.4.1-V7 / Patch v1.2.0**). Closing this as resolved. Thank you for making PixelBoard accessible for everyone!

> **@mohamedtechnology** (2026-10-18T05:20:33Z):
>
> > Hi [@mohamedtechnology](https://github.com/mohamedtechnology),
> > 
> > First off, huge thank you for the incredible diagnosis and deep node inspection! Having the exact accessibility tree logs and root cause made fixing this so much cleaner.
> > 
> > You were spot-on: Google’s base implementation swaps the view hierarchy to `AccessPointsPanel` / `AccessPointsPanelV2` without notifying the accessibility framework, leaving the window unfocused and TalkBack treating the panel as a dead zone.
> > 
> > ### What was patched:
> > 1. **Window State Notification**: Hooked `onVisibilityChanged` across `AccessPointsPanel`, `AccessPointsPanelV2`, and `AccessPointsPanelViewPage` to dispatch `AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED` as soon as the panel becomes visible.
> > 2. **Accessibility Pane Title**: Sets `setAccessibilityPaneTitle` ("More options" / features menu) and enforces `IMPORTANT_FOR_ACCESSIBILITY_YES` so screen readers recognize the container as an active interactive pane.
> > 3. **Automated Focus Traversal**: Added an accessibility focus dispatcher that traverses the panel and calls `ACTION_ACCESSIBILITY_FOCUS` on the first accessible feature button (e.g., Text Editing / Translate). Linear swiping now navigates cleanly across the entire grid without skipping.
> > 
> > This fix is committed, verified, and compiled into the latest build (**v18.4.1-V7 / Patch v1.2.0**). Closing this as resolved. Thank you for making PixelBoard accessible for everyone!
> 
> Thank you ❤️

> **@mohamedtechnology** (2026-10-18T05:59:58Z):
>
> Hi. Afger some testing, trying touch exploration in this area still doesn't work with the screen reader called Jieshuo / CSR. The touch exploration works fine in the emoji tab, if  it's helps. 
> Another bug in Gboard, Jieshuo doesn't announce some accessibility announcements, like Shift enabled, Shift disabled, Caps lock enabled / disabled, settings opened / closed, alternatives available / dismissed, and many more. 
> Although it's announcing some other announcements, like suggestion was kept / removed. 
> Thanks for your great work!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
