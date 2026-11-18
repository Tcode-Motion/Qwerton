# Issue #70: Old design in a pop-up

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Compatibility issue`
- **Priority**: `Medium`
- **Subsystem**: `General / Core`
- **Author**: @oliverswllms-ux
- **Created**: 2026-10-20T14:03:08Z
- **Updated**: 2026-10-25T15:18:09Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/70
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
<img width="1280" height="1152" alt="Image" src="https://github.com/user-attachments/assets/208cd2d5-ceca-4af4-8303-ae3455a35d85" />
<img width="1280" height="1189" alt="Image" src="https://github.com/user-attachments/assets/4bb9e70c-59e9-4809-b0d7-7a36fd7c9915" />


In the first screenshot, we see the Pixelboard keyboard, and in the second screenshot, we see the official Gboard keyboard with the pop-up as it should be.


### Community Comments:

> **@Benestinlinson** (2026-10-20T14:33:51Z):
>
> Can I know which version of the Pixel board are you using? 
> 
> I am using the Pixel board V7, which is the latest one, and I am getting the new pop-up. For add to dictionary. 

> **@Benestinlinson** (2026-10-20T14:35:06Z):
>
> Actually, I have also faced this issue, but after the update of V6, this old pop-up has been updated with the new latest UI. 
> 
> Can you please try by clearing the Pixelboard cache?

> **@oliverswllms-ux** (2026-10-20T14:36:01Z):
>
> I normally have the latest version (with rounded keycaps available), but I'll clear the cache. 

> **@Benestinlinson** (2026-10-20T14:37:15Z):
>
> Check if it's the v7 update 😊
> 
> https://release-assets.githubusercontent.com/github-production-release-asset/1373922460/145a5b25-d723-47a6-a233-863e9c729ff5?sp=r&sv=2018-11-09&sr=b&spr=https&se=2026-10-20T15%3A38%3A27Z&rscd=attachment%3B+filename%3DPixelBoard-18.4.1-V7.apk&rsct=application%2Fvnd.android.package-archive&skoid=96c2d410-5711-43a1-aedd-ab1947aa7ab0&sktid=398a6654-997b-47e9-b12b-9515b896b4de&skt=2026-10-20T14%3A37%3A41Z&ske=2026-10-20T15%3A38%3A27Z&sks=b&skv=2018-11-09&sig=huWT8U%2FTZYtDWDFyC6uB4pXP7UZh1OPuwQTw5qpZGX8%3D&jwt=eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJnaXRodWIuY29tIiwiYXVkIjoicmVsZWFzZS1hc3NldHMuZ2l0aHVidXNlcmNvbnRlbnQuY29tIiwia2V5Ijoia2V5MSIsImV4cCI6MTc5MjUxMDY2MSwibmJmIjoxNzkyNTA3MDYxLCJwYXRoIjoicmVsZWFzZWFzc2V0cHJvZHVjdGlvbi5ibG9iLmNvcmUud2luZG93cy5uZXQifQ.4GWEXUvS1FXWymCcnExLUbvbo7wEPsmpYIrSAdFnDh0&response-content-disposition=attachment%3B%20filename%3DPixelBoard-18.4.1-V7.apk&response-content-type=application%2Fvnd.android.package-archive

> **@oliverswllms-ux** (2026-10-20T14:39:11Z):
>
> J'ai toujours le soucis après le vidage du cache,  et j'ai la dernière version 😔
> 
> <img width="1280" height="1020" alt="Image" src="https://github.com/user-attachments/assets/7f16d9a9-964f-43a7-962c-d91a378bc73e" />

> **@Benestinlinson** (2026-10-20T15:19:23Z):
>
> On your device settings, check and ensure that the spell checker is set to Pixel board spell checker, and wait for some days. It will be automatically updated to the latest UI.

> **@oliverswllms-ux** (2026-10-20T15:27:23Z):
>
> Mais de plus j'ai remarqué l'impossibilité de désactiver les nombres en arrière plans des touches du haut donc cela fait que les lettres du haut ne sont pas centrés si nous avons un clavier avec une hauteur faible. D'ailleurs j'ai effectué t'es instructions et cela a marché directement, merci.

> **@Benestinlinson** (2026-10-20T15:29:28Z):
>
> Can you please describe the issue by attaching a screenshot? Also please describe the issue in English if you can. 😅

> **@Benestinlinson** (2026-10-20T15:32:13Z):
>
> I am using an CMF Phone 2 Pro ( Android 16 )and also an Vivo Y33s ( Android 13 ), On both these devices there is no issues and also the add to dictionary UI is also updated with the latest one,
> 
> Can you please tell me the your device model and your operating system?

> **@oliverswllms-ux** (2026-10-20T15:37:40Z):
>
> > 8\. Pourriez-vous décrire le problème en joignant une capture d'écran ? Si possible, merci de le décrire en anglais. 😅
> 
> <img width="1280" height="2856" alt="Image" src="https://github.com/user-attachments/assets/97e4c8f8-b01c-4d94-a0a6-8b2308da10ac" />
> 
> 
> You can see that on the 10 keys in the top row, they are not centered because there are small numbers above them, but it's not a major problem, it's just aesthetic. However, on the official keyboard, we can already disable these numbers.But since we can't make the keys rounded on Gboard, this doesn't affect the centering of the letters.

> **@oliverswllms-ux** (2026-10-20T15:41:06Z):
>
> > 9\. J'utilise un CMF Phone 2 Pro (Android 16) et un Vivo Y33s (Android 13). Sur ces deux appareils, il n'y a aucun problème et l'interface utilisateur d'ajout au dictionnaire est également à jour.
> >     Pourriez-vous me communiquer le modèle de votre appareil et votre système d'exploitation ?
> 
> My problem with adding to the dictionary is fixed; I have the normal interface. But regarding the numbers shifting the letters, that's a problem due to the rounded design and the impossibility of Delete this row of numbers. I have a Pixel 10 Pro with the latest version of Android 17. And are you receiving my comments in English?

> **@Benestinlinson** (2026-10-20T15:53:27Z):
>
> Okay, now I understand what you are trying to say, But actually I don't feel that it is not centred or as an issue, However the only way to disable that numbers inside that keys is by turning on the **Number Row**, But it will add extra keys on top of the keyboard.
> 
> ![Screenshot_20261020-212005.png](https://github.com/user-attachments/assets/2aeca4cd-6a6d-40e0-9104-423975f75ee8)
> 
> ![Screenshot_20261020-212111.png](https://github.com/user-attachments/assets/d1f89a5f-a2aa-4ce5-acff-8ef0f99f24cd)
> 
> 
> 
> 
> 
> Edit - Actually the numbers is centred. You can check that by minimising the keyboard size to its minimum and check it.
> 
> ![Screenshot_20261020-212536.png](https://github.com/user-attachments/assets/1ac2ad56-ed32-4e41-bd02-51eb1820f47e)
> 

> **@Benestinlinson** (2026-10-20T15:58:04Z):
>
> > > 9\. J'utilise un CMF Phone 2 Pro (Android 16) et un Vivo Y33s (Android 13). Sur ces deux appareils, il n'y a aucun problème et l'interface utilisateur d'ajout au dictionnaire est également à jour.
> > >     Pourriez-vous me communiquer le modèle de votre appareil et votre système d'exploitation ?
> > 
> > My problem with adding to the dictionary is fixed; I have the normal interface. But regarding the numbers shifting the letters, that's a problem due to the rounded design and the impossibility of Delete this row of numbers. I have a Pixel 10 Pro with the latest version of Android 17. And are you receiving my comments in English?
> 
> 
> Okay. Thank you for clarifying that. Yes, I am receiving your comments in English now.

> **@oliverswllms-ux** (2026-10-20T15:59:23Z):
>
> Yes, I see; I’ve slightly increased the height of the keys to find a middle ground.

> **@Benestinlinson** (2026-10-20T16:01:26Z):
>
> Oohhh okeyyy 😅🙌🏼


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
