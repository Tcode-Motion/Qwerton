# Issue #16: Rename GBoard Spell Checker to PixelBoard Spell Checker

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Compatibility issue`
- **Priority**: `Medium`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @edwaine
- **Created**: 2026-10-12T12:18:02Z
- **Updated**: 2026-10-15T12:41:10Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/16
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
As the title suggests, the spell checker needs to be renamed to avoid confusion, especially on devices with GBoard pre-installed.


### Community Comments:

> **@rakesh4637** (2026-10-12T15:11:54Z):
>
> I am saying Add the G Icon so we can search within the keyboard if possible
> 
> On Mon, Oct 12, 2026, 8:31 PM edwaine ***@***.***> wrote:
> 
> > *edwaine* created an issue (Akshayykadam/PixelBoard#16)
> > <https://github.com/Akshayykadam/PixelBoard/issues/16>
> >
> > As the title suggests, the spell checker needs to be renamed to avoid
> > confusion, especially on devices with GBoard pre-installed.
> >
> > —
> > Reply to this email directly, view it on GitHub
> > <https://github.com/Akshayykadam/PixelBoard/issues/16?email_source=notifications&email_token=AVPN4LCLHZLEAF6IW3TPLPT5TTW4PA5CNFSL4Z3JMQ5C6L3HNF2C22DVMIXUS43TOVSS6NJYGEZTKOBRHE2TRJTSMVQXG33OVJZXKYTTMNZGSYTFMSSWK5TFNZ2KYZTPN52GK4S7MNWGSY3L>,
> > or unsubscribe
> > <https://github.com/notifications/unsubscribe-auth/AVPN4LEYPMJDCZDVEMXUBS35TTW4PAVCNFSNUABGKJSXA33TNF2G64TZHMYTGNZTHEZDENBWGA5US43TOVSTWNJYGEZTKOBRHE2TRILWAI>
> > .
> > Triage notifications, keep track of coding agent tasks and review pull
> > requests on the go with GitHub Mobile for iOS
> > <https://github.com/notifications/mobile/ios/AVPN4LE6FZRH2FJMO2CDDLD5TTW4PA5CNFSL4Z3JMQ5C6L3HNF2C22DVMIXUS43TOVSS6NJYGEZTKOBRHE2TRJTSMVQXG33OVJZXKYTTMNZGSYTFMSSWK5TFNZ2KUZTPN52GK4S7NFXXG>
> > and Android
> > <https://github.com/notifications/mobile/android/AVPN4LBVUHDBGOS6FRGWQ3D5TTW4PA5CNFSL4Z3JMQ5C6L3HNF2C22DVMIXUS43TOVSS6NJYGEZTKOBRHE2TRJTSMVQXG33OVJZXKYTTMNZGSYTFMSSWK5TFNZ2K4ZTPN52GK4S7MFXGI4TPNFSA>.
> > Download it today!
> > You are receiving this because you are subscribed to this thread.Message
> > ID: ***@***.***>
> >

> **@Akshayykadam** (2026-10-14T15:03:42Z):
>
> Hi @edwaine,
> 
> Good catch! That definitely makes sense to prevent confusion when both original Gboard and PixelBoard are installed side-by-side. 
> 
> We will rename the spell checker service label to "PixelBoard Spell Checker" in the next update. Thanks for pointing it out!

> **@Akshayykadam** (2026-10-15T12:41:10Z):
>
> Hi @edwaine! 👋
> 
> This has been resolved in the latest [**PixelBoard v18.4.1-V4 (Patch Bundle v1.0.8)**](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V4) release! 
> 
> The spell checker service and its system settings label have been fully rebranded to **PixelBoard Spell Checker** across all system locales to prevent any confusion when installed alongside stock Gboard.
> 
> You can download the updated build here:
> - 📥 [**PixelBoard-18.4.1-V4.apk**](https://github.com/Akshayykadam/PixelBoard/releases/download/v18.4.1-Stable-V4/PixelBoard-18.4.1-V4.apk) (~127 MB)
> - 🏷️ [**Release Notes**](https://github.com/Akshayykadam/PixelBoard/releases/tag/v18.4.1-Stable-V4)
> 
> Closing this as completed. Thanks for reporting!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
