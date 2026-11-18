# Issue #21: Add the G Icon if possible on keyboard

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @rakesh4637
- **Created**: 2026-10-12T15:56:09Z
- **Updated**: 2026-10-14T14:46:24Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/21
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Add the G Icon if possible on keyboard , so we can do Google search within the keyboard 
I attached a screenshot for reference 

<img width="1440" height="3168" alt="Image" src="https://github.com/user-attachments/assets/8912e10b-3edb-449e-a852-a3fcf54ef5fc" />


### Community Comments:

> **@Akshayykadam** (2026-10-14T14:46:24Z):
>
> Hi @rakesh4637,
> 
> Unfortunately, restoring the **"G" button / in-keyboard Google Search** is not possible.
> 
> ### Why this cannot be added:
> - **Deprecated by Google**: Google officially deprecated and removed the built-in Google Search feature from Gboard several years ago (around 2020).
> - **Backend & Code Removed**: In modern Gboard releases (including our v18.4.1 base), Google completely purged the search UI, card rendering engine, and backend search API integrations. The button on the left of the suggestion strip was replaced with the 4-squares widget menu (`>`).
> - **Cannot be re-enabled via flags**: Because the entire feature and its backend endpoints no longer exist in modern Gboard APKs, it cannot be turned on through flags or patches. Recreating an entire in-keyboard search engine and card renderer from scratch is outside the scope of PixelBoard.
> 
> For quick searching while typing, we recommend using Android's native system search tools such as **Circle to Search**, the Google app/widget, or Gemini / Google Assistant.
> 
> Closing this issue as the upstream feature has been discontinued by Google. Thank you.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
