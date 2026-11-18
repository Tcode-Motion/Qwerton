# 📊 NovaBoard GitHub Maintenance & Issue Dashboard

> **Real-time synchronized audit of all 155 upstream issues and 18 pull requests.**  
> *Last Ingestion: 2026-11-18 18:26:46*

---

## 📈 Metric Overview

| Scope | Metric | Count | Details |
| :--- | :--- | :--- | :--- |
| **Issues** | **Total Ingested** | **155** | 100% of available upstream issue history |
| | Open Issues | **69** | Active community reports awaiting resolution or triage |
| | Closed Issues | **86** | Resolved or closed upstream |
| | Verified Fixed in Baseline | **8** | Issues fixed in v1.3.5 (#168, #165, #166, #154, #146, #129, #108, #94) |
| **Pull Requests** | **Total Ingested** | **18** | All community pull requests |
| | Open Pull Requests | **7** | Active proposals (e.g. PR #169, #164, #150, #142) |
| | Merged Pull Requests | **7** | Integrated into upstream master history |
| | Closed Unmerged | **4** | Rejected or superseded proposals |

---

## 🏷️ Issues by Category & Priority

### By Category
| Category | Count | Strategic Action |
| :--- | :--- | :--- |
| **Confirmed Bug** | 18 | High priority investigation for maintenance branch |
| **Potential Bug** | 36 | Triage and attempt reproduction |
| **Feature Request** | 66 | Catalog for NovaBoard roadmap evaluation |
| **Compatibility Issue** | 19 | OEM & Android version specific tracking |
| **Performance Issue** | 0 | Latency and memory audits |
| **Security Issue** | 0 | Immediate code path inspection |
| **Already Fixed** | 4 | Verified in v1.3.5 baseline |
| **Documentation Issue**| 12 | Clarification in user guides |

### By Subsystem
| Subsystem | Count | Focus Areas |
| :--- | :--- | :--- |
| **Rambler Voice Typing** | 51 | Audio rotation, punctuation, speech diffs |
| **AI Writing Tools** | 10 | Server connectivity, timeout handling, prompt chips |
| **Extended Clipboard** | 14 | Samsung OneUI sync, retention slider, cap to 100 |
| **Spellcheck & Suggestions** | 22 | Autocorrect learning, undo chip, dictionary |
| **Styling & Keycaps** | 6 | M3 Expressive, rounded keys, symbol sanitization |
| **Emoji & Stickers** | 3 | Vibrancy scaling, custom sticker packs |
| **Multilingual & Locales** | 2 | Persian, Bengali, Czech/Slovak anti-drift |
| **Coexistence & Build** | 7 | Package renaming, signature bypass, Android 10+ |

---

## 🎯 Top High-Priority Issues for Immediate Maintenance Focus

1. **[Issue #167](issues/open/ISSUE-167.md)**: *Rambler voice input appends duplicate text instead of replacing when editing mid-sentence*
   - **Subsystem**: Rambler Voice Typing | **Priority**: High | **Status**: Active Investigation
2. **[Issue #170](issues/open/ISSUE-170.md)**: *Quick Insert partially broken*
   - **Subsystem**: Spellcheck & Suggestions | **Priority**: High | **Status**: Active Investigation
3. **[Issue #171](issues/open/ISSUE-171.md)**: *Autocorrect does not learn and does not respect dictionary*
   - **Subsystem**: Spellcheck & Suggestions | **Priority**: Medium | **Status**: Analysis
4. **[Issue #172](issues/open/ISSUE-172.md)**: *Incorrect Language Recognition in Persian-English Voice Typing*
   - **Subsystem**: Multilingual & Locales | **Priority**: Medium | **Status**: Analysis
5. **[PR #169](pull-requests/open/PR-169.md)**: *feat: skip duplicate language pairs when cycling with the globe key*
   - **Subsystem**: Multilingual & Locales | **Status**: Verified Candidate for Selective Porting
