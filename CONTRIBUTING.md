# Contributing to Ryno Music

Thank you for your interest in contributing to **Ryno Music** ([`ikykalok/Ryno-App`](https://github.com/ikykalok/Ryno-App))! Contributions of bug reports, feature suggestions, translations, custom icons, and pull requests are always welcome.

By participating in this project, you agree to abide by our [Code of Conduct](./CODE_OF_CONDUCT.md).

---

## Ways to Contribute

### Reporting Bugs
Before opening a new issue, please search existing [GitHub Issues](https://github.com/ikykalok/Ryno-App/issues) to avoid duplicates. When filing a bug report, include:
- **Ryno Music version** (e.g., `v1.4.15`)
- **Device model & Android version** (e.g., Pixel 8, Android 15)
- **Clear steps to reproduce** the issue
- **Expected vs. actual behavior**
- **Relevant logs or screenshots** (ensure no personal tokens or credentials are included)

### Suggesting Features, Icons, or Translations
- Open a feature request on [GitHub Issues](https://github.com/ikykalok/Ryno-App/issues) or discuss ideas in the [Telegram Community](https://t.me/Tero_music1).
- Describe the use case clearly and explain how it improves the listening or customization experience.

---

## Local Development Setup

### Prerequisites
- **JDK 21** (Temurin / OpenJDK)
- **Android Studio** (recent stable release)
- **Android SDK** (`compileSdk = 37`, `minSdk = 26`, `targetSdk = 36`)
- **Android NDK** `28.2.13676358` & **CMake** `3.22.1`
- **Gradle Wrapper** (`9.9.3`, included in the repository)

### Clone & Build
```bash
git clone https://github.com/ikykalok/Ryno-App.git
cd Ryno-App
```

Run resource verification, Kotlin compilation, and unit tests:
```bash
# Windows
.\gradlew.bat :app:processArm64FossReleaseResources :app:compileArm64FossReleaseKotlin testArm64FossReleaseUnitTest

# Linux / macOS
./gradlew :app:processArm64FossReleaseResources :app:compileArm64FossReleaseKotlin testArm64FossReleaseUnitTest
```

Build a release APK locally:
```bash
# Windows
.\gradlew.bat assembleArm64FossRelease

# Linux / macOS
./gradlew assembleArm64FossRelease
```

---

## Code Style & Pull Request Checklist

- Follow standard **Kotlin** and **Jetpack Compose** conventions (`ktlint` / `.editorconfig` formatting).
- Keep changes focused and well-scoped; avoid unrelated refactoring in feature or bug-fix PRs.
- Write clear, descriptive commit messages.
- **Never commit** `.apk` binaries, `output/` artifacts, `.jks` / `.keystore` signing files, `keystore.properties`, `local.properties`, or API tokens/secrets.
- Ensure all code is compatible with the **[GNU General Public License v3.0](./LICENSE)**.
- Verify `:app:processArm64FossReleaseResources` and Kotlin compilation succeed before opening a pull request.
