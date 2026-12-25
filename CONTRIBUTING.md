# Contributing to Ryno Music

Thank you for helping improve **Ryno Music** ([`ikykalok/Ryno-App`](https://github.com/ikykalok/Ryno-App))! Bug reports, performance fixes, translations, custom icons, and well-tested pull requests are welcome.

By participating in this repository, you agree to follow our [Code of Conduct](./CODE_OF_CONDUCT.md).

---

## Reporting Bugs & Suggesting Features

Before opening a new issue, search existing [GitHub Issues](https://github.com/ikykalok/Ryno-App/issues) to avoid duplicates. When filing a report, please include:

- **Ryno Music version** (e.g., `v1.4.17`)
- **Device model & Android version** (e.g., Pixel 8, Android 15)
- **Clear steps to reproduce**
- **Expected vs. actual behavior**
- **Relevant logcat / crash details** (redact any personal cookies, tokens, or credentials)

For feature requests, translations, or icon ideas, open an issue on **[GitHub Issues](https://github.com/ikykalok/Ryno-App/issues)**.

---

## Local Development Stack

Verify your environment matches the repository build configuration:

- **JDK:** 21 (Temurin / OpenJDK)
- **Gradle Wrapper:** `9.9.3` (included)
- **Kotlin:** `2.5.0` · **Android Gradle Plugin:** `9.0.0`
- **Android SDK:** `compileSdk = 37`, `minSdk = 26`, `targetSdk = 36`
- **Native Tooling:** Android **NDK `28.2.13676358`** & **CMake `3.22.1`** (required by `:usbaudio` and native modules)

```bash
git clone https://github.com/ikykalok/Ryno-App.git
cd Ryno-App
```

### Verification & Release Build Commands

```bash
# 1. Verify manifest, resource linking & release Kotlin compilation (fast check)
./gradlew :app:processArm64FossReleaseMainManifest :app:processArm64FossReleaseResources :app:compileArm64FossReleaseKotlin --no-daemon

# 2. Run unit tests (e.g., innertube & app tests)
./gradlew :innertube:testDebugUnitTest :app:testArm64FossDebugUnitTest --no-daemon

# 3. Build signed arm64 FOSS release APK (outputs to output/Ryno Music v.<versionName>.apk)
./gradlew assembleArm64FossRelease
```

*(On Windows PowerShell/CMD, replace `./gradlew` with `.\gradlew.bat`.)*

---

## Pull Request & Architecture Guidelines

1. **Preserve Core Ryno Music Architecture & Customization:**
   - Keep `com.ikykalok.RynoMusic`, **Ryno Music** / **Ryno Wrapped** branding, `https://music.itsalok.in`, and the in-app updater pointed to `ikykalok/Ryno-App`.
   - Do **not** alter the classic 4-item Bottom Navigation Bar (`Home`, `Search`, `Library`, `More options` with `Podcast`), the classic MiniPlayer layout, the top `Now Playing` player header, the top-bar Recognize Music placement, or the built-in `https://saavn.itsalok.in` extension support unless explicitly discussed in an issue.
   - Maintain **GPL-3.0** attribution in `README.md` when adapting open-source code or algorithms.
2. **Code Quality:**
   - Follow standard Kotlin and Jetpack Compose conventions (`val` over `var`, state hoisting, `@Immutable`/`@Stable` models where appropriate).
   - Keep PRs focused and scoped; avoid unrelated formatting churn.
3. **Never Commit Binaries or Secrets:**
   - Never commit `*.apk`, `*.aab`, `output/`, `*.jks`, `*.keystore`, `keystore.properties`, `local.properties`, temporary scripts, or PATs/API keys.
4. **License Compliance:**
   - All contributions must be compatible with the **[GNU General Public License v3.0](./LICENSE)**.
