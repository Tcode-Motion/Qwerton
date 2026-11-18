# 📱 Compatibility Analysis across Android Versions & OEM Skins

> **Audit of compatibility-related issues reported by community users.**

---

## 1. Android Version Breakdown
- **Android 10 (API 29) & Android 11 (API 30)**:
  - Addressed in v1.3.5 via manifest `minSdkVersion` clamp to API 29, resolving package parser errors on older devices.
- **Android 14 (API 34) & Android 15 (API 35)**:
  - Verified edge-to-edge support and predictive back gesture compatibility.

## 2. OEM Skins
- **Samsung One UI**: Clipboard history synchronization validated with `GboardClipboardSyncPatch.kt`.
- **Xiaomi HyperOS / MIUI**: Requires Autostart permission for in-app updater and clipboard background service.
- **Vivo OriginOS / Funtouch**: Process keepalive verified for 24h retention.
