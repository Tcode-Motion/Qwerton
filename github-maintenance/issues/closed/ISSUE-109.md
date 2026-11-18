# Issue #109: ​[Bug/Issue] UI Glitches and Missing Text Editing/Grammar Suggestions in v1.3.2

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @greylife7
- **Created**: 2026-10-27T08:55:11Z
- **Updated**: 2026-10-31T07:30:32Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/109
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Hi developer,

​I am currently experiencing a few issues while using version 1.3.2 of the keyboard on ReVanced/custom builds:

1. ​UI Glitches: While typing, I frequently encounter visual glitches in the keyboard layout, and the glitches tend to persist on the screen.
2.  Missing Suggestions & Text Editing Options: In the current version (v1.3.2), predictive text suggestions and inline grammar/text editing suggestions do not show up properly. For example, when typing phrases like "He have it", the automatic text editing or correction feature does not appear by default.
3. ​Comparison with Previous/Alternative Versions: In previous or alternative GBoard mod builds, the text editing and grammar suggestion shortcuts (as highlighted in my screenshots) used to appear automatically and very conveniently near the suggestion bar. However, in v1.3.2, these options are literally missing unless I manually dig deep into intermediate/overflow menus.

<img width="1216" height="1196" alt="Image" src="https://github.com/user-attachments/assets/8a2ff85e-81f0-4226-b13d-ffa1477e613d" />
<img width="1216" height="1229" alt="Image" src="https://github.com/user-attachments/assets/a5e8d10c-647d-459c-8a4f-597b46a72be0" />
<img width="1216" height="1198" alt="Image" src="https://github.com/user-attachments/assets/63322cc1-ff58-4795-8b8a-465c2d7e4579" />
<img width="1216" height="1198" alt="Image" src="https://github.com/user-attachments/assets/8aa92935-c8f2-4730-b1b3-997942863522" />
<img width="1216" height="1215" alt="Image" src="https://github.com/user-attachments/assets/4549715b-28b6-4008-974f-81255925e134" />

​Could you please look into these issues and check why the suggestion bar behavior and UI glitches are occurring in this version?

​Thanks for your hard work and continuous support!


### Community Comments:

> **@Akshayykadam** (2026-10-27T14:29:23Z):
>
> Thank you for reporting this issue. I will investigate the UI glitches and the missing suggestion bar features in v1.3.2. Thanks for the feedback!

> **@greylife7** (2026-10-27T17:37:57Z):
>
> Yeah, i love your mod, kindly fix this asap as its hard to use it at the moment, again someone added this following feature on their version of gboard!
> 
> I would love to see you added on your build.
> 
> [Screenshot_20261027_233538.jpg](https://github.com/user-attachments/assets/42c6db6e-17d9-49af-9c20-01723aff8951)
> 
> 
> 

> **@Akshayykadam** (2026-10-28T05:46:29Z):
>
> Hi @greylife7,
> 
> Thanks for reporting this! Both issues have been addressed in **PixelBoard v1.3.3**:
> 
> - **Stuck Gradient Bar & Missing Suggestions**: The persistent glowing bar is actually an upstream bug in stock Gboard itself when Rambler voice dictation is active. Because the bar stayed stuck, it was also blocking your next-word suggestions. We patched this (`enable_hide_rambler_al_idling_state`) so the bar hides cleanly when idle, fully restoring your word suggestions.
> - **Missing "Fix it" Button & Grammar Checks**: Restored the inline spellchecker chips and cooperative helper flags. The blue **"Fix it"** button and grammar suggestions (e.g., *"He have it"* → *"He has it"*) now appear automatically above your keyboard across all apps.
> 
> You can grab the update from the **[v1.3.3 Release](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.3)**. Please let us know if it works well for you!

> **@greylife7** (2026-10-28T16:37:31Z):
>
> Hi @Akshayykadam,
> Thank you for the update in v1.3.3! The other fixes are working well, but I noticed a couple of things still need attention:
> 
> 1. Persistent Gradient Bar Glitch: Even after updating to v1.3.3, the glowing/colorful Rambler voice dictation gradient bar still gets stuck and stays visible on the screen sometimes (as shown in my screenshot). It hasn't been fully resolved yet.
> 
> 2. Feature Request (Simple Calculator): Since your build is much more stable, would it be possible to add the "Simple Calculator" feature? Another developer (jasonwu1994) has this feature in their GBoard mod (as shown in the 2nd screenshot), which is very handy for typing arithmetic expressions directly in text fields. Adding this would make your version absolute perfection!
> 
> Could you please look into the lingering gradient bar glitch and consider implementing the Simple Calculator feature?
> 
> <img width="1216" height="1199" alt="Image" src="https://github.com/user-attachments/assets/aa5ca515-f2bd-4e9e-8f22-ff4117194dda" />
> 
> <img width="1216" height="2640" alt="Image" src="https://github.com/user-attachments/assets/3c3d4bd6-81c4-47c2-b0f7-aeda7d6effd8" />
> 
> Thanks again for your continuous support and great work!

> **@Giorgio800** (2026-10-31T07:29:46Z):
>
> Even though I updated to the latest version, I still don't see Fix it button and grammar checks. In general, even the next word suggestions are often irrelevant when I use mainly Italian Language. I use the Italian and English keyboard. 
> 
> <img width="1267" height="1365" alt="Image" src="https://github.com/user-attachments/assets/e42c383f-09ba-413d-8f98-3225c3301baa" />


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
