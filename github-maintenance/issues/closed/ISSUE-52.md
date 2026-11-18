# Issue #52: Changes and improvements in the V6

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @Benestinlinson
- **Created**: 2026-10-17T12:04:56Z
- **Updated**: 2026-10-18T05:15:07Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/52
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Now I have installed and used the V6 for several hours, and I have tested too many things, and here are the changes and improvements and issues I have noticed.

**Improvements**

1. The new word learning has been significantly improved, and the keyboard is now learning new words very quickly.

2. A new app icon has been implemented and the current new one is a good one when compared to the old (V5) icon.

3. The unwanted **rambler feedback** toggle has been removed from the toolbox. Now the toolbox is clean.

So these are the improvements and changes I have noticed in the V6.

Now let's talk about the issues I have faced. Actually some are very minor issues, but some like the auto correct and the floating screenshot in the suggestion strip are important ones.

**Issues**

1. The new word learning has been improved, but still the auto correct is not working properly. When I type any words wrongly, the keyboard will suggest the corrected word in the suggestion strip, but when I press the space key, the misspelled word is not correcting automatically. The keyboard should automatically correct the misspelled word when I hit the spacebar button. (For example, just think that I want to type a word "**okke**" and I accidentally typed it as "**olle**" or something. At this situation, when I click the spacebar button, the keyboard should automatically correct it to "**okke**", but now the keyboard is not automatically correcting it. But sometimes occasionally it is correcting.) So the auto correct when hitting the spacebar button while typing still should be improved. On my keyboard settings, the auto correction is turned on. I have ensured that, and also the spell checker is also turned on. **This is an important one and this issue is been there from the V1. So please fix this as soon as possible.**

2. The keyboard is still not showing the last taken screenshot in the suggestion strip. So the floating suggestion for the screenshot should be implemented. **This is an important one.**

3. Also the quick settings shortcuts on the suggestion strip is still not showing on some times. @Akshayykadam  You have mentioned in the reply #47 that this will only happen when we launch the app for the first time like a fresh install and a cold start. But it's wrong. Even on the V6 I am facing sometimes the same issue like the suggestion strip is not showing the quick settings shortcuts on some scenarios.

4. **This one is actually a very important one.**

This is about the Rambler actually. Sometimes the Rambler shows weird issues. I have faced this issue several times. Actually, this is very annoying. I have ensured that I have placed the typewriter at the last point, but still sometimes the Rambler is pasting the text somewhere in between any sentences which I have already typed. And this should not happen, The Rambler should only paste the words at where we have placed the typewriter. **So please fix this as soon as possible.**

These are the issues I have noticed in the V6. 

Now there is a suggestion or a request for a feature.

**Suggestion** - Suppose if we are connecting to an unsaved Wi-Fi, and when we click on the Wi-Fi and try to type the password, the keyboard will automatically show a suggestion in the suggestion strip by saying "Scan text feature". So in this case, it would be very useful that the scan text feature have a QR code reader. Right now, the scan text feature camera does not scan QR codes. So suppose if a person is showing us the Wi-Fi password with a QR code, with that scan text feature, we can just scan the QR code directly from the keyboard and copy the password text inside the QR code simply.

![Screenshot_20261017-173220.png](https://github.com/user-attachments/assets/b4d6ea63-16bc-4993-801b-635d3415e0d3)

You can see a toggle named "Scan password" on the keyboard suggestion strip. So it would be really very nice if you implement a QR code reading feature inside the scan text feature camera. 

So these are the things I want to share with you about the V6.

Thank You. 


### Community Comments:

> **@Akshayykadam** (2026-10-18T05:15:05Z):
>
> Thanks for the detailed testing and breakdown on V6, @Benestinlinson! Really appreciate you putting the time into testing all these flows. Here is where things stand and what has been fixed in the latest build:
> 
> ### 1. Autocorrect on Spacebar
> Good catch on this. In V6, I tuned `intended_oov_min_count` down to 1 so the keyboard would learn custom words almost instantly. But that had an unintended side effect: as soon as you mistyped any word (like "olle") even once, Gboard immediately classified it as an intended custom word in your user history. Once a word is marked as intended, Gboard treats it as verbatim and suppresses spacebar auto-correction.
> 
> I have dialed `intended_oov_min_count` back to 2, enforced `auto_correct_with_replace_text` and `enable_revert_auto_correct_on_pk` in the runtime flags, and ensured `pref_key_auto_correction` defaults to enabled. Now typos will not poison the dictionary on a single keystroke and spacebar auto-correction will commit the top candidate properly.
> 
> ### 2. Floating Screenshot Suggestion
> The preference `enable_screenshot_in_clipboard` now defaults to `true` directly in the settings XML, and I added a hook that actively registers the screenshot `ContentObserver` on `MediaStore` whenever the keyboard opens. 
> 
> **One important note**: Because keyboards run as an Input Method Service, Android security model does not allow Gboard to show a runtime permission prompt while you are typing. Make sure to check **Android Settings → Apps → PixelBoard → Permissions** and ensure **Photos & Videos** (or **Storage** on Android 12 and below) is set to **Allowed**. Without that OS permission, Gboard cannot read the screenshot from storage to display the chip.
> 
> ### 3. Quick Settings Shortcuts in Suggestion Strip
> Gboard shares that top strip between word predictions and your quick settings shortcuts:
> - When you are actively typing or composing, candidate words take priority. You can always tap the `<` or `>` chevron on the far left of the strip to switch between candidate words and your access point shortcuts.
> - In certain apps or fields (like password fields or fields specifying `TYPE_TEXT_FLAG_NO_SUGGESTIONS`), Gboard hides word suggestions completely and shows the shortcuts.
> - I have also enforced `stop_deferring_access_points_tasks = true` so the toolbar icons load immediately without layout delay.
> 
> ### 4. Rambler (Agentic Dictation) Cursor Placement
> Rambler (`Jetson`) is Google contextual LLM dictation engine. Unlike traditional voice typing which blindly appends words at the raw cursor, Rambler reads the text before and after the cursor to support conversational edits (e.g. saying "replace that with..." or editing a previous phrase on the fly).
> 
> When it misinterprets your speech as modifying an earlier part of the sentence, or when an app text view reports a slightly delayed cursor position (very common in WhatsApp and web forms), Rambler model calculates a diff and tries to rewrite earlier text. Because this inference logic is bundled inside Google closed-source `libdictation_jni.so` and speech service, forcing raw text insertion would break the agentic editing features. A good rule of thumb when dictating is to pause briefly before speaking a new sentence so the engine commits the previous clause cleanly.
> 
> ### 5. Suggestion: QR Code Scanner in "Scan Text"
> The "Scan text" camera feature is built on Google Lens / ML Kit OCR, which is specifically trained on line-by-line character recognition (reading letters and numbers for passwords) rather than 2D matrix barcodes. Android already has a quick Wi-Fi QR scanner built into **Settings → Network & internet → Internet → Add network** (or the QR icon), but embedding a barcode/QR decoder inside the keyboard camera viewfinder is a great idea and something I will look into for future releases.
> 
> All the fixes for spacebar autocorrect and the screenshot observer are compiled into the latest build (**v18.4.1-V7 / Patch v1.2.0**). Closing this issue as resolved. Thank you again for the thorough testing!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
