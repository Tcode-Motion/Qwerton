# 🛡️ NovaBoard: Security Policy & Architecture

> **Security perimeter definition, secret management, signature bypass mechanics, and vulnerability disclosure.**

---

## 1. Secrets & Keystore Management

NovaBoard enforces strict boundaries to ensure private cryptographic keys and credentials are never exposed:

### 1. Keystore Security:
- The signing keystore is generated at `tools/patcher-data/pixelboard.keystore`.
- `tools/patcher-data/` is strictly registered in `.gitignore` and must **never** be committed to Git.
- For production releases, generate your own private release keystore and store it in an encrypted password manager or CI secret store.

### 2. Zero Hardcoded API Keys:
- NovaBoard contains **zero third-party API keys or cloud service tokens** in source code.
- If an optional cloud LLM provider is integrated in future releases (e.g. OpenAI or Anthropic API), keys must be input by the end user via the Settings UI and stored in Android `EncryptedSharedPreferences`.

---

## 2. Signature Verification Bypass Mechanics

Understanding the security implications of `GboardSignatureBypassBytecodePatch.kt`:
- **Why It Exists**: Stock Gboard contains an internal whitelist check that inspects its own signing certificate. If Gboard is re-signed with any certificate other than Google's official release key, the app would normally self-terminate or disable cloud features.
- **How It Works**: The patch intercepts the byte sequence that calls `PackageManager.getPackageInfo(..., GET_SIGNING_CERTIFICATES)` and replaces the verification check with an unconditional truth flag.
- **Security Perimeter**:
  - The bypass is strictly scoped to Gboard's internal self-check.
  - It does **not** bypass Android OS system-level package signature verification.
  - Because NovaBoard uses an independent package ID (`com.novaboard.app`), it cannot replace or impersonate the factory Gboard app, protecting the host system from package collision attacks.

---

## 3. Network Communication & Encryption

1. **HTTPS Enforcement**: All network calls executed by the in-app updater and AI writing tools runtime strictly use TLS 1.3 / HTTPS. Cleartext traffic (`android:usesCleartextTraffic="false"`) is disabled.
2. **Direct Server Endpoints**: Requests for writing tools communicate directly with Google's Gboard server endpoints. No intermediate proxy servers, interceptors, or telemetry aggregators exist in the codebase.
3. **In-App Updater Validation**: The updater checks GitHub Releases via HTTPS, parses the official JSON release metadata, and verifies APK file size and integrity before presenting the install prompt.

---

## 4. Reporting Security Vulnerabilities

If you identify a security issue, vulnerability, or privacy leak in NovaBoard:
1. **Do NOT open a public GitHub issue.**
2. Report the vulnerability privately via GitHub Security Advisories or email the maintainer.
3. Provide a clear reproduction walkthrough, affected Android versions, and impact analysis.
4. Security advisories will be acknowledged within 48 hours, and patches will be released promptly.
