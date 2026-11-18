# Issue #45: [Feature] Sign to text

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @DDOneApps
- **Created**: 2026-10-15T20:30:13Z
- **Updated**: 2026-10-17T13:21:35Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/45
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Please add the sign to text feature of the pixel 11 series:

<img width="1080" height="2424" alt="Image" src="https://github.com/user-attachments/assets/a9ac338c-2813-4b81-9a42-0269d9be07f9" />

Demo:


<img width="1080" height="2424" alt="Image" src="https://github.com/user-attachments/assets/39fd1b00-d495-4396-93dc-0d850add69ad" />


### Community Comments:

> **@Aurora3rs** (2026-10-15T21:36:37Z):
>
> Hi. Can you tell me what app is that in the first picture please? 

> **@DDOneApps** (2026-10-15T21:46:43Z):
>
> > 1. Hi. Can you tell me what app is that in the first picture please?
> 
> The app is called "GMS Flags 2.0", but it only works with root that's why I asked to add the feature here

> **@Aurora3rs** (2026-10-15T22:36:51Z):
>
> > > 1. Hi. Can you tell me what app is that in the first picture please?
> > 
> > The app is called "GMS Flags 2.0", but it only works with root that's why I asked to add the feature here
> 
> 
> Oh okay. Thanks. Seems like a nice app.

> **@Akshayykadam** (2026-10-16T13:30:08Z):
>
> Hi @DDOneApps ,
> 
> Thanks for opening this issue! I did an extensive reverse-engineering deep dive into Gboard (v18.4.1+) to see if I could enable **"Sign-to-Text"**, and the short answer is: **I can flip the switches locally, but Google has deliberately crippled it on their backend for non-Pixel 11 devices.**
> 
> Here is what's actually happening under the hood—and why this artificial segmentation is so frustrating:
> 
> ---
> 
> #### What I Found in the Gboard APK
> The entire feature is code-named **`Signboard`** (`com.google.android.apps.inputmethod.latin.signboard.SignboardExtension`), controlled by the flag `enable_signboard`.
> 
> The pipeline consists of:
> 1. **On-Device Tracking**: Uses `com.google.android.libraries.signlanguage.MediapipeRunner` to extract ~130 facial, hand, and upper-body skeletal landmarks from the front camera. The video frames are instantly discarded.
> 2. **Streaming to Cloud**: The lightweight geometric coordinate stream is transmitted over Google's standard S3 speech protocol (`S3Handler` / `SignLanguageClient`).
> 3. **Translation**: Google DeepMind's cloud SL2T (Sign-Language-to-Text) model translates the ASL landmarks into English text.
> 
> #### There is **zero technical justification** for locking this feature to the Pixel 11:
> * **MediaPipe is NOT heavy**: The on-device work is literally just MediaPipe pose estimation. Mid-range phones and older Tensor chips have been capable of running this effortlessly for years.
> * **The translation runs in the cloud**: Your phone isn't running a massive 10B parameter model locally. It is streaming tiny packets of numeric landmark coordinates over the network to Google's servers.
> * **Accessibility is NOT a luxury marketing perk**: For Deaf and hard-of-hearing individuals, real-time sign language input is an essential communication bridge. Gating an accessibility tool behind a brand-new $1,000+ flagship phone just to create an artificial selling point on a keynote slide is deeply frustrating.
> 
> #### The Hard Server-Side Wall
> Even though I can trivially force `enable_signboard = true` in PixelBoard to make the toolbar button and camera frame appear:
> 
> 1. **Google's S3 servers reject the connection**: Google enforces strict server-side device attestation (`signboard_auth_key`). If your device isn't verified as an authentic Pixel 11 on Google's backend, the cloud streaming session is immediately severed with authentication errors.
> 2. **Superpacks / Asset Gating**: Gboard tries to pull the MediaPipe landmark tracking models dynamically via Google Play Feature Delivery (`SignboardDownloadDialog`). Modded packages (`com.akshaykadam.pixelboard`) with non-Google signatures are blocked from downloading these assets from the Play Store.
> 
> 
> I would love to unlock this for everyone, but **it is hard-blocked on Google's servers**. No client-side bytecode patch or flag override I write can force Google's cloud to process sign language streams from un-whitelisted devices.
> 
> I am closing this as **`blocked-upstream`**. If Google ever does the right thing and opens up the SL2T cloud API to other Android devices or bundles an offline on-device model I will add it immediately!

> **@DDOneApps** (2026-10-17T10:43:03Z):
>
> > Hi [@DDOneApps](https://github.com/DDOneApps) ,
> > 
> > Thanks for opening this issue! I did an extensive reverse-engineering deep dive into Gboard (v18.4.1+) to see if I could enable **"Sign-to-Text"**, and the short answer is: **I can flip the switches locally, but Google has deliberately crippled it on their backend for non-Pixel 11 devices.**
> > 
> > Here is what's actually happening under the hood—and why this artificial segmentation is so frustrating:
> > 
> > #### What I Found in the Gboard APK
> > The entire feature is code-named **`Signboard`** (`com.google.android.apps.inputmethod.latin.signboard.SignboardExtension`), controlled by the flag `enable_signboard`.
> > 
> > The pipeline consists of:
> > 
> > 1. **On-Device Tracking**: Uses `com.google.android.libraries.signlanguage.MediapipeRunner` to extract ~130 facial, hand, and upper-body skeletal landmarks from the front camera. The video frames are instantly discarded.
> > 2. **Streaming to Cloud**: The lightweight geometric coordinate stream is transmitted over Google's standard S3 speech protocol (`S3Handler` / `SignLanguageClient`).
> > 3. **Translation**: Google DeepMind's cloud SL2T (Sign-Language-to-Text) model translates the ASL landmarks into English text.
> > 
> > #### There is **zero technical justification** for locking this feature to the Pixel 11:
> > * **MediaPipe is NOT heavy**: The on-device work is literally just MediaPipe pose estimation. Mid-range phones and older Tensor chips have been capable of running this effortlessly for years.
> > * **The translation runs in the cloud**: Your phone isn't running a massive 10B parameter model locally. It is streaming tiny packets of numeric landmark coordinates over the network to Google's servers.
> > * **Accessibility is NOT a luxury marketing perk**: For Deaf and hard-of-hearing individuals, real-time sign language input is an essential communication bridge. Gating an accessibility tool behind a brand-new $1,000+ flagship phone just to create an artificial selling point on a keynote slide is deeply frustrating.
> > 
> > #### The Hard Server-Side Wall
> > Even though I can trivially force `enable_signboard = true` in PixelBoard to make the toolbar button and camera frame appear:
> > 
> > 1. **Google's S3 servers reject the connection**: Google enforces strict server-side device attestation (`signboard_auth_key`). If your device isn't verified as an authentic Pixel 11 on Google's backend, the cloud streaming session is immediately severed with authentication errors.
> > 2. **Superpacks / Asset Gating**: Gboard tries to pull the MediaPipe landmark tracking models dynamically via Google Play Feature Delivery (`SignboardDownloadDialog`). Modded packages (`com.akshaykadam.pixelboard`) with non-Google signatures are blocked from downloading these assets from the Play Store.
> > 
> > I would love to unlock this for everyone, but **it is hard-blocked on Google's servers**. No client-side bytecode patch or flag override I write can force Google's cloud to process sign language streams from un-whitelisted devices.
> > 
> > I am closing this as **`blocked-upstream`**. If Google ever does the right thing and opens up the SL2T cloud API to other Android devices or bundles an offline on-device model I will add it immediately!
> 
> @Akshayykadam this is bullshit. It should work at least on older pixels. GMS flags 2.0 also just enables the flags and it works (on my pixel 9a). Maybe it won't work on all phones, but at least on older pixels

> **@DDOneApps** (2026-10-17T10:44:38Z):
>
> These flags have to be set to true:
> on_demand_feature_split
> enable_signboard
> signboard_prompt_manual_trigger

> **@Akshayykadam** (2026-10-17T13:19:28Z):
>
> @DDOneApps I tested enabling those exact flags (`on_demand_feature_split`, `enable_signboard`, `signboard_prompt_manual_trigger`), but it didn't work on my end.
> 
> The reason it works on your Pixel 9a with GMS Flags 2.0 is because you're applying them to the official Google-signed package (`com.google.android.inputmethod.latin`), so the Play Store actually delivers the `on_demand_feature_split` download. 
> 
> Because PixelBoard uses a renamed package (`com.akshaykadam.pixelboard`) so it can install without root, the Play Store won't serve the split APK download to it. 
> 
> Also You're more than welcome to fork the repo and test it out yourself .


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
