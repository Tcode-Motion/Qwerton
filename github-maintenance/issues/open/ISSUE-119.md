# Issue #119: Feature request: collapsible voice-only pill, cleanup profiles, and a "Polish" command

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @armand-paz
- **Created**: 2026-10-30T02:05:18Z
- **Updated**: 2026-11-01T19:40:03Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/119
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Thanks for PixelBoard. It's the only way I've found to get Rambler on a non-Pixel phone, and it works well. Quick note: this is my first time posting on GitHub, so apologies if I've got the format or place wrong. I'd like to suggest three changes that would make it better than the Pixel original.

### 1. Collapsible voice-only pill
Stock Gboard lets you collapse the keyboard and leave a small floating voice-typing pill. It has a language picker, pause, and a mic toggle, and it can be moved around the screen. PixelBoard currently keeps the full keyboard up while Rambler is listening, with a Google Assistant-style visualization. Rambler can't stream text live because it has to process the speech first, so a keyboard taking up screen space during dictation is wasted space. A collapsed pill would fit that workflow. It could show a processing indicator, then insert the cleaned-up text.

### 2. Output profiles that adapt to the app
Wispr Flow does this well, and the pieces could be configured per app:
- **Tone:**
  - *Formal:* caps and full punctuation.
  - *Casual:* proper caps, lighter punctuation.
  - *Very casual:* lowercase, minimal punctuation, shorter.
- **Cleanup level:**
  - *None:* a verbatim transcript, mistakes included.
  - *Light:* removes filler words and fixes grammar.
  - *Medium:* edits for clarity and conciseness.
- **Per-app rules:** for example, formal for email, casual for WhatsApp, and auto for everything else.

### 3. "Polish it up" on selected text
When text is selected in the field, a contextual action (or command) would rewrite it using the active profile. Examples are polish, shorten, and make more formal or more casual.

Gboard and Wispr Flow each offer part of this, and Google's own Eloquent app on iOS covers similar ground. Since PixelBoard already goes beyond what Google ships for Android, these changes would make it a better dictation tool, not just a port. Happy to test builds or give feedback.


### Community Comments:

> **@AnhDuck** (2026-10-31T02:10:39Z):
>
> It sounds like you're using an older release of pixelboard. Because I added the voice pill / minimize toolbar back in the latest release. It doesn't have the same amount of features as the old speech to text, but it does the most important thing, which is hiding the keyboard so it doesn't take up so much space.
> 
> 
> 

> **@Szwich** (2026-11-01T19:40:03Z):
>
> > It sounds like you're using an older release of pixelboard. Because I added the voice pill / minimize toolbar back in the latest release. It doesn't have the same amount of features as the old speech to text, but it does the most important thing, which is hiding the keyboard so it doesn't take up so much space.
> > 
> > 
> > 
> > 
> 
> Could you add an option to turn the pill vertically as well? 


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
