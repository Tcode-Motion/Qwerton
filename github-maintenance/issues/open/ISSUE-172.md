# Issue #172: [Bug Report] Incorrect Language Recognition in Persian-English Voice Typing

- **Status**: `OPEN` (DISCOVERED)
- **Category**: `Confirmed bug`
- **Priority**: `High`
- **Subsystem**: `Rambler Voice Typing`
- **Author**: @mohammadhasanasgari53-max
- **Created**: 2026-11-17T16:15:00Z
- **Updated**: 2026-11-17T16:15:00Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/172
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
PixelBoard supports mixed Persian and English voice typing. However, the language recognition is sometimes inaccurate.

Examples of the issue:

- When I speak an English word, the voice typing system sometimes writes it using Persian characters instead of English.
- When I speak a Persian word, it sometimes transcribes it in Finglish (Persian words written with Latin characters) instead of Persian script.

Expected Behavior:

- English speech should be transcribed in English.
- Persian speech should be transcribed in Persian script.
- Mixed Persian-English speech should correctly preserve the writing system of each language.

Request:

Please investigate and improve the accuracy of Persian-English language recognition in mixed-language voice typing.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Yes
- **Action Required**: Review for selective fix/adaptation
