# Issue #68: Changes and improvements in V7

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `Extended Clipboard`
- **Author**: @Benestinlinson
- **Created**: 2026-10-20T13:45:50Z
- **Updated**: 2026-10-28T11:16:23Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/68
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
@Akshayykadam  Okay, now I have been using the V7 for the past two days and given the keyboard, it's time to learn new words and my usage pattern, and I think now the keyboard has been improved a lot, like the auto correction and also the new words learning, and also the stability of overall keyboard has been improved so much, And also about that quick settings shortcuts not showing on the suggestions strip when the keyboard launch has been fixed i think, Like I have not faced that issue after the latest update Also still there are some kind of issues which I have already reported, 

Like the screenshot floating suggestion on the suggestion strip is still not showing. The screenshot is only showing inside the clipboard option. It's not showing on the suggestion strip, so it should be fixed.

And the auto correct while hitting the space bar button should be improved. It's not working all the time. Sometimes it's not working, sometimes it is working. So it needs a improvement.

So these are the changes and improvements I have noted in the V7.


### Community Comments:

> **@Akshayykadam** (2026-10-24T14:18:09Z):
>
> Hi @Benestinlinson! 👋
> 
> Thank you so much for the detailed feedback and for giving V7 the time to learn your typing habits! It's awesome to hear that word learning, suggestion strip shortcut stability, and overall keyboard performance have visibly improved for you. 
> 
> Regarding the two remaining issues you highlighted:
> 
> ---
> 
> ### 1. Screenshot Floating Suggestion Strip
> * **Why it shows in Clipboard but not the strip:** Opening the Clipboard drawer triggers an immediate synchronous media scan, which is why the image appears there. In contrast, the floating chip on the suggestion strip relies on a background `ContentObserver` monitoring `MediaStore` within a tight time window (~30–60s). On standalone package IDs, OEM battery optimization often suspends background observers.
> * **Troubleshooting:** Make sure **Settings > Clipboard > "Show recent screenshots in clipboard"** is toggled ON, and PixelBoard has **Photos & Videos / Storage** permissions granted.
> * **Next Steps:** I’m looking into hooking `onStartInputView` so PixelBoard actively checks for recent screenshots whenever the keyboard opens, rather than relying solely on the background observer.
> 
> ---
> 
> ### 2. Spacebar Auto-Correction Inconsistency
> * **Why it happens:** Gboard’s `Delight5` decoder relies on a dynamic confidence threshold. If a word's likelihood score falls just below the trigger threshold (or if an app sets `NO_SUGGESTIONS` on search/URL fields), Gboard intentionally avoids auto-committing on space to prevent accidental typos.
> * **Next Steps:** We are currently evaluating adjustments to the auto-correction trigger predictor (`auto_correction_threshold`) to make spacebar commits more consistent without making the keyboard overly aggressive or clobbering intentional slang.
> 
> ---
> 
> Really appreciate your continuous testing and detailed bug reports across releases—they help make PixelBoard significantly better! Keep the observations coming. 🙌

> **@Benestinlinson** (2026-10-24T14:58:40Z):
>
> Okey, i now understand about the issue of screenshot Suggestion on the suggestion pill And the inconsistency of autocorrect on spacebar And  also just to clarify that in my settings the **photos and media permission** is turned ON for Pixelboard.
> 
> Now let me go through the new updated version 18.5.3 and test it. 


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
