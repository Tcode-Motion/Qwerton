# Issue #152: Error installing PixelBoard 1.3.4

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Extended Clipboard`
- **Author**: @DavyRetroGamer
- **Created**: 2026-11-10T13:48:10Z
- **Updated**: 2026-11-16T15:10:23Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/152
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Guys, I can’t install the PixelBoard 1.3.4 update. The message “There was a problem parsing the package.” shows up. My phone is a Samsung A12 running Android 12, and 1.3.3 installed on it without any problems.


### Community Comments:

> **@Akshayykadam** (2026-11-11T06:27:38Z):
>
> Thanks for reporting this issue. I will investigate it on my end to see what might be causing the parsing error.

> **@DavyRetroGamer** (2026-11-11T12:16:54Z):
>
> Thank you very much, my good man! :)

> **@AndersonARS** (2026-11-16T00:02:33Z):
>
> Here it's the same thing on the Motorola Moto G100. The developer uses an APK compatible with Android 10 for a while, then one compatible with Android 12L. And they don't know what to do. They don't maintain a standard. Furthermore, there's no version for the ARM32 system.

> **@AndersonARS** (2026-11-16T06:51:18Z):
>
> > Pessoal, não consigo instalar a atualização PixelBoard 1.3.4. Aparece a mensagem "Ocorreu um problema ao analisar o pacote". Meu celular é um Samsung A12 com Android 12, e a versão 1.3.3 foi instalada nele sem problemas.
> 
> I'll give you a tip on how to solve this: download the apktool M app. It's an APK editor. Edit the PixelBord APK using the quick edit option and change the minimum SDK to Android 12 only. Save and install. I believe it won't give any errors, since the Android 12.1 SDK, which is Android 12L, and Android 12 are identical. The only difference is that one is for large screens (tablets) and the other is for cell phones.
> 
> That's the problem. Your phone has Android 12 and the APK requires a minimum SDK of Android 12.1 (Android 12L). But simply editing the APK will solve it. 

> **@DavyRetroGamer** (2026-11-16T15:10:23Z):
>
> Thanks a lot for the tip, my friend!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
