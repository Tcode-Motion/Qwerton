# Issue #69: spell checker issue

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `Spellcheck & Suggestions`
- **Author**: @Benestinlinson
- **Created**: 2026-10-20T13:57:04Z
- **Updated**: 2026-10-24T06:10:31Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/69
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Actually, I have been noticing this from the V2 itself. But I have not reported it. I don't know if this is an issue with the spell checker or is this the way of working of the spell checker.

As we all know that the spell checker will show a underlined red colour on the misspelled word or new words we type with our keyboard.

But I don't know if this only happens with the Pixel keyboard. I have uninstalled the Google keyboard from my device completely, so now I am not able to check with the Google keyboard spell checker.

For the issue, suppose I am typing inside the WhatsApp and if I typed any words wrongly or misspelled, the spell checker will automatically show a red underline under the misspelled word.

But if I do the same on apps other than WhatsApp, like apps like Instagram or Google, even the GitHub or any of the other apps, it is not showing the red underline for the misspelled word. And also I have not checked this on Telegram as I don't use Telegram now.

So it feels like the spell checker is only working inside WhatsApp and not working on any other apps.

So while we use WhatsApp and suppose if we type a new word which the keyboard has not learnt, the spell checker will show an underlined red colour. So we can just tap on that specific underlined word and we can correct it and also we can add it to the dictionary. But if we are typing a new word or a misspelled word on any other apps other than WhatsApp, there is no option to add that word to dictionary, like the underlined spell checker option will not work there.

So @Akshayykadam , If it is an issue with the spell checker, please fix this as soon as possible in the upcoming update.

Looking forward to your reply.

Thanks,
Benestin



### Community Comments:

> **@akuhl** (2026-10-22T11:40:50Z):
>
> I have exactly the same isse.

> **@Benestinlinson** (2026-10-22T11:43:40Z):
>
> > I have exactly the same isse.
> 
> Yeah, so this is happening to everyone.

> **@Akshayykadam** (2026-10-24T06:08:42Z):
>
> Hi @Benestinlinson,
> 
> Thanks for reaching out!
> 
> This is actually normal Android behavior rather than a bug in PixelBoard or Gboard (stock Gboard behaves the exact same way).
> 
> **Why this happens:**
> 
> - The app controls the text field, not the keyboard: Individual apps decide whether to enable spell check.
> - WhatsApp keeps native spell-checking enabled on its message box, which is why you see the red underlines and dictionary prompt there.
> - Instagram, Google, and GitHub intentionally disable spell-checking (textNoSuggestions / search flags) on their input fields so search terms, usernames, hashtags, and code aren't constantly flagged in red. Keyboards cannot force red underlines when an app disables them.

> **@Benestinlinson** (2026-10-24T06:10:31Z):
>
> Ohh okey, thank you for the clarification. 


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
