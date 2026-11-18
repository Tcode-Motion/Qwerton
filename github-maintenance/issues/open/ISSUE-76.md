# Issue #76: Voice typing in Standard mode with Advanced voice typing on deletes part of the dictated text when you tap the mic again to stop

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @andrewmatten
- **Created**: 2026-10-23T02:16:57Z
- **Updated**: 2026-10-23T02:22:09Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/76
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
**What happens**
When I use voice typing with Dictation type set to Standard and the "Advanced voice typing" option turned on, and tap the mic button again to finish, a chunk of what I just dictated sometimes disappears straight after the tap. The words show up fine while I'm talking, then about 0.1 seconds after that tap the latest passage (the underlined, not-yet-finished part) is replaced by a much shorter piece. It isn't rephrased, it's just gone. Earlier, already-finished text stays.

**How to reproduce**
1. Open any text box and switch to PixelBoard.
2. Set Dictation type to Standard (not Rambler) with Advanced voice typing on, then tap the mic.
3. Dictate a couple of longer sentences.
4. Tap the mic button again while the last part is still underlined.
5. Sometimes (around half of long dictations for me) part of the text vanishes.

**What I expected**
The text stays as dictated, like stock Gboard.

**Notes**
- Happens on the original PixelBoard 18.4.1 (com.akshaykadam.pixelboard, 18.4.1.985164140).
- Stock Gboard on the same phone doesn't do this, even when I try hard to trigger it.
- Rambler isn't the cause: it happens with Rambler never used since the keyboard started.
- I haven’t confirmed whether it also happens with Advanced voice typing turned off.
- Only seen when tapping the mic to stop. Letting dictation end by itself after a pause hasn't lost text for me.
- Phone: Pixel 8 Pro, Android 17.

**How I found it**
I've been building a feature for PixelBoard in my own fork (a single tap / double tap mic setting for Standard and Rambler, which I'll send as a separate PR). While testing it I noticed text going missing, added length-only debug logging to my build, and then confirmed the same thing happens on your original PixelBoard without my changes.

**Measurements (from my fork's debug build, text lengths only, never the text itself)**
- 212 characters -> 40 after the stop tap
- 148 -> 97, 172 -> 137, 227 -> 100 in other tries
- The drop happens ~110-140 ms after the stop tap. Gboard's own final `commitText` (stack: `fvy.c` -> `fvy.g` -> `own.f` -> `InputConnection.commitText`) replaces the whole current composing span with a much shorter string, sometimes even after the final recognition result has already arrived. So it looks like a decoder/editor bookkeeping mismatch at stop, not a recognition problem.

```
STOP_SHRINK_COMMIT composing=91 commit=40   (field 148 -> 97)
```

**A fix that works for me**
In my fork I added a small guard that only runs for about 2 seconds after a Standard stop tap: if Gboard is about to replace the current composing text with something much shorter (more than 10 characters shorter, or under 75% of it), it calls `finishComposingText()` instead, which keeps what's on screen, and briefly ignores the duplicate update that follows. It never touches Rambler.

- With the guard off: text loss within about 10 minutes of trying.
- With the guard on: over a day of daily use and deliberate attempts, no loss, and the log shows it catching real cases (e.g. a 188-character passage that Gboard was about to cut to 41).

It hooks the same native call sites as above (`own.f` commitText and `own.h` setComposingText, plus stop-event and selection callbacks in `pbb`). I'm happy to send it as a small separate PR, with a setting to switch it off, if you'd like it. Or feel free to fix it your own way.

Happy to test a build or grab more logs.



---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
