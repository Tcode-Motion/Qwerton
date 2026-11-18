# Issue #5: Battery drain: language pack download loop when the secondary dictation language has no offline pack (follow-up to #3)

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Critical`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @PaoloDelCasale
- **Created**: 2026-10-04T22:57:42Z
- **Updated**: 2026-10-06T13:09:28Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/5
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi @Akshayykadam,

Thank you so much for the kind words on #3, for the careful technical assessment, and for integrating the fix into v1.0.4 and crediting the investigation: it means a lot, and PixelBoard has been a pleasure to work with.

As you suggested, I gave v1.0.4 a spin on my S25 Ultra, this time on the **stable Gboard 18.3.1 release** build. The `GoogleAsrService` binding fix from #3 works as intended (details in the last section), but the battery drain was still there, and I found a second, separate cause. Since it is a different problem from the one in #3, I'm opening it as a new issue. I hope the details below make it worth your time.

## Summary

With `it-IT` as main dictation language and `en-US` as secondary, Gboard's speech eligibility check requests the download of the `en-US` offline pack over and over, about every 6.5 ms, for as long as the keyboard is in use. PixelBoard and Google TTS burn CPU the whole time. A small guard that requests each download only once per process removes the loop on my device.

## Environment

- Device: Samsung Galaxy S25 Ultra, Android 16
- Build: PixelBoard on Gboard `18.3.1.977415014-release-arm64-v8a`, patch bundle 1.0.4
- PixelBoard package: `com.akshaykadam.pixelboard`
- Speech-recognition package: `com.google.android.tts`
- Dictation languages: `it-IT` (main), `en-US` (secondary)

## Observed behavior

Over 16 h 04 min on 1.0.4 (BatteryStats): PixelBoard 59.1 mAh and Google TTS 77.0 mAh. With the keyboard open, the log shows this sequence repeating about every **6.5 ms** (~1,800 times per opening, `SbgChecker` counter at `#8.7e+04` after 6 h):

```
EligibilityChecker  ... SBG_UNAVAILABLE_LANGUAGE_PACK_NOT_INSTALLED (locale en_US)
LanguageDownloadQueue: Starting language download job for en-US
LanguageDownloadManager: Requesting language download ... from ELIGIBILITY_CHECKER
(Google TTS) NGSA.GoogleAsrService: Can't silent download model if not in allowlist.
SbgLanguagePackManager: ModelDownload response onCompleted
LanguageDownloadManager: Language download for en-US has finished with success=true
```

## Analysis

The `en-US` offline pack is not installed (eligibility code 38, `NON_ELIGIBLE_MODEL_DOWNLOAD_NEEDS_USER_REQUEST`). The eligibility checker asks the speech service to download it. The speech service refuses a *silent* download because the renamed package is not in its allowlist, but it completes the response stream without an error, so Gboard records `success=true` although nothing was installed. That completion re-runs the eligibility check, which requests the same download again, with no back-off, for as long as the interaction is open (about 15% of a core in PixelBoard, plus the binder calls and the errors on the Google TTS side). In the logs the loop stops about 1 s after `KEYBOARD_CLOSED`; I did not isolate how much of the drain happens outside keyboard use.

Something that did **not** help, to save time: un-forcing `handle_fallback_inside_sd_stack` removes the `not restoring primary` log line, but the loop is identical.

## Candidate fix

A guard at the start of `LanguageDownloadQueue.enqueue` (`snm.c` in this build): request each download once per language and source in each process, and drop identical repeats. Without a way to download silently, the retries are useless anyway. The patch does nothing on builds where the method is not found.

The change is small: a ~35-line guard class in the extension, a ~55-line patch that injects one call at the start of that method, the registration, and unit tests. 6 files, +163 lines, on top of the current `main`:

https://github.com/PaoloDelCasale/PixelBoard/commit/7edf5c0

Results on the S25 Ultra:

| | before | after |
|---|---|---|
| `Starting language download job` | ~1,800 per keyboard opening | 2 per process start, none afterwards |
| `SbgChecker` counter | `#8.7e+04` in 6 h | `#1.2e+03` in 2 d 8 h |
| Google TTS `Can't silent download` | hundreds per second | 2 per process start |
| PixelBoard | 3.68 mAh/h | 0.43 mAh/h |
| Google TTS | 4.79 mAh/h | 0.06 mAh/h |
| CPU in the 40–50 s after closing the keyboard | ~15% of a core | ~0.02% |

No crashes or ANRs, and Rambler dictation still works in Italian and English (it goes through the multilingual cloud recogniser, so no language pack is involved).

## Interpretation and limits

These are device-specific results from one phone and one language pair, not a controlled A/B. The battery figures come from a short window (6 h 16 min), so a full-day comparison would be more convincing. The numbers were measured with a first version of the guard that let a repeated request through again after 10 minutes; the commit above is the simpler "once per process" one, with the same behaviour on the loop, which I'm re-checking on the device. The fix should be described as **validated on this S25 Ultra**, and testing with other language pairs and devices would be useful.

I haven't opened a pull request, since I didn't want to presume. If you'd like this in the project, I'd be glad to open one in whatever shape you prefer (or you're welcome to take the change from the commit above). I'm also happy to test any follow-up build.

## Related: the `GoogleAsrService` binding from #3

With 1.0.4 the service is no longer kept bound. It is released exactly **20 s after the keyboard is hidden**: `VoiceInputManagerWrapper.shutdown()` schedules `shutdownVoiceInternal()` with a hard-coded 20 s delay (stock Gboard, not something PixelBoard adds), and the timer restarts at every close. Measured: last close 12:51:57, `shutdownVoiceInternal()` 12:52:17. So v1.0.4 does what it should there, exactly as you described.

Thanks again for your time, your thorough review, and for the great work on PixelBoard!


### Community Comments:

> **@Akshayykadam** (2026-10-06T13:09:28Z):
>
> Hi @PaoloDelCasale,
> 
> A huge thank you for your outstanding investigation, profiling logs, and battery diagnostics! Your pinpoint analysis of the coroutine retry behavior in `Lsnm;->c` made resolving this fast and precise.
> 
> ### Root Cause
> When secondary dictation languages (such as Italian) are active, Gboard requests Google Speech Services (`com.google.android.tts`) to silently provision offline language packs. Because Speech Services rejects silent download requests for the modified package signature/ID, Gboard caught the failure and continuously re-triggered the download coroutine at ~150 requests/second, causing the persistent CPU wake-lock and battery drain you observed in standby.
> 
> ### Fix Applied in Patch v1.0.5 / v18.4.1 Release
> - **In-Process Download Guard**: Added `GboardLanguageDownloadGuard` to intercept language pack download triggers. It enforces a strict one-request limit per language tag per process lifecycle, completely preventing the retry spin loop while retaining standard speech recognition functionality.
> - **Dual-Version Support**: Implemented bytecode patching for both Gboard 18.3.1 (`Lsnm;->c`) and the new 18.4.1 release base (`Lsqk;->c`).
> - **Impact**: Eliminates the ~150 req/sec loop, dropping idle standby CPU from ~15% to 0.02% and reducing battery consumption from ~3.68 mAh/h down to normal ~0.43 mAh/h.
> 
> The fix is live in **PixelBoard v18.4.1 (Patch Bundle v1.0.5)**. Thank you again for your incredible contribution to the project!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
