# Issue #47: Improvements in stable V5

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `AI Writing Tools`
- **Author**: @Benestinlinson
- **Created**: 2026-10-16T06:18:02Z
- **Updated**: 2026-10-17T13:23:40Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/47
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
I have installed the latest PixelBoard stable V5 and the keyboard has been improved a lot, like the auto-correction and the grammar check, and also overall the keyboard has been optimised.

#Fixes 1. As said, The quick insert feature has been Fixed. The V4 was facing a force stopping keyboard issue, but on this V5 the problem has been solved and it is working completely fine now.

#Changes 2. Like mentioned in the release note, the keyboard app icon has been changed with a new updated one. (In my opinion the old stock Google keyboard icon was the better one. Or this new PixelBoard icon should be updated with a more updated icon. The current one feels like a cheap keyboard app icon.)

![Screenshot_20261016-114231.png](https://github.com/user-attachments/assets/bb503e17-892e-40a8-9487-9d297aba1816)

#Improvements 3. The auto-correct feature when tapping the space button and the grammar check has been improved. It is working fine now, but still some improvements needed. ( @Akshayykadam You mentioned that this will be improved in the upcoming update.)

#Issue 4. And the screenshot floating suggestion on the suggestion strip is not still fixed on the stable V5 update, so it should be also been fixed on the next update.

#Issue 5. Also the AI writing tools have some issues, it will show that it fails to generate the suggestion.

![Screenshot_20261016-115001.png](https://github.com/user-attachments/assets/c6af617b-5f34-470c-8859-1b4ad1b96671)




So these are the changes and issues I have noted in the new update. So now I am waiting for the next update which fixes the auto-correct not working on some scenarios and also the suggestion strip toolbar quick settings not showing on the first launching of keyboard. ( Issue #44)


### Community Comments:

> **@Akshayykadam** (2026-10-17T05:26:24Z):
>
> Hey @Benestinlinson,
> 
> Thanks for the detailed feedback on V5! Just pushed v18.4.1-V6 (Patch v1.1.0) addressing these issues:
> 
> 1. App Icon: Replaced the icon completely with a clean, proper adaptive icon pack (no more low-res or generic look).
> 
> 2. Toolbar Shortcuts (Issue #44): Just to clarify, this delay will now only ever occurred right after the very first clean install on cold start it will work completely fine on every launch after that. I've patched the initialization flags (stop_deferring_access_points_tasks) in V6 so the shortcuts show up immediately even on first boot.
> 
> 3. AI Writing Tools: Pre-seeded the required consent flags (jarvis_consent_history, pref_key_writing_tools_opt_in) so it doesn't fail or get stuck trying to initialize.
> 
> 4. Word Learning / Autocorrect: Lowered the dictionary learning threshold to 1 so Gboard learns custom words right away.
> 
> 6. Quick Insert: Kept the V5 fix intact and added additional safety checks for Android 16.
> 
> Download V6 Release: [v18.4.1-Stable-V6](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V6)
> Direct APK: [PixelBoard-18.4.1-V6.apk](https://github.com/Akshayykadam/PixelBoard/releases/download/v18.4.1-Stable-V6/PixelBoard-18.4.1-V6.apk)
> Give V6 a try and let me know if everything is running smoothly on your end!

> **@Benestinlinson** (2026-10-17T05:38:40Z):
>
> @Akshayykadam, Okay, now I have installed the latest version V6. So let me use and test it.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
