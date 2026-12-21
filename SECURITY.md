# Security Policy

## Supported Versions

Security fixes and stability updates are provided for the latest release branch of **Ryno Music** (`ikykalok/Ryno-App`):

| Version | Supported |
| ------- | --------- |
| 1.4.x   | Supported ✅ |
| < 1.4.0 | Unsupported ❌ |

---

## Reporting a Vulnerability

If you discover a security vulnerability in **Ryno Music**, please report it responsibly and **do not** disclose it in a public GitHub issue:

1. Submit a private report via **[GitHub Private Vulnerability Reporting](https://github.com/ikykalok/Ryno-App/security/advisories/new)**.
2. Alternatively, contact maintainer **Alok** ([@ikykalok](https://github.com/ikykalok)) privately through GitHub or the [Telegram Community](https://t.me/Tero_music1) before sharing details publicly.
3. Please include:
   - A clear description of the vulnerability
   - Step-by-step reproduction instructions
   - Potential impact and affected versions
   - Any suggested remediation or patch

### Response Timeline
- **Acknowledgment:** Within 48–72 hours of receiving your report.
- **Triage & Fix:** Confirmed vulnerabilities are prioritized and patched in an upcoming release published via [GitHub Releases](https://github.com/ikykalok/Ryno-App/releases).

---

## APK Verification & Integrity

- Download **Ryno Music** APKs **exclusively** from:
  - **[GitHub Releases](https://github.com/ikykalok/Ryno-App/releases)**
  - **[music.itsalok.in](https://music.itsalok.in)**
- Official builds are signed consistently with the permanent release certificate so updates install cleanly in place.

---

## Sensitive Files & Privacy

- Never commit signing keystores (`*.jks`, `*.keystore`), `keystore.properties`, `local.properties`, or personal access tokens/API keys to the repository.
- Ryno Music stores user preferences, history, and downloaded media locally on your device.
