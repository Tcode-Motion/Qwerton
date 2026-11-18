# Issue #126: Feature request: Frosted glass theme as gboardwu patch

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Styling & Keycaps`
- **Author**: @Pedroassuncao
- **Created**: 2026-11-01T00:25:35Z
- **Updated**: 2026-11-10T05:21:11Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/126
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Seems this feature of gboardWU is getting popular and it's a cool personalization of the keyboard ...
Maybe you can integrate that into this project.


### Community Comments:

> **@amyrjwhr63-arch** (2026-11-01T01:27:10Z):
>
> Hello. Regarding screen readers, such as TalkBack or Jieshuo Plus, the only issue is typing manually on the keyboard.
> 
> When a blind person uses a screen reader on the keyboard, there are many... 

> **@Akshayykadam** (2026-11-10T05:21:11Z):
>
> Hi @Pedroassuncao  & @amyrjwhr63-arch ,
> 
> Thank you for the suggestion and for taking the time to share this feature request!
> 
> While it's an interesting idea, I unfortunately won't be able to implement this. PixelBoard closely tracks upstream Google Gboard releases, and each new update from Google changes internal class obfuscation, bytecode structures, and resource IDs.
> 
> Maintaining this kind of feature across every incremental Gboard release would introduce significant maintenance overhead and increase the chance of regressions with each update. To keep the project stable and sustainable in the long run, I have to keep modifications focused strictly on core Pixel features (Rambler voice dictation, AI writing tools, clipboard enhancements, and essential UI polish).
> 
> I hope you understand, and thank you again for supporting PixelBoard!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
