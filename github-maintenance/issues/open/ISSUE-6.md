# Issue #6: PixelBoard 18.4.1 fails to install on Huawei Mate 40 Pro / Android 12 (API 31) — possible minSdk/build variant issue

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Coexistence & Packaging`
- **Author**: @stevenxusteven-tech
- **Created**: 2026-10-06T17:52:10Z
- **Updated**: 2026-11-16T06:32:18Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/6
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi, PixelBoard 18.4.1 fails to install on my Huawei Mate 40 Pro running HarmonyOS 4.2 / Android 12 (API 31).

The system installer says:
“An error occurred while parsing the package.”

APKMirror Installer gives a more specific message:
“This APKM is designed for newer version of Android than one installed on your device.”

The exact same APK installs and works normally on my Google Pixel, so the file itself is valid.

Could you please check whether PixelBoard 18.4.1 was built with a minSdk higher than API 31, possibly from a newer Gboard variant?

If so, could you provide an API 31-compatible build?

Thanks.


### Community Comments:

> **@Akshayykadam** (2026-10-07T04:23:11Z):
>
> Hi! Thanks for the detailed report.
> 
> Could you confirm whether the **standalone PixelBoard 18.4.1 APK** also fails to install, or is it only the APKM that gives this error?
> 
> Also, have you tried patching the older **Gboard 18.3.1** build using **PixelBoard Patch 1.0.5**? If so, does that install and work correctly on your Mate 40 Pro?
> 
> That will help me determine whether the issue is the Android API level requirement of 18.4.1 or something specific to the newer Gboard variant.

> **@stevenxusteven-tech** (2026-10-07T12:17:45Z):
>
> Thanks for the response.
> 
> I tested the standalone PixelBoard 18.4.1 APK as well, and unfortunately it also fails to install on my Huawei Mate 40 Pro running Android 12 (API 31). So the issue is not limited to the APKM version.
> 
> I also tried patching Gboard 18.3.1 and 18.4.1 with Morphe, but these older Gboard versions do not seem to include the latest AI features I want to use, such as Writing Tools v2 beta.
> 
> On my Google Pixel, everything works normally. I can install the standalone PixelBoard APK and patch Gboard without any problems.
> 
> So this seems to be a compatibility issue specific to the Huawei Mate 40 Pro / Android 12 environment.
> 
> If needed, I can provide more logs or test another build.

> **@Akshayykadam** (2026-10-09T04:30:10Z):
>
> Thanks for following up and testing this!
> 
> To be completely upfront and save you time: even if the APK installs, Writing Tools V2 is fundamentally not feasible on the Huawei Mate 40 Pro.
> 
> Here is the technical breakdown:
> 
> 1. Writing Tools V2 Hardware & Ecosystem Dependency
> Hardware Gating: In PixelBoard, Writing Tools V2 (the "Describe your edit" bar, suggested style chips, and Gemini Nano) is strictly hardware-gated to supported Google Tensor devices (Pixel 8 Pro and Pixel 9 series) via [GboardAiWritingToolsDeviceSupport.java](https://github.com/Akshayykadam/PixelBoard/blob/master/pixelboard-patches/extensions/extension/src/main/java/com/akshaykadam/pixelboard/extension/writingtools/GboardAiWritingToolsDeviceSupport.java). On non-Pixel hardware, these options are intentionally hidden to prevent crashes.
> Lack of Google AICore & GMS: The Mate 40 Pro (Kirin 9000) does not have Google's com.google.android.aicore system service required for on-device Gemini Nano. Furthermore, because the Mate 40 Pro lacks native Google Mobile Services (GMS), Gboard cannot authenticate or dispatch cloud inference RPC requests to Google's backend.
> This is why everything works out of the box on your Google Pixel it has both the native Google ecosystem and the necessary hardware support.
> 
> 2. Why the APK Fails to Install on Huawei Mate 40 Pro
> Huawei's EMUI / HarmonyOS package manager has unique restrictions that frequently block modified APKs:
> 
> Pure Mode / Enhanced Protection: HarmonyOS blocks sideloading apps that are not from Huawei AppGallery or have modified signatures. You can check if disabling Pure Mode in Settings > System & updates > Pure Mode helps.
> Signature Conflict: If an earlier patched build or debug build was installed, Android will reject it with INSTALL_FAILED_UPDATE_INCOMPATIBLE.
> If you still want to check the exact installation error, you can run:
> 
> bash
> adb install -r PixelBoard-18.4.1.apk
> This will print the exact failure flag (e.g., INSTALL_FAILED_INTERNAL_ERROR, INSTALL_PARSE_FAILED_NO_CERTIFICATES, etc.).

> **@AndersonARS** (2026-11-16T00:05:12Z):
>
> The error is because it uses an APK compatible with Android versions above 12. Version 12L is for tablets. The developer lacks standardization. One time a version is for Android 10, then another for 12L. 

> **@Akshayykadam** (2026-11-16T05:19:29Z):
>
> @AndersonARS Android 10 was released in **2019 nearly 7 years ago**. At some point, have to move forward instead of maintaining compatibility with every version of Android ever released.
> 
> I've deliberately decided to target **Android 12L (API 32)** because it supports regular smartphones too, not just tablets and foldables. It's a perfectly valid Android version.
> 
> And regarding your concern about standardization: this is an open-source project, and I've made the implementation and documentation publicly available.
> 
> But since you seem to have a much better understanding of Android compatibility and release management, here's an invitation: **fork the project, build a separate Android 10-compatible version, document it properly, and keep maintaining and updating it yourself.**
> 
> I'll genuinely appreciate the contribution.
> 
> It's always easier to criticize someone else's work than to actually build, document, release and maintain something yourself. 🙂

> **@AndersonARS** (2026-11-16T06:32:18Z):
>
> > [@AndersonARS](https://github.com/AndersonARS)O Android 10 foi lançado em **2019, quase 7 anos atrás** . Em algum momento, precisamos evoluir em vez de manter a compatibilidade com todas as versões do Android já lançadas.
> > 
> > Decidi usar **o Android 12L (API 32)** como alvo porque ele também é compatível com smartphones comuns, não apenas com tablets e dispositivos dobráveis. É uma versão perfeitamente válida do Android.
> > 
> > E quanto à sua preocupação com a padronização: este é um projeto de código aberto, e eu disponibilizei a implementação e a documentação publicamente.
> > 
> > Mas, já que você parece ter um entendimento muito melhor de compatibilidade com Android e gerenciamento de versões, aqui vai um convite: faça **um fork do projeto, crie uma versão separada compatível com Android 10, documente-a adequadamente e continue a mantê-la e atualizá-la você mesmo.**
> > 
> > Agradeço sinceramente a contribuição.
> > 
> > É sempre mais fácil criticar o trabalho de outra pessoa do que realmente construir, documentar, lançar e manter algo por conta própria. 🙂
> 
> Sorry if it sounded like criticism. But if you look, the latest version is for Android 12L. But the documentation says it's for Android 12. The second-to-last version is for Android 10. And so they have been released alternately. That's what I mean by the lack of standardization. If it's only going to be +10, then so be it. If it's only going to be +12L, so be it. But this causes confusion for those who are following your work. Do you understand? I hope you don't take this personally. 


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
