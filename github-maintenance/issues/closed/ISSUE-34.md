# Issue #34: Integration with Google Wallet

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `General / Core`
- **Author**: @JoaoArthurM
- **Created**: 2026-10-14T16:14:58Z
- **Updated**: 2026-10-14T18:31:41Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/34
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
Perhaps this is too specific a request for you, and I don't even know if, for security reasons or anything else, this is possible. But in my country, Brazil, the Google keyboard Having a really good integration with Google Wallet, where when I copy the payment link, it automatically opens a payment pop-up on the screen. I don't know if that's possible.


### Community Comments:

> **@Akshayykadam** (2026-10-14T18:31:41Z):
>
> Hi @JoaoArthurM, Unfortunately, this isn't possible due to Android and Google Play Services financial security boundaries.
> 
> While Gboard does contain the internal module to parse Brazilian Pix codes (0014br.gov.bcb.pix), it triggers the payment sheet by calling Google Play Services (Pay.API / com.google.android.gms.pay). Because PixelBoard is a modded build re-signed with a custom key and a renamed package, Google Play Services strictly blocks access to the payment API (SecurityException: Caller is not signed by a trusted certificate). Google Wallet also verifies that the default keyboard matches Google's official package name (com.google.android.inputmethod.latin).


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
