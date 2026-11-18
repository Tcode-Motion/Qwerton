# Issue #44: The new changes and issues I have noticed in the new V4

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @Benestinlinson
- **Created**: 2026-10-15T13:58:10Z
- **Updated**: 2026-10-17T05:19:47Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/44
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Okay, so now I have downloaded and installed the latest **Pixel Board version v18.4.1-V4**, and there has been some improvements as the release note says, but still I have noticed some issues also with that. 

So first, let me tell the new changes and improvements and changes I have noticed.

1. The first improvement is actually on the auto-correction and glide typing. The typing experience has been improved, it's more fluid for the glide typing, and also the auto-correction works smoother than before.  But still there is some issues. I will talk about that in the issue section.

2. Like the release note says, they have removed the rate Gboard and also the help and feedback toggles from the settings.

3. Also, the word learning, the two-letter suggestions, and the vibrancy of the suggestion strip emojis has been optimised and now it's working better than before. .

4. Also, the spell checker name inside the device settings has been changed to PixelBoard spell checker. And also the spell checker has been improved.

5. The new scan text/camera OCR toolbar integration is working properly. The camera opens without any issues and automatically detects the text.

6. And the emoji palette V2 and frequent used emoji tabs is working fine. Like that toggle to switch between the frequently used emojis and recently used emojis toggle is working without any issues and it's a cool feature.

So now let's talk about the issues I have noticed on the V4.

**#Issue 1** : I have seen on the release note that there has been a new toggle implemented inside the toolbox named **quick insert** and **smart compose.** I have checked that, but it's not working. When we click on the quick insert toggle, the keyboard goes down completely from our screen, and a keyboard keeps stopping pop-up is showing by the Android system. I have attached the screenshot. ( The device which I am using for testing this is the CMF by Nothing Phone 2 Pro which runs on Android 16 based Nothing OS 4.1.)

![Screenshot_20261015-190328.png](https://github.com/user-attachments/assets/1e565561-45eb-402c-b98d-cc667e4d95e4)

![Screenshot_20261015-183946.png](https://github.com/user-attachments/assets/b39baa94-765e-4926-8f67-99480cfff613)

**#Issue 2** : Also, I have noticed that as mentioned in the release note, the screenshot and image floating suggestion banner is not working. I have checked too many times by taking so many screenshots and actually the keyboard is not showing the screenshots on the suggestion strip, so it's not working. But the screenshots are showing inside the clipboard feature. So the suggestion strip is still not showing the recently captured screenshots.

**# Issue 3**: As you mentioned in the release notes, the instant word learning and two-letter suggestions have been improved a lot, but still, it's not stable. Sometimes the keyboard is not learning the new words.

Also, the suggestions are not always showing correctly. When we type the first two letters, sometimes the keyboard will show the correct suggestion for the word which we are trying to type. But sometimes the keyboard will show the words which we don't even use.

So the new word learning and the word suggestions when we type the first two letters should be improved.

**Issue 4** : There is one other problem I have noticed. Actually this problem has been there since version 2. And still it exists on this version 4.

The issue is sometimes when we open any app and when that app opens the keyboard, the quick settings which we have added on the suggestion strip is not showing. The clipboard, the AI writing tools, and the scan text feature have been added to my quick settings on the suggestion strip which I have added. So when I open any app, for example, when I open WhatsApp and just try to start typing anything, when the keyboard just pops up, the toolbox on the suggestion strip will be completely blank. If I want to access the clipboard, I want to just click the toolbox menu button so it will show the complete toolbox menu. And when I back from the toolbox menu to the main keyboard, it will now show the quick settings shortcut on the suggestion strip.

So the quick settings shortcuts on the suggestion strip when the first pop up of the keyboard should be improved and fixed.

![Screenshot_20261015-194522.png](https://github.com/user-attachments/assets/3b1f6aa3-ffd2-486b-9435-f09753a4664a)

![Screenshot_20261015-190328.png](https://github.com/user-attachments/assets/059b07fb-7c73-4a81-9ff6-37736c573691)



**# Issue/Suggestion** : Actually, there is a toggle inside the toolbox named **rambler feedback**. Actually that toggle is not working, so I think it will be better if you remove that toggle from the toolbox so it will give a cleaner look.




I hope I have covered all the issues and talked about all the improvements. 


### Community Comments:

> **@Akshayykadam** (2026-10-15T19:23:21Z):
>
> Hi @Benestinlinson 
> 
> Thank you very much for the detailed testing, screenshots, and comprehensive feedback!
> 
> In this new release (**[v18.4.1-Stable-V5 / Patch v1.0.9](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V5)**), I have focused on and resolved **#Issue 1**:
> 
> - **AI Writing Tools / Quick Insert Crash Fixed**: I resolved an unhandled null exception during text span expansion when contextual text services or suggestion engines return empty spans on Android 14 and Android 16 devices. Quick Insert and AI writing tools will no longer force-close the keyboard.
> 
> ---
> 
> ### Other Reported Issues:
> The other points you raised (**#Issue 2** floating screenshot chips, **#Issue 3** word learning consistency, **#Issue 4** initial toolbar shortcut appearance, and removing the non-functional **Rambler feedback** toggle) are noted and actively being worked on. **These will be addressed in upcoming builds.**
> 
> ---
> 
> ### Download the Fixed Build:
> You can install this build directly over your current installation without uninstalling or losing any settings:
> - **Direct APK Download**: [**PixelBoard-18.4.1-V5.apk (127 MB)**](https://github.com/Akshayykadam/PixelBoard/releases/download/v18.4.1-Stable-V5/PixelBoard-18.4.1-V5.apk)
> - **Release Page**: [**v18.4.1-Stable-V5 Release Notes**](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V5)
> 
> Please test the Quick Insert feature on your device and let us know if the crash is gone!

> **@Benestinlinson** (2026-10-16T02:00:59Z):
>
> Ok thank you for addressing the issues I have raised and now let me install the stable V5. 


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
