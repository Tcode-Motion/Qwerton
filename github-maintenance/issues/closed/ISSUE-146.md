# Issue #146: Screen rotate

- **Status**: `CLOSED` (ALREADY FIXED)
- **Category**: `Already fixed`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @lirantech
- **Created**: 2026-11-08T13:57:52Z
- **Updated**: 2026-11-14T15:34:16Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/146
- **Baseline Fix Note**: Rotation grace period state machine

---

## Description
While dictating screen rotating stop Rambler



### Community Comments:

> **@Anny0nn** (2026-11-13T17:52:11Z):
>
> +1 on this one

> **@Anny0nn** (2026-11-13T20:21:38Z):
>
> Found the cause and opened a fix in #165.
> 
> When the screen rotates, Gboard rebuilds the keyboard. That briefly turns Rambler off and on again, about 80 ms apart. Gboard has a short grace period for exactly this gap, but PixelBoard sets it to 0 (since 1.3.2) so that closing the keyboard stops Rambler instantly. With a grace period of 0, every rotation ends the recording.
> 
> The fix brings the grace period back only right after a rotation, so dictation keeps going and closing the keyboard still stops it instantly. Tested on a Galaxy Z Fold with Gboard 18.6.3: four rotations in one session, no interruptions.

> **@AnhDuck** (2026-11-14T09:23:12Z):
>
> > Found the cause and opened a fix in #165.
> > 
> > When the screen rotates, Gboard rebuilds the keyboard. That briefly turns Rambler off and on again, about 80 ms apart. Gboard has a short grace period for exactly this gap, but PixelBoard sets it to 0 (since 1.3.2) so that closing the keyboard stops Rambler instantly. With a grace period of 0, every rotation ends the recording.
> > 
> > The fix brings the grace period back only right after a rotation, so dictation keeps going and closing the keyboard still stops it instantly. Tested on a Galaxy Z Fold with Gboard 18.6.3: four rotations in one session, no interruptions.
> > 
> 
> Nice! I've encountered this bug a few times before, it's very annoying. Hope this gets merged in the next release!

> **@lirantech** (2026-11-14T14:46:46Z):
>
> Hi,
> 
> Thank you for the update. I would like to report two additional bugs from
> the latest release:
> 
> 1.  Using the Rambler voice to edit text produces corrupted characters and
> duplicates the original text, causing the feature to fail.
> 2.  In the Voice Typing settings, after selecting "Standard," the option to
> switch back to "Rambler" is missing. The only workaround to restore it is
> deleting the app data or reinstalling the app.
> 
> Thanks,
> Liran Arad
> 
> 
> On Sat, Nov 14, 2026 at 4:23 AM Bill Nguyen ***@***.***>
> wrote:
> 
> > *AnhDuck* left a comment (Akshayykadam/PixelBoard#146)
> > <https://github.com/Akshayykadam/PixelBoard/issues/146#issuecomment-6875156154>
> >
> > Found the cause and opened a fix in #165
> > <https://github.com/Akshayykadam/PixelBoard/pull/165>.
> >
> > When the screen rotates, Gboard rebuilds the keyboard. That briefly turns
> > Rambler off and on again, about 80 ms apart. Gboard has a short grace
> > period for exactly this gap, but PixelBoard sets it to 0 (since 1.3.2) so
> > that closing the keyboard stops Rambler instantly. With a grace period of
> > 0, every rotation ends the recording.
> >
> > The fix brings the grace period back only right after a rotation, so
> > dictation keeps going and closing the keyboard still stops it instantly.
> > Tested on a Galaxy Z Fold with Gboard 18.6.3: four rotations in one
> > session, no interruptions.
> >
> > Nice! I've encountered this bug a few times before, it's very annoying.
> > Hope this gets merged in the next release!
> >
> > —
> > Reply to this email directly, view it on GitHub
> > <https://github.com/Akshayykadam/PixelBoard/issues/146?email_source=notifications&email_token=CUNRP37RL6YRZKNTFIF7QUD5ZAQBNA5CNFSNUABFM5UWIORPF5TWS5BNNB2WEL2JONZXKZKDN5WW2ZLOOQXTMOBXGUYTKNRRGU2KM4TFMFZW63VGMF2XI2DPOKSWK5TFNZ2KYZTPN52GK4S7MNWGSY3L#issuecomment-6875156154>,
> > or unsubscribe
> > <https://github.com/notifications/unsubscribe-auth/CUNRP3YQB4GNZL4DKCIZOH35ZAQBNAVCNFSNUABGKJSXA33TNF2G64TZHMYTGNZTHEZDENBWGA5US43TOVSTWNRSG4YTMNRUGQ2TJILWAI>
> > .
> > Triage notifications, keep track of coding agent tasks and review pull
> > requests on the go with GitHub Mobile for iOS
> > <https://github.com/notifications/mobile/ios/CUNRP327U5XNIZRI3Z5OYIT5ZAQBNA5CNFSNUABFM5UWIORPF5TWS5BNNB2WEL2JONZXKZKDN5WW2ZLOOQXTMOBXGUYTKNRRGU2KM4TFMFZW63VGMF2XI2DPOKSWK5TFNZ2KUZTPN52GK4S7NFXXG>
> > and Android
> > <https://github.com/notifications/mobile/android/CUNRP37HZOPEEWZW6AHBRR35ZAQBNA5CNFSNUABFM5UWIORPF5TWS5BNNB2WEL2JONZXKZKDN5WW2ZLOOQXTMOBXGUYTKNRRGU2KM4TFMFZW63VGMF2XI2DPOKSWK5TFNZ2K4ZTPN52GK4S7MFXGI4TPNFSA>.
> > Download it today!
> > You are receiving this because you authored the thread.Message ID:
> > ***@***.***>
> >

> **@lirantech** (2026-11-14T14:55:41Z):
>
> I forgot to mention that restarting doesn’t restore the tool. Thank you
> again.
> 
> On Sat, Nov 14, 2026 at 9:46 AM Liran Arad ***@***.***> wrote:
> 
> > Hi,
> >
> > Thank you for the update. I would like to report two additional bugs from
> > the latest release:
> >
> > 1.  Using the Rambler voice to edit text produces corrupted characters and
> > duplicates the original text, causing the feature to fail.
> > 2.  In the Voice Typing settings, after selecting "Standard," the option
> > to switch back to "Rambler" is missing. The only workaround to restore it
> > is deleting the app data or reinstalling the app.
> >
> > Thanks,
> > Liran Arad
> >
> >
> > On Sat, Nov 14, 2026 at 4:23 AM Bill Nguyen ***@***.***>
> > wrote:
> >
> >> *AnhDuck* left a comment (Akshayykadam/PixelBoard#146)
> >> <https://github.com/Akshayykadam/PixelBoard/issues/146#issuecomment-6875156154>
> >>
> >> Found the cause and opened a fix in #165
> >> <https://github.com/Akshayykadam/PixelBoard/pull/165>.
> >>
> >> When the screen rotates, Gboard rebuilds the keyboard. That briefly turns
> >> Rambler off and on again, about 80 ms apart. Gboard has a short grace
> >> period for exactly this gap, but PixelBoard sets it to 0 (since 1.3.2) so
> >> that closing the keyboard stops Rambler instantly. With a grace period of
> >> 0, every rotation ends the recording.
> >>
> >> The fix brings the grace period back only right after a rotation, so
> >> dictation keeps going and closing the keyboard still stops it instantly.
> >> Tested on a Galaxy Z Fold with Gboard 18.6.3: four rotations in one
> >> session, no interruptions.
> >>
> >> Nice! I've encountered this bug a few times before, it's very annoying.
> >> Hope this gets merged in the next release!
> >>
> >> —
> >> Reply to this email directly, view it on GitHub
> >> <https://github.com/Akshayykadam/PixelBoard/issues/146?email_source=notifications&email_token=CUNRP37RL6YRZKNTFIF7QUD5ZAQBNA5CNFSNUABFM5UWIORPF5TWS5BNNB2WEL2JONZXKZKDN5WW2ZLOOQXTMOBXGUYTKNRRGU2KM4TFMFZW63VGMF2XI2DPOKSWK5TFNZ2KYZTPN52GK4S7MNWGSY3L#issuecomment-6875156154>,
> >> or unsubscribe
> >> <https://github.com/notifications/unsubscribe-auth/CUNRP3YQB4GNZL4DKCIZOH35ZAQBNAVCNFSNUABGKJSXA33TNF2G64TZHMYTGNZTHEZDENBWGA5US43TOVSTWNRSG4YTMNRUGQ2TJILWAI>
> >> .
> >> Triage notifications, keep track of coding agent tasks and review pull
> >> requests on the go with GitHub Mobile for iOS
> >> <https://github.com/notifications/mobile/ios/CUNRP327U5XNIZRI3Z5OYIT5ZAQBNA5CNFSNUABFM5UWIORPF5TWS5BNNB2WEL2JONZXKZKDN5WW2ZLOOQXTMOBXGUYTKNRRGU2KM4TFMFZW63VGMF2XI2DPOKSWK5TFNZ2KUZTPN52GK4S7NFXXG>
> >> and Android
> >> <https://github.com/notifications/mobile/android/CUNRP37HZOPEEWZW6AHBRR35ZAQBNA5CNFSNUABFM5UWIORPF5TWS5BNNB2WEL2JONZXKZKDN5WW2ZLOOQXTMOBXGUYTKNRRGU2KM4TFMFZW63VGMF2XI2DPOKSWK5TFNZ2K4ZTPN52GK4S7MFXGI4TPNFSA>.
> >> Download it today!
> >> You are receiving this because you authored the thread.Message ID:
> >> ***@***.***>
> >>
> >


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
