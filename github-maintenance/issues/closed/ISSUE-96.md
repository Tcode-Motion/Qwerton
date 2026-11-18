# Issue #96: Dictionary, where?

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @GrayLanterns
- **Created**: 2026-10-25T10:37:15Z
- **Updated**: 2026-11-13T13:15:24Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/96
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hey dev, I can't seem to locate the dictionary option in the new release's settings menu. Is it hidden somewhere or was it intentionally left out? 


### Community Comments:

> **@jsfernandes1** (2026-10-25T11:37:01Z):
>
> And it doesn't appear here either, I missed it. Version 1.3.1
> 
> <img width="1812" height="3344" alt="Image" src="https://github.com/user-attachments/assets/74639e62-8c08-4002-bf48-3b4fb4d7586e" />

> **@Akshayykadam** (2026-10-25T15:11:46Z):
>
> Hey @GrayLanterns and @jsfernandes1 ,
> 
> It was definitely **not** intentionally left out! 
> 
> In Gboard 18.5.3.99+, Google changed internal resource IDs, which caused our bloatware-removal routine to accidentally prune the native **Dictionary** (`LatinDictionarySettingsFragment`) and **Physical keyboard** preferences alongside the promotional items.
> 
> This has been fully diagnosed and resolved in the newly released **[PixelBoard v1.3.2](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.2)**
> 
> Updating to **v1.3.2** will restore your **Dictionary** and **Personal dictionary** options right in the main settings screen:
> - **Direct APK Download**: [PixelBoard-1.3.2.apk](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.2/PixelBoard-1.3.2.apk)
> - **Morphe Patch Bundle**: [patches-1.3.2.mpp](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.2/patches-1.3.2.mpp)
> 
> Please update to v1.3.2 and let us know if everything is back where it belongs!

> **@GrayLanterns** (2026-11-13T13:15:24Z):
>
> Thanks for the super quick fix and apologies for the delayed feedback :)


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
