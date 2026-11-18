# Issue #62: Request A feature: Clipboard History

- **Status**: `CLOSED` (DISCOVERED)
- **Category**: `Feature request`
- **Priority**: `Low`
- **Subsystem**: `Extended Clipboard`
- **Author**: @mrlx-adeeb
- **Created**: 2026-10-20T01:21:02Z
- **Updated**: 2026-10-28T11:11:03Z
- **Upstream URL**: https://github.com/Akshayykadam/PixelBoard/issues/62
- **Baseline Fix Note**: None (Requires review/open)

---

## Description
### Is your feature request related to a problem? Please describe.
Currently, the clipboard history automatically clears / expires copied clips after 24 hours. While auto-clearing is useful for privacy and database cleanup, users who rely on the keyboard for workflows, research, and long-term snippet management lose valuable copied text if they don't manually paste or save it within that 24-hour window.

### Describe the solution you'd like
Add a setting under the Clipboard settings menu that allows users to customize the history retention period, including an option for **"Never" / "Unlimited"**.

Suggested options for the dropdown/toggle:
- 1 hour
- 24 hours (Current maximum)
- 7 days
- 30 days
- **Never (Unlimited / Manual deletion only)**

### Describe alternatives you've considered
1. **Manual Pinning:** Pinning items prevents deletion, but requires manual intervention for every clip before the 24-hour expiration threshold is reached.
2. **Third-party Clipboard Managers:** Running external background services/accessibility tools to maintain clipboard history, which adds unnecessary battery overhead and memory usage when the keyboard already has a local SQLite storage implementation.

### Additional context & Technical considerations
- To prevent database bloat when "Unlimited" is selected, an optional secondary limit could be considered (e.g., maximum item count like 100/500/1000 items, or a maximum character limit per clip).
- A quick "Clear All Clipboard History" button in settings or the clipboard header to give users control over storage cleanup.



### Community Comments:

> **@Akshayykadam** (2026-10-28T11:11:03Z):
>
> Hi @mrlx-adeeb, This feature has been implemented and is now live in PixelBoard! 
> 
> You can customize your clipboard history retention period with the exact tiers you suggested:
> - **1 hour**
> - **24 hours** (Stock default)
> - **7 days** (1 week)
> - **30 days** (1 month)
> - **Never** (Permanent / manual deletion only)
> 
> ### Where to find it
> You can configure it directly in:
> - **Gboard Settings > Clipboard** (via the retention duration slider)
> - Or inside **PixelBoard Settings**
> 
> This feature is available in the latest **[PixelBoard Releases](https://github.com/Akshayykadam/PixelBoard/releases)** (v1.3.0 and newer, including the latest **v1.3.3**). 
> 
> Thank you for the fantastic suggestion! Closing this issue as completed.


---

## NovaBoard Impact Assessment
- **Affects NovaBoard**: Resolved in Baseline
- **Action Required**: Monitor for regression
