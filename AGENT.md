# AGENT.md — Ryno Music (`ikykalok/Ryno-App`)

Developer & AI agent context guide for **Ryno Music**. Keep this file accurate whenever modules, build settings, or core conventions change.

---

## 1. Project Identity & Ownership

- **App Name:** `Ryno Music`
- **Wrapped Branding:** `Ryno Wrapped` *(never `Echo Wrapped`)*
- **Package / Application ID / Namespace:** `com.ikykalok.RynoMusic`
- **Current Version:** `1.4.17` (`versionCode = 179`)
- **Maintainer:** Alok (`@ikykalok`) · Single-contributor setup
- **Official Website:** `https://music.itsalok.in`
- **GitHub Repository:** `https://github.com/ikykalok/Ryno-App`
- **In-App Update Checker:** Polls `https://api.github.com/repos/ikykalok/Ryno-App/releases/latest` (supports both `vX.Y.Z` and `v.X.Y.Z` tags) and redirects downloads to `https://music.itsalok.in`.
- **Community:** Discontinued (do **not** add Discord or Telegram links/buttons).

---

## 2. Preserved Ryno Music Customizations (Strict Lock)

Never overwrite, revert, or leak upstream branding over these core Ryno customizations:

1. **Bottom Navigation & More Options:** Keep the classic 4-item Bottom Navigation Bar (`Home`, `Search`, `Library`, `...`), keep `Podcast` inside `More options`, do **not** add scroll-collapse shrinking nav behavior, and do **not** add duplicate `Recognition` in `More options`.
2. **Classic MiniPlayer & Top App Bar:** Preserve the classic v1.4.12 MiniPlayer geometry/reopen stability, keep **Recognize Music** mic in the top app bar left of **Listen Together**, and keep the Profile icon without the red story ring.
3. **Expanded Player Layout:** Keep the top centered **`Now Playing`** + dynamic playlist/source subtitle header above album artwork and the bottom `Song / Video / Lyrics / Queue` controls.
4. **Themes & Organic Ink-Wipe Transition:** Keep `NoType` (single-column 7th grid slot in `ThemeScreen.kt`), `Nothing` / `Nothing Light`, Material You / AMOLED / Monochrome, **Organic Ink-Wipe Theme Transition** (`InkWipeTransition.kt`, `0.1s–5.0s`, default `1.5s`, `SquashSwitch`), and **do not** introduce Cyberpunk theme (`#1211`) or Launch Intro (`#1189`).
5. **App Icons & TV Banner:** Keep the default Ryno Music icon + all 58 custom uncropped `1:1` icons (`ic_launcher_ryno_01_golden_flock`..`ic_launcher_ryno_58_emerald_bough`) + `IconUtils.ensureValidLauncherIcon()` + `mipmap/tv_banner`.
6. **Built-In Extension Server & Spotify Sign-In:** Keep the permanent built-in `High Quality (320kbps) Music` toggle (`https://saavn.itsalok.in` in `ExtensionManager.kt` / `ExtensionSettings.kt`) and the Spotify Google WebView/CustomTabs login fix intact. **Do not** add Echo Connect (`LanSync` desktop branding).
7. **2026–2027 Festive Notification Engine:** Keep `FestiveNotificationWorker.kt` + `FestiveBootReceiver.kt` scheduling all 2 Dec 2026 dates + 88 2027 dates with `YYYY-MM-DD` deduplication and solemn/festive copy rules.
8. **About Screen & Translations:** Keep Alok (`@ikykalok`) solo attribution, `https://music.itsalok.in`, UPI (`7014180967@fam`), Buy Me a Coffee, Instagram, X, and zero upstream branding/domain leaks in `values/` / `values-fr/` / `values-tr/`.

---

## 3. Tech Stack & Multi-Module Map

- **Toolchain:** JDK 21 (Temurin) · Gradle `9.9.3` · AGP `9.0.0` · Kotlin `2.5.0` · KSP `2.3.13`
- **SDK / Native:** `compileSdk = 37`, `targetSdk = 36`, `minSdk = 26`, `ndkVersion = "28.2.13676358"`, CMake `3.22.1`
- **UI & Architecture:** Jetpack Compose (`1.10.2`), Material 3 (`1.5.0-alpha18`), Hilt (`2.60.1`), Room (`2.8.5`), DataStore (`1.2.1`), Media3 (`1.7.1`), WorkManager (`2.12.0`), Coil 3 (`3.3.0`), OkHttp / Ktor (`3.6.1`), `materialKolor` (`4.1.1`).

Active modules in `settings.gradle.kts` (`22` modules):
- `:app` (UI, ViewModels, `MusicService`, `FestiveNotificationWorker`, navigation, widgets, Share Cards)
- `:core` (Room DB/DAOs/entities, `PreferenceKeys.kt`, shared utils)
- `:playback` (`BeatAnalyzer`, `SongStructure`, `VocalDetector`, `AutomixPlanner`, `BlendRenderer`, queues)
- `:usbaudio` (Native C++/JNI USB DAC driver & `VolumeController`)
- `:audio-dsp`, `:dsp-core` (EQ Peak Limiter, Spatial 8D, Progenitor Stereo Reverb)
- `:innertube`, `:metadata`, `:domain`, `:unison`
- `:lyrics`, `:kugou`, `:lrclib`, `:betterlyrics`, `:youlyplus`, `:paxsenixlyrics`, `:simpmusic`
- `:shazamkit` (Recognize Music), `:artistvideo`, `:canvas`, `:echomusiccanvas`, `:applecanvas`

---

## 4. Build, Verification & CI Release Pipeline

### Product Flavors
- **`variant`:** `foss` *(default — zero GMS/Firebase telemetry)*, `gms` *(Google Cast)*
- **`abi`:** `universal`, `arm64` *(release default)*, `armeabi`, `x86`, `x86_64`

### Fast Source & Resource Verification (Before Every Push)
```bash
./gradlew :app:processArm64FossReleaseMainManifest :app:processArm64FossReleaseResources :app:compileArm64FossReleaseKotlin --no-daemon
./gradlew :innertube:testDebugUnitTest :app:testArm64FossDebugUnitTest --no-daemon
```

### Automated CI Release (`.github/workflows/android-release.yml`)
- Triggers on pushes to `main` (skip with `[skip ci]` in commit messages for docs-only updates).
- Uses JDK 21, Gradle, NDK `28.2.13676358`, CMake `3.22.1`, and official repository signing secrets (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD` — fails fast if missing).
- Runs `./gradlew assembleArm64FossRelease`, verifies `aapt2` badging + `apksigner` cert digest, reads `release.md`, and publishes `Ryno Music v<versionName>.apk` under tag `v<versionName>`.
- Local release builds also copy the signed APK automatically to `output/Ryno Music v.<versionName>.apk`.

---

## 5. Git & Secret Safety

- **Never commit:** `*.apk`, `*.aab`, `output/`, `*.jks`, `*.keystore`, `keystore.properties`, `RYNO_KEYSTORE_BACKUP*.txt`, `local.properties`, reference source directories (`Echo-Music-*`, `orignal app/`, `notype-main/`, `Ryno-App-1.4.12/`), temporary `.py` scripts, or PAT tokens.
- Keep `gradlew` executable (`100755`) in the Git index and `.git/config` remote clean (`https://github.com/ikykalok/Ryno-App.git`).
