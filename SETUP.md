# Developer Setup & Build Guide — Ryno Music

This guide covers everything needed to build, verify, and package **Ryno Music** (`com.ikykalok.RynoMusic`, **v1.4.17**) locally or via GitHub Actions.

---

## 1. Prerequisites

| Tool | Exact Version / Requirement |
| :--- | :--- |
| **JDK** | **JDK 21** (Eclipse Temurin / OpenJDK 21) |
| **Android Studio** | Latest stable Hedgehog / Ladybug / Meerkat+ |
| **Android SDK** | `compileSdk = 37`, `targetSdk = 36`, `minSdk = 26` |
| **Android NDK** | `28.2.13676358` (required by `:usbaudio` & native libs) |
| **CMake** | `3.22.1` |
| **Gradle / Kotlin** | Gradle Wrapper `9.9.3` (included) · AGP `9.0.0` · Kotlin `2.5.0` |
| **Git** | 2.30+ |

---

## 2. Clone & Environment Configuration

### Clone the Repository
```bash
git clone https://github.com/ikykalok/Ryno-App.git
cd Ryno-App
```

### Configure `local.properties`
Create `local.properties` from `local.properties.template` and point `sdk.dir` to your Android SDK:

```bash
cp local.properties.template local.properties
```

Example `local.properties`:
- **Windows:** `sdk.dir=D\:\\App Data\\AndroidSdk` *(or your local SDK path)*
- **Linux:** `sdk.dir=/home/username/Android/Sdk`
- **macOS:** `sdk.dir=/Users/username/Library/Android/sdk`

*(Optional build keys in `local.properties` or environment variables: `GH_CLIENT_ID`, `GH_CLIENT_SECRET`, `FLOW_NEURO_BASE_URL`, `FLOW_NEURO_API_KEY`.)*

---

## 3. Release Signing Setup

### Local Release Signing (`keystore.properties`)
Place your release keystore (e.g., `ryno-release.jks`) in the repository root and create a gitignored `keystore.properties` file:

```properties
storeFile=ryno-release.jks
storePassword=YOUR_STORE_PASSWORD
keyAlias=YOUR_KEY_ALIAS
keyPassword=YOUR_KEY_PASSWORD
```

`app/build.gradle.kts` resolves release signing automatically in this order:
1. Environment variables (`KEYSTORE_PATH` / `KEYSTORE_FILE`, `KEYSTORE_PASSWORD` / `STORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`)
2. `keystore.properties` in the project root
3. Local fallback keystore check (if no keystore exists locally, release falls back to debug signing — never use debug keys for public distribution)

### GitHub Actions CI Signing Secrets
[`.github/workflows/android-release.yml`](./.github/workflows/android-release.yml) automatically builds, signs, and publishes releases on pushes to `main` using these 4 repository secrets:
- `KEYSTORE_BASE64` (single-line Base64-encoded `.jks` file)
- `KEYSTORE_PASSWORD`
- `KEY_ALIAS`
- `KEY_PASSWORD`

---

## 4. Verification & One-Command Release Build

### Fast Compilation Check (No APK Output)
```bash
# Windows
.\gradlew.bat :app:processArm64FossReleaseMainManifest :app:processArm64FossReleaseResources :app:compileArm64FossReleaseKotlin --no-daemon

# Linux / macOS
./gradlew :app:processArm64FossReleaseMainManifest :app:processArm64FossReleaseResources :app:compileArm64FossReleaseKotlin --no-daemon
```

### Unit Tests
```bash
./gradlew :innertube:testDebugUnitTest :app:testArm64FossDebugUnitTest --no-daemon
```

### One-Command Signed Release APK
```powershell
# Windows (CMD / PowerShell)
.\gradlew.bat assembleArm64FossRelease
```

```bash
# Linux / macOS
./gradlew assembleArm64FossRelease
```

Every `assembleArm64FossRelease` build automatically copies the signed APK to:
```
output/Ryno Music v.<versionName>.apk
```
(For v1.4.17: `output/Ryno Music v.1.4.17.apk`.)

---

## 5. Build Variants

Ryno Music declares two flavor dimensions in `app/build.gradle.kts`:
- **`variant`:** `foss` *(default — zero Play Services / Firebase telemetry)* and `gms` *(Google Cast support, requires optional `app/google-services.json`)*
- **`abi`:** `universal`, `arm64` *(official release target)*, `armeabi`, `x86`, `x86_64`

---

## 6. Never Commit Sensitive or Generated Files

Ensure the following remain excluded via `.gitignore`:
- `*.apk`, `*.aab`, `output/`
- `*.jks`, `*.keystore`, `keystore.properties`, `RYNO_KEYSTORE_BACKUP*.txt`
- `local.properties`, `.cxx/`, `*/build/`
- Reference folders & raw icon source directories

---

## 7. License

Licensed under the **[GNU General Public License v3.0](./LICENSE)**.
