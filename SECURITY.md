# Security Policy — Ryno Music

## Supported Versions

Security patches and stability updates are actively maintained for the current **1.4.x** release line (`com.ikykalok.RynoMusic`):

| Version | Supported |
| :--- | :--- |
| **1.4.17** (Latest) | ✅ Supported |
| **1.4.x** | ✅ Supported (upgrade to latest recommended) |
| **< 1.4.0** | ❌ Unsupported |

---

## Reporting a Vulnerability

If you discover a security issue, token exposure, cryptographic flaw, or privilege vulnerability in **Ryno Music**, please report it **privately** before making details public:

1. Open a private report via **[GitHub Private Security Advisories](https://github.com/ikykalok/Ryno-App/security/advisories/new)**.
2. Alternatively, reach maintainer **Alok (`@ikykalok`)** via **[https://github.com/ikykalok](https://github.com/ikykalok)** or **[https://music.itsalok.in](https://music.itsalok.in)**.
3. **Never** open a public GitHub issue containing exploit payloads, credentials, or unpatched attack vectors.

When submitting a report, please include:
- A clear description of the vulnerability and affected component
- Minimal reproduction steps
- Potential impact and affected Ryno Music version(s)
- Suggested fix or mitigation, if available

### Response Expectations
- **Initial Acknowledgment:** Within **48–72 hours**.
- **Assessment & Patch:** Confirmed issues are triaged promptly and fixed in an upcoming signed release on [`ikykalok/Ryno-App` Releases](https://github.com/ikykalok/Ryno-App/releases/latest).

---

## Official APK Integrity & Verification

To protect your device and accounts, install **Ryno Music** builds **exclusively** from official sources:

- **GitHub Releases:** [https://github.com/ikykalok/Ryno-App/releases/latest](https://github.com/ikykalok/Ryno-App/releases/latest)
- **Official Website:** [https://music.itsalok.in](https://music.itsalok.in)

Official APKs are compiled for `com.ikykalok.RynoMusic` and signed consistently with the permanent release keystore so every update installs cleanly in place over earlier versions. Avoid third-party re-signed mirrors.

---

## Repository Secret Hygiene

Contributors must never commit:
- Release signing keystores (`*.jks`, `*.keystore`) or `keystore.properties`
- Local paths (`local.properties`) or Firebase config (`google-services.json`)
- GitHub Personal Access Tokens, API keys, or backup credential text files
