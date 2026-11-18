# Issue #122: [BUG] The keyboard is blocking the input field

- **Status**: `CLOSED` (RESOLVED)
- **Category**: `Potential bug`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @Denosphere
- **Created**: 2026-10-31T07:26:15Z
- **Updated**: 2026-11-02T08:00:51Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/122
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Sometimes the keyboard obscures the input field even while typing. I noticed this behavior in the latest version of PixelBoard v1.3.3.

In this case, the text is entered normally, but you cannot see it because it is covered by the keyboard.

For example, this bug sometimes appears when you try to edit your comment on Instagram.


### Community Comments:

> **@AnhDuck** (2026-10-31T12:03:55Z):
>
> Interesting, I've experienced the same thing a few times, but only in the t3code app. Did you start seeing this only in the newest release? Or was it happening in older releases?

> **@Denosphere** (2026-10-31T12:41:02Z):
>
> > 1. Interesting, I've experienced the same thing a few times, but only in the t3code app. Did you start seeing this only in the newest release? Or was it happening in older releases?
> 
> It has only appeared recently, but I can't say exactly when. Possibly, it also occurred in the latest updates.
> 
> This problem always clearly occurs for me in Chrome on a specific internet forum website. And always when editing (not creating) my comment in the Instagram app in some posts.

> **@AnhDuck** (2026-11-01T02:24:21Z):
>
> > > 1. Interesting, I've experienced the same thing a few times, but only in the t3code app. Did you start seeing this only in the newest release? Or was it happening in older releases?
> > 
> > It has only appeared recently, but I can't say exactly when. Possibly, it also occurred in the latest updates.
> > 
> > This problem always clearly occurs for me in Chrome on a specific internet forum website. And always when editing (not creating) my comment in the Instagram app in some posts.
> 
> 
> Can you reproduce the bug reliably? It never happens on my tablet, and it only happens randomly for me on my phone (honestly it could be a bug with the app instead of the keyboard), and I can't reproduce it.

> **@Denosphere** (2026-11-01T04:01:51Z):
>
> > 3\. Can you reproduce the bug reliably?
> 
> Yes, I can reproduce the error 100%. In what format should I send the debug information?
> 
> Samsung Galaxy S23 Ultra
> Android 17

> **@AnhDuck** (2026-11-01T07:16:42Z):
>
> > > 3\. Can you reproduce the bug reliably?
> > 
> > Yes, I can reproduce the error 100%. In what format should I send the debug information?
> > 
> > Samsung Galaxy S23 Ultra
> > Android 17
> 
> A few things that would help:
> 
> 1. The forum link. Could you share the page (and what you tap) where it happens in Chrome? If I can reproduce it on my own phone, I can debug it myself and you won't need to send anything else.
> 
> 2. Two quick tests
> Switch to stock Gboard or Samsung Keyboard and repeat the exact same steps. Does the field still get covered?
> 
> If you can, install PixelBoard 1.3.2 and try again. Does it happen there too?
> 
> 3. A screen recording of it happening (the Samsung screen recorder is fine).

> **@Denosphere** (2026-11-02T07:59:08Z):
>
> > 2\. Switch to stock Gboard or Samsung Keyboard and repeat the exact same steps. Does the field still get covered?
> 
> The problem recurred on this site as well with stock Gboard and Samsung Keyboard.
> So the issue is not with PixelBoard.
> It seems to be some kind of system issue, possibly related to the new OneUI 9.0 Android 17.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
