# Issue #87: Changes and improvements in New 18.5.3 V1

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `Critical`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @Benestinlinson
- **Created**: 2026-10-24T18:23:22Z
- **Updated**: 2026-10-25T06:48:48Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/87
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hey @Akshayykadam  now I have installed the latest update and these are the changes, improvements, and issues I have noticed on this latest update. 

First, let's talk about the improvements and changes.

**Improvement 1** 

The new extended clipboard history has been introduced. As mentioned in the release note, now we can set the clipboard history keeping upto 1 hour, 24 hours, 7 days, 30 days, or never (permanent). And the slider now has no glitches or delay or crashes. Everything has been fixed.

**Improvement 2**

Also, as mentioned in the release note, the base version of the Google Keyboard has been updated from **v18.4.1** to **v18.5.3** base version. 

**Improvement 3**

Actually to release no has not mentioned this, But The screenshot floating suggestion on the suggestion pill is now working. I have tested it so many times and now it is working properly,like when I take a screenshot and when I open the keyboard on WhatsApp or Instagram or any which support image insertion, the keyboard will show the floating screenshot suggestion. so at last the screenshot suggestion issue has been fixed.

![Screenshot_20261024-234828.png](https://github.com/user-attachments/assets/b8ea8e84-0598-4df6-8db8-44cd50e8e586)



**Improvement 4**

And also the release note mentions a battery drain resolution like fixed background (GoogleAsrservice) persistence to conserve battery. But in my usage, I didn't notice any battery drain from the side of the Pixel board even on the older versions, so I didn't notice any changes with the new update.

**Others**

**1** - Regarding the TalkBack and accessibility overhaul and Arabic localisation, I have not personally used the TalkBack and accessibility feature, so I don't know about that. And also about the Arabic localisation, personally I don't use Arabic language on my device, so I haven't tested it. I hope that others who use this features will test these and and sure everything is working. 

**2** - In the release note, it mentions that a new in-app updates checker has been implemented, which will allow the users to download updates directly from GitHub. And I have checked the whole Pixelboard app and I didn't see any option to check updates manually. So I don't know how the in-app update checker works, like I don't have any idea how the Pixelboard will notify users when a new update is available. So @Akshayykadam It will be very useful if you explain how the in-app update checker works as the Pixelboard doesn't have any dedicated manual checking option inside the app. And also as the Pixelboard doesn't require **notification permission**, so there is no possibility for sending notifications to users for updating the Pixelboard app. So it will be very useful if you explain how the in-app update checker works and how it will notify users when a new update is available, like will it show any pop-up while typing or any other ways.

**3** (**Critical issue**)

After this new update, the toggle for switching between the **frequently used emojis and the recently used emojis** has been completely **disappeared** from the emoji drawer. . And the main issue is, now it is set to frequently used emojis by default and there is no way to switch to recently used emojis, so it is a critical issue. 

![Screenshot_20261024-234959.png](https://github.com/user-attachments/assets/5925fb03-d38e-4c12-a1a8-a73f9d9b6485)

![Screenshot_20261024-234846.png](https://github.com/user-attachments/assets/d8fc015e-3005-4809-b9c6-b9b0f6b0fa8c)

![IMG-20261024-WA0004.jpg](https://github.com/user-attachments/assets/6385b416-9d60-4b13-9f65-520ca82fb63e)



So this should be fixed in the new update as soon as possible.

**Edit**

I forgot to mention one thing, that I have also noticed that the app icon has been changed with a new one. And the new one looks really cool.

![Screenshot_20261024-235928.png](https://github.com/user-attachments/assets/ff7e9efc-fc53-45c9-ada4-c451adbe671e)

So these are the changes, improvements, and issues I have noted in the latest update, and I hope the issues will be fixed in the next update.



### Community Comments:

> **@Akshayykadam** (2026-10-24T20:25:20Z):
>
> Hey @Benestinlinson,
> 
> Thanks a lot for testing the new update and sharing such detailed feedback! Glad to hear the extended clipboard history, slider, and floating screenshot suggestions are all working smoothly for you now. And glad you like the new icon! 
> 
> To answer your questions:
> 
> ### 1. In-App Update Checker
> * My bad on this one, I accidentally mentioned the update checker in the previous release notes before it was actually ready, so it wasn't in the build you installed! 
> * It has officially been added for the first time now in **v1.3.1**. 
> * Once you update to v1.3.1, you'll see a new option called **"PixelBoard Updates"** near the bottom of the **main Gboard Settings page** (where Preferences, Theme, etc. are listed).
> * From there, you can manually check for updates, view the changelog and file size, and download the APK directly inside the app without opening a browser.
> 
> ### 2. Emoji Drawer Issue 
> * In the new Gboard 18.5 base, Google completely removed the in-drawer toggle button to switch between recent and frequent emojis. Because the frequent flag was enabled by default on our end, it got locked into frequently used emojis with no way to change it.
> * **The fix:** I've reverted the default back to **Recently Used emojis**, and added a new toggle under **PixelBoard Settings → Features → Frequently used emojis**. If anyone wants frequent emojis instead, they can simply turn that on.
> 
> This fix is already implemented in the **v1.3.1** update. 
> 
> Thanks again for helping catch this and for all the testing!

> **@Benestinlinson** (2026-10-25T06:48:47Z):
>
> You are welcome and thank you for clarifying about the in-app updates and also about the emoji drawer issue. 


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
