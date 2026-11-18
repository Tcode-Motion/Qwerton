# Issue #134: [Bug] Rambler dictation overwrites existing text instead of inserting repeated phrases.

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @Wolfsaf
- **Created**: 2026-11-03T10:38:46Z
- **Updated**: 2026-11-10T05:05:07Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/134
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi Akshay!

First, thank you for PixelBoard! I genuinely love its voice dictation. The recognition quality and automatic formatting are excellent.

However, I've discovered a rather serious and reproducible issue with Rambler dictation.

Test 1: Repeated text disappears

Using a different voice input tool (ChatGPT), enter this Russian sentence:

Тридцать восемь попугаев пошли купаться в море. Ни один не выплыл.

Move the cursor to a new line.

Start a new PixelBoard Rambler dictation session.

Speak exactly the same sentence.

Actual result: Nothing new is inserted. Rambler apparently treats the sentence as already transcribed, even though this is a completely separate dictation session.

Test 2: Existing text is overwritten

This example is even more concerning.

Using ChatGPT voice input, enter:

Я протестую, ваша честь, — сказал прокурор.

("I object, Your Honor," said the prosecutor.)

Move the cursor to a new insertion position.

Start PixelBoard voice dictation and say:

Я протестую, ваша честь, — сказал адвокат.

("I object, Your Honor," said the defense attorney.)

Expected result: Both sentences should remain in the text.

Actual result: PixelBoard changes the existing word прокурор (prosecutor) to адвокат (defense attorney). No second sentence is inserted!

I watched the existing text change right in front of me.

Control test: When I dictated a completely different sentence after the existing one, PixelBoard inserted it correctly and preserved the original text.

This suggests that Rambler may interpret repeated or highly similar speech as a correction of existing text rather than new dictation.

I understand that PixelBoard is an unofficial implementation of Google's Rambler functionality, so the underlying behavior may originate from Google's model rather than your modifications.

Nevertheless, I believe this is important because voice dictation should not silently overwrite existing content when the user intends to insert new text.

Would it be possible to investigate whether this behavior comes from the Rambler engine or from the surrounding text/context handling?

Thanks again for your excellent work on PixelBoard!


### Community Comments:

> **@andersmmg** (2026-11-05T19:50:18Z):
>
> I believe this is how Rambler is meant to work, as you can edit text using rambler as well. For example, if I write "This is a test" then activate Rambler and say "make it all caps," it will change it to "THIS IS A TEST"

> **@Akshayykadam** (2026-11-10T05:05:07Z):
>
> Hi @Wolfsaf ,
> 
> Thanks for reporting this issue! This has been addressed and fixed in the latest **PixelBoard v1.3.4** release.
> 
> You can check out the full release details and download the updated build here:
> 
> -  [**Release Notes (v1.3.4)**](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.4)
> -  [**Direct APK Download (PixelBoard-1.3.4.apk)**](https://github.com/Akshayykadam/PixelBoard/releases/download/1.3.4/PixelBoard-1.3.4.apk)
> 
> Please give this version a try and let us know if everything works smoothly for you. Thanks for your support!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
