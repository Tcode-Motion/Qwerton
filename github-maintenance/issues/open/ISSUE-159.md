# Issue #159: PixelBoard 1.3.4 fails to install on Galaxy Note 10+ / Android 12 (API 31) — release notes say API 31, APK requires API 32

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Extended Clipboard`
- **Author**: @AnthonyZc02
- **Created**: 2026-11-11T16:45:44Z
- **Updated**: 2026-11-16T06:47:00Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/159
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi, PixelBoard 1.3.4 fails to install on my Samsung Galaxy Note 10+ running Android 12 (API 31), One UI 4.1, arm64-v8a.

The installer says the SDK is too low / the app requires a higher SDK.

The 1.3.4 release notes say Minimum Android Version is Android 12 (API 31) or higher, so the phone should meet the requirement. But I inspected the 1.3.4 APK with external apps/tools and its minSdk is 32 (Android 12L), targetSdk 37, version 18.6.3.1002251336-release-arm64-v8a.

So the documented requirement (API 31) and the actual APK requirement (API 32) do not match, and an API 31 device is blocked by one level.

Could you please either lower minSdk to 31 as documented, or update the release notes to API 32? PixelBoard 1.3.3 (minSdk 29) installs fine on the same phone.

Thanks.


### Community Comments:

> **@AndersonARS** (2026-11-16T00:01:17Z):
>
> Here it's the same thing on the Motorola Moto G100. The developer uses an APK compatible with Android 10 for a while, then one compatible with Android 12. And they don't know what to do. They don't maintain a standard. Furthermore, there's no version for the ARM32 system. 

> **@AndersonARS** (2026-11-16T06:46:59Z):
>
> > Olá, o PixelBoard 1.3.4 não instala no meu Samsung Galaxy Note 10+ com Android 12 (API 31), One UI 4.1, arm64-v8a.
> > 
> > O instalador informa que o SDK é muito antigo / o aplicativo requer um SDK mais recente.
> > 
> > As notas de lançamento da versão 1.3.4 indicam que a versão mínima do Android é o Android 12 (API 31) ou superior, portanto o telefone deve atender a esse requisito. No entanto, ao inspecionar o APK da versão 1.3.4 com aplicativos/ferramentas externas, constatei que seu minSdk é 32 (Android 12L), targetSdk 37 e versão 18.6.3.1002251336-release-arm64-v8a.
> > 
> > Assim, o requisito documentado (API 31) e o requisito real do APK (API 32) não correspondem, e um dispositivo com API 31 é bloqueado em um nível.
> > 
> > Poderia, por favor, reduzir o minSdk para 31, conforme documentado, ou atualizar as notas de lançamento para a API 32? O PixelBoard 1.3.3 (minSdk 29) instala sem problemas no mesmo telefone.
> > 
> > Obrigado
> 
> I'll give you a tip on how to solve this: download the apktool M app. It's an APK editor. Edit the PixelBord APK using the quick edit option and change the minimum SDK to Android 12 only. Save and install. I believe it won't give any errors, since the Android 12.1 SDK, which is Android 12L, and Android 12 are identical. The only difference is that one is for large screens (tablets) and the other is for cell phones.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
