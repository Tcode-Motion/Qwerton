# Issue #58: Writing tools do not work at all

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Documentation issue`
- **Priority**: `High`
- **Subsystem**: `AI Writing Tools`
- **Author**: @tonyberetini82
- **Created**: 2026-10-18T08:49:15Z
- **Updated**: 2026-10-28T11:16:07Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/58
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Ever since I installed this package, my writing tools stopped working, which I use all the time. This is super annoying.

Here is an example

<img width="1080" height="2404" alt="Image" src="https://github.com/user-attachments/assets/82e67e64-7ef6-4ed9-99d5-bd1365ca9a17" />


### Community Comments:

> **@username3024** (2026-10-20T11:33:45Z):
>
> I have the same issue. Funny enough, the professional or friendly ones sometimes do work, but proofread and rephrase block. I tried reinstalling and restarting, but no luck.
> Common issues are actually the Play Services being outdated, etc., but as I switch back to Gboard, things work perfectly. So it's really not a phone-based issue.

> **@Benestinlinson** (2026-10-20T13:59:03Z):
>
> I am also facing this issue sometimes. Additionally, if I try to use the AI writing tools by selecting too many sentences, it shows that I cannot use the tools right now. @Akshayykadam Please look into this issue.

> **@Streamer-3** (2026-10-21T09:16:24Z):
>
> For me, the AI writing tools keep disappearing. I have to go to advanced settings, disable, enable, and refresh to get it back.

> **@oliverswllms-ux** (2026-10-21T09:27:11Z):
>
> > Depuis que j'ai installé ce paquet, mes outils d'écriture, que j'utilise constamment, ne fonctionnent plus. C'est vraiment très embêtant.
> > 
> > Voici un exemple
> > 
> > <img alt="Image" width="899" height="2000" src="https://private-user-images.githubusercontent.com/163157983/677103416-82e67e64-7ef6-4ed9-99d5-bd1365ca9a17.png?jwt=eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJnaXRodWIuY29tIiwiYXVkIjoicmF3LmdpdGh1YnVzZXJjb250ZW50LmNvbSIsImtleSI6ImtleTUiLCJleHAiOjE3OTI1NzQ5NTAsIm5iZiI6MTc5MjU3NDY1MCwicGF0aCI6Ii8xNjMxNTc5ODMvNjc3MTAzNDE2LTgyZTY3ZTY0LTdlZjYtNGVkOS05OWQ1LWJkMTM2NWNhOWExNy5wbmc_WC1BbXotQWxnb3JpdGhtPUFXUzQtSE1BQy1TSEEyNTYmWC1BbXotQ3JlZGVudGlhbD1BS0lBVkNPRFlMU0E1M1BRSzRaQSUyRjIwMjYxMDIxJTJGdXMtZWFzdC0xJTJGczMlMkZhd3M0X3JlcXVlc3QmWC1BbXotRGF0ZT0yMDI2MTAyMVQwOTI0MTBaJlgtQW16LUV4cGlyZXM9MzAwJlgtQW16LVNpZ25hdHVyZT1hODBjYWZkNjUyMTlkNGU0ZTRhMWZkMzQ5YjYxYjJiMmY1MTkyYzQyYjU2MjJiODk4NzA2ZDNiODgwMGQ2ZmVmJlgtQW16LVNpZ25lZEhlYWRlcnM9aG9zdCZyZXNwb25zZS1jb250ZW50LXR5cGU9aW1hZ2UlMkZwbmcifQ.PeAialDnVdcV_amVJGq07fHRB6hP2tK-Ce9axF7SQaA">
> 
> Hi, it doesn't work on my Pixel 10 Pro either, However, when I enable AI processing via the Google server, it works. But if I set the AI ​​processing to run locally on the Pixel, it doesn't work and displays the same error.

> **@Akshayykadam** (2026-10-24T06:18:10Z):
>
> Hi everyone,
> 
> Thank you for the detailed feedback and troubleshooting in this thread!
> 
> This issue has been resolved in the latest releases (including **[v1.3.0](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.0)**). Here is why this happened and how to ensure writing tools work reliably:
> 
> ---
> 
> ### Why On-Device AICore Fails on PixelBoard
> Google’s system-level **AICore** framework on Pixel devices strictly checks the caller’s package signature against Google’s official signing keys. Because PixelBoard runs as a standalone side-by-side package (`com.akshaykadam.pixelboard`), system AICore denies on-device model binding when set to `PRIVATE_INFERENCE_AICORE`.
> 
> ---
> 
> ### Solution / Recommended Settings
> 
> 1. **Set Backend to `GBOARD_SERVER` (Google Cloud Inference):**
>    * Go to **PixelBoard Settings > ★ Advanced settings**.
>    * Under **Inference Backend Type**, select **`GBOARD_SERVER`** (this is now the default in v1.3.0).
>    * Server inference processes text via Google's official endpoints, bypassing the on-device AICore signature restrictions completely. All modes (Proofread, Rephrase, Professional, Casual, etc.) will work properly.
> 
> 2. **Text Selection Length (Token Limit):**
>    * As noted by @Benestinlinson, Google’s writing tools have an upstream token limit. If you select entire paragraphs or multiple long sentences at once, Gboard returns *"Cannot use writing tools right now"*. Select **1–3 sentences** at a time for optimal results.
> 
> 3. **If the Writing Tools Icon Disappears:**
>    * Go to **PixelBoard Settings > Corrections & suggestions > Writing tools**.
>    * Ensure **Show writing tools icon in suggestion strip while typing** is toggled **ON**.
>    * You can also always access Writing Tools directly from the **4-squares / arrow icon** (Tools Drawer) on the left side of the suggestion strip.
> 
> ---
> 
> Please update to **[PixelBoard v1.3.0](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.0)** and confirm your backend is set to `GBOARD_SERVER`. Let us know if you run into any further issues!

> **@Streamer-3** (2026-10-24T06:22:46Z):
>
> > Hi everyone,
> > 
> > Thank you for the detailed feedback and troubleshooting in this thread!
> > 
> > This issue has been resolved in the latest releases (including **[v1.3.0](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.0)**). Here is why this happened and how to ensure writing tools work reliably:
> > 
> > ### Why On-Device AICore Fails on PixelBoard
> > Google’s system-level **AICore** framework on Pixel devices strictly checks the caller’s package signature against Google’s official signing keys. Because PixelBoard runs as a standalone side-by-side package (`com.akshaykadam.pixelboard`), system AICore denies on-device model binding when set to `PRIVATE_INFERENCE_AICORE`.
> > 
> > ### Solution / Recommended Settings
> > 1. **Set Backend to `GBOARD_SERVER` (Google Cloud Inference):**
> >    
> >    * Go to **PixelBoard Settings > ★ Advanced settings**.
> >    * Under **Inference Backend Type**, select **`GBOARD_SERVER`** (this is now the default in v1.3.0).
> >    * Server inference processes text via Google's official endpoints, bypassing the on-device AICore signature restrictions completely. All modes (Proofread, Rephrase, Professional, Casual, etc.) will work properly.
> > 2. **Text Selection Length (Token Limit):**
> >    
> >    * As noted by [@Benestinlinson](https://github.com/Benestinlinson), Google’s writing tools have an upstream token limit. If you select entire paragraphs or multiple long sentences at once, Gboard returns _"Cannot use writing tools right now"_. Select **1–3 sentences** at a time for optimal results.
> > 3. **If the Writing Tools Icon Disappears:**
> >    
> >    * Go to **PixelBoard Settings > Corrections & suggestions > Writing tools**.
> >    * Ensure **Show writing tools icon in suggestion strip while typing** is toggled **ON**.
> >    * You can also always access Writing Tools directly from the **4-squares / arrow icon** (Tools Drawer) on the left side of the suggestion strip.
> > 
> > Please update to **[PixelBoard v1.3.0](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.0)** and confirm your backend is set to `GBOARD_SERVER`. Let us know if you run into any further issues!
> 
> Hello thanks. I will test. Although the setting is in advance suggestion to turn it on. Not is corrections and suggestions.

> **@amod19s** (2026-10-24T18:31:13Z):
>
> After updating to the latest version, writing tools option has been disappeared

> **@Benestinlinson** (2026-10-24T18:32:50Z):
>
> > After updating to the latest version, writing tools option has been disappeared
> 
> After updating to the latest version from my device, the recently used emojis and frequently used emoji switching toggle has been disappeared, but the AI writing tools toggle is still there and working properly

> **@amod19s** (2026-10-25T16:34:26Z):
>
> Hi Akshay,
> 
> Just wanted to give you a quick thought about the user interface. I use a screen reader to access the my phone., and I found a bit of an issue. 
> 
> On the "More Features" menu under Writing Tools, you have to manually scroll to find it. The problem is that it's actually on the right-hand side of the second screen, not where I'd expect it from the first screen (it's where a floating keyboard is). 
> 
> I've got a small suggestion: perhaps you could put the Writing Tool menu option on the first screen, just next to the Floating Keyboard and Editing tools. Then, you could move one of the other options from the first screen (maybe Floating Keyboard or another similar tool) to the second screen where Writing Tools and OCR reside. 
> 
> The main reason I say this is that some users might not know that other options exist on the second screen if they just scan for what they see on the first. I'm sure everyone's familiar with it, but sometimes having more options accessible in a more central location can be useful.
> 
> Hope you consider this!
> @

> **@Streamer-3** (2026-10-25T16:38:15Z):
>
> > 9\. Hi Akshay,
> >     Just wanted to give you a quick thought about the user interface. I use a screen reader to access the my phone., and I found a bit of an issue.
> >     On the "More Features" menu under Writing Tools, you have to manually scroll to find it. The problem is that it's actually on the right-hand side of the second screen, not where I'd expect it from the first screen (it's where a floating keyboard is).
> >     I've got a small suggestion: perhaps you could put the Writing Tool menu option on the first screen, just next to the Floating Keyboard and Editing tools. Then, you could move one of the other options from the first screen (maybe Floating Keyboard or another similar tool) to the second screen where Writing Tools and OCR reside.
> >     The main reason I say this is that some users might not know that other options exist on the second screen if they just scan for what they see on the first. I'm sure everyone's familiar with it, but sometimes having more options accessible in a more central location can be useful.
> >     Hope you consider this!
> >     @
> 
> Theres actually an edit button to move things around in that menu at right bottom corner. you can put stuff right on the suggestion bar too.
> 
> <img width="1200" height="2664" alt="Image" src="https://github.com/user-attachments/assets/6e9dee3f-e7f7-478f-a2c7-240e6868bb64" />


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
