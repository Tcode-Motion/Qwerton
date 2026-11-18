# Issue #56: Rambler Voice Typing sometimes stopped working

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @Denosphere
- **Created**: 2026-10-18T06:10:37Z
- **Updated**: 2026-10-28T11:20:57Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/56
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Rambler Voice Typing analyzes the current content of the text field when entering text, even if no text is selected. The result of inserting new text depends on the text that was typed earlier.

Because of this, strange glitches occur. For example, if I have some technical text typed in a Google Keep note, and I try to insert something a few lines below it using Rambler Voice Typing, it says: Can't support request.  
If I open a new empty Google Keep note, everything works perfectly.

It is possible that this is not a problem with your application, but a glitch or peculiarity of Rambler Voice Typing itself.


PixelBoard Stable Release v18.4.1-V7
Samsung Galaxy S23 Ultra  
Android 16

<img width="380" height="250" alt="Image" src="https://github.com/user-attachments/assets/f66d2ef0-ae33-4e62-8210-a2b6e6507e51" />


### Community Comments:

> **@Akshayykadam** (2026-10-28T11:20:57Z):
>
> Hi @Denosphere, Unlike traditional voice typing (which only converts microphone audio into text), Google's **Rambler** is an agentic, LLM-powered dictation model:
> 
> 1. **Surrounding Context Inspection**: When you tap the microphone, Rambler reads the text surrounding your cursor to provide smart formatting, contextual auto-punctuation, and self-correction.
> 2. **"Can't support request"**: If a document contains dense technical formatting, code, unusual characters, or long blocks of text, Google's backend model can hit token limits or safety/complexity thresholds, causing it to return *"Can't support request"*. This is why opening a clean, empty note works immediately.
> 
> ---
> 
> ### Recommendations
> 
> **Update to the latest release**:
>    - You are currently running `v18.4.1-V7`. We recommend updating to **[PixelBoard v1.3.3](https://github.com/Akshayykadam/PixelBoard/releases/tag/1.3.3)** (based on Gboard 18.5.3), which includes newer Gboard model definitions and stability fixes.
> 
> Thank you for the detailed and insightful report!


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
