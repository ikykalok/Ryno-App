<div align="center">
  <img src="./Ryno%20Music%20App%20Logo.png" alt="Ryno Music Logo" width="130" />

  <h1>Ryno Music</h1>

  <p><b>A fast, ad-free Material 3 YouTube Music &amp; high-fidelity audio player for Android.</b></p>

  <p>
    <a href="https://github.com/ikykalok/Ryno-App/releases/latest">
      <img src="https://img.shields.io/github/v/release/ikykalok/Ryno-App?style=for-the-badge&color=E53935&label=Latest%20Release" alt="Latest Release" />
    </a>
    <a href="https://github.com/ikykalok/Ryno-App/releases">
      <img src="https://img.shields.io/github/downloads/ikykalok/Ryno-App/total?style=for-the-badge&color=1E88E5&label=Downloads" alt="Total Downloads" />
    </a>
    <a href="./LICENSE">
      <img src="https://img.shields.io/github/license/ikykalok/Ryno-App?style=for-the-badge&color=43A047" alt="GPL-3.0 License" />
    </a>
    <img src="https://img.shields.io/badge/Android%20%7C%20Kotlin%202.5-7F52FF?style=for-the-badge&logo=android&logoColor=white" alt="Android Kotlin" />
    <a href="https://music.itsalok.in">
      <img src="https://img.shields.io/badge/Website-music.itsalok.in-111111?style=for-the-badge" alt="Official Website" />
    </a>
  </p>
</div>

---

## Table of Contents

- [Overview](#overview)
- [Key Features](#key-features)
  - [Playback & Mixing Engine](#playback--mixing-engine)
  - [Audio Lab & High-Fidelity Sources](#audio-lab--high-fidelity-sources)
  - [Themes, Transitions & Personalization](#themes-transitions--personalization)
  - [Lyrics, Sharing & Smart Tools](#lyrics-sharing--smart-tools)
- [Download & Installation](#download--installation)
- [Quick Build from Source](#quick-build-from-source)
- [Developer, Socials & Support](#developer-socials--support)
- [Open-Source Credits & Special Thanks](#open-source-credits--special-thanks)
- [Legal Disclaimer & License](#legal-disclaimer--license)

---

## Overview

**Ryno Music** (`com.ikykalok.RynoMusic`, currently **v1.4.17**) is a free, open-source, ad-free Android music player built with Kotlin and Jetpack Compose. It pairs YouTube Music streaming with high-bitrate and lossless extension audio, DJ-style beat-matched mixing, expressive visual themes, and 100% local privacy.

- **Zero Ads & Zero Tracking:** Stream, download, mix, and customize without ads or developer-run tracking servers.
- **Built-In Update Checker:** Checks [`ikykalok/Ryno-App` Releases](https://github.com/ikykalok/Ryno-App/releases/latest) directly and links updates to [music.itsalok.in](https://music.itsalok.in).

---

## Key Features

### Playback & Mixing Engine
| Feature | Details |
| :--- | :--- |
| **Ad-Free YouTube Music Playback** | Stream songs, albums, playlists, radios, and podcasts with background playback and offline caching. |
| **Mix (Beta) & Smart Crossmix** | DJ-style beat-matched transitions (`BeatAnalyzer`, `AutomixPlanner`, `BlendRenderer`) with vocal-aware hand-overs, look-ahead analysis, and selectable transition styles/lengths. |
| **Best Part** | Jump straight to a song's highlight chorus section from the player artwork area. |
| **Faster Stream Startup** | Pre-fetched visitor metadata, PoToken caching, and streamlined emergency fallback stream resolution. |
| **Artist Video** | Apple Music style motion artwork on Artist pages. |
| **Android Auto & Hardware Controls** | Android Auto browsing with Mix controls and updated car layout, Bluetooth lock-screen metadata, and optional screen-off volume key skipping (off by default). |
| **Offline & Smart Auto-Downloads** | Local caching, background downloads, and queue/playlist sync. |

### Audio Lab & High-Fidelity Sources
- **Audio Lab & Signal Path:** Live visual audio signal pipeline with **Progenitor Stereo Reverb**, **Spatial 8D** audio, and a **Custom Equalizer with Peak Limiter**.
- **Bit-Perfect USB DAC (`:usbaudio`):** Native USB audio routing and hardware volume sync for external DACs.
- **High Quality (320kbps) Music:** Built-in one-tap `High Quality (320kbps) Music` toggle inside **Extension Sources** (`https://saavn.itsalok.in`) alongside **JioSaavn (AAC 320 kbps)**, **Monochrome (Lossless FLAC)**, and custom extension server support.

### Themes, Transitions & Personalization
- **8+ Distinct Theme Modes:**
  - **NoType:** Warm ivory paper (`#EFEADF`), fjord green (`#034F46`) accents, bundled `Special Elite`, `Courier Prime`, `EB Garamond`, and `Figtree` typography, hairline borders, and locked Dynamic palette protection.
  - **Nothing / Nothing Light:** Industrial monochrome OLED dark & crisp light styles with dot-matrix typography and `#D71921` accents.
  - **Material You Dynamic, Light, Dark, AMOLED, Monochrome & Monochrome OLED** plus **Liquid Glass** surfaces (Android 12+) and **Appearance Live Previews**.
- **Organic Ink-Wipe Theme Transition:** Every theme switch triggers an expanding organic ink-blot reveal from your exact tap point, paired with a **Toggle Squash** ON/OFF switch and adjustable speed slider (`0.1s`–`5.0s`, default `1.5s`) inside `Theme & Colours`.
- **58+ Uncropped Custom App Icons:** Switch between the official Default Ryno Music icon, **58** uncropped 1:1 square launcher icons, and custom **Gallery** shortcut icons.
- **Classic Ryno Navigation & Player UI:** Preserves the clean 4-item Bottom Navigation Bar (`Home`, `Search`, `Library`, `More options` with `Podcast`), classic MiniPlayer, top dynamic **`Now Playing`** header, bottom `Song / Video / Lyrics / Queue` controls, and **Ryno Wrapped**.

### Lyrics, Sharing & Smart Tools
- **Multi-Provider Word-by-Word Lyrics:** Real-time synced lyrics from BetterLyrics, YouLyPlus, LRCLIB, KuGou, SimpMusic, and Paxsenix.
- **Kilo Translation & Song Editor:** Free, API-keyless lyrics translation via **Kilo**, plus an in-app **Song Metadata & Lyrics Editor** (`.lrc`, `.srt`, `.ttml`, `.txt`).
- **Song Share Cards & Unified Share Dialog:** Share tracks as still **PNG** or looping animated **GIF** story cards alongside URL sharing from one dialog.
- **Recognize Music, Listen Together & Podcasts:** One-tap Recognize Music button in the top bar next to Listen Together, plus dedicated Podcasts with auto-loading categories and episode progress tracking.
- **Spotify Login & Sync:** Smooth WebView/SSO sign-in and artist-accurate library/playlist sync.
- **Music DNA, AI Hub & Ringtone Trimmer:** Listening analytics, AI playlist helpers, and a Material 3 Expressive waveform **Ringtone Trimmer**.
- **One-Tap Troubleshoot Screen:** Reset stale playback/sign-in sessions (`Settings → Troubleshoot`) without losing your library or offline downloads.
- **2026–2027 India Festivals & Special Days Greetings:** Battery-friendly daily local WorkManager notifications covering 2026–2027 Indian festivals and important national/international days.

---

## Download & Installation

1. Visit **[music.itsalok.in](https://music.itsalok.in)** or **[GitHub Releases](https://github.com/ikykalok/Ryno-App/releases/latest)**.
2. Download the signed **`Ryno Music v1.4.17.apk`** (or latest release APK).
3. Install on Android **8.0 (API 26)** or newer (enable *Install unknown apps* if prompted).

> [!NOTE]
> Official builds from `ikykalok/Ryno-App` are signed with the permanent release certificate, so updates install seamlessly in place without uninstalling.

---

## Quick Build from Source

### Prerequisites
- **JDK 21** (Temurin / OpenJDK)
- **Android SDK** (`compileSdk = 37`, `minSdk = 26`, `targetSdk = 36`)
- **Android NDK** `28.2.13676358` & **CMake** `3.22.1`
- **Gradle Wrapper** `9.9.3` (Kotlin `2.5.0`)

### Build Commands
```bash
git clone https://github.com/ikykalok/Ryno-App.git
cd Ryno-App

# Fast verification (Manifest, Resources, Kotlin Compilation)
./gradlew :app:processArm64FossReleaseMainManifest :app:processArm64FossReleaseResources :app:compileArm64FossReleaseKotlin

# Windows signed release APK (outputs to output/Ryno Music v.<versionName>.apk)
.\gradlew.bat assembleArm64FossRelease

# Linux / macOS signed release APK
./gradlew assembleArm64FossRelease
```

See **[SETUP.md](./SETUP.md)** for `local.properties`, `keystore.properties`, and CI secrets configuration.

---

## Developer, Socials & Support

Maintained by **Alok (`@ikykalok`)**. External chat communities have been discontinued — please direct bug reports, feature ideas, and feedback to **[GitHub Issues](https://github.com/ikykalok/Ryno-App/issues)**.

- **Official Website:** [music.itsalok.in](https://music.itsalok.in)
- **GitHub Repository:** [github.com/ikykalok/Ryno-App](https://github.com/ikykalok/Ryno-App)
- **GitHub Profile:** [github.com/ikykalok](https://github.com/ikykalok)
- **Instagram:** [@ikyk.alok](https://www.instagram.com/ikyk.alok)
- **X (Twitter):** [@ikykAlok](https://x.com/ikykAlok)
- **Buy Me a Coffee:** [buymeacoffee.com/ikyk](https://buymeacoffee.com/ikyk)
- **UPI:** `7014180967@fam`

---

## Open-Source Credits & Special Thanks

| Project / Library | Role / Attribution |
| :--- | :--- |
| **Echo Music** | Upstream Android music architecture, Mix engine, Audio Lab, Share Cards, and player foundation |
| **[Metrolist](https://github.com/mostafaalagamy/Metrolist)** & **[InnerTune](https://github.com/z-huang/InnerTune)** | Material 3 YouTube Music client foundation, queue system, and database architecture |
| **[Vivi Music](https://github.com/vivizzz007/vivi-music)** & **[ArchiveTune](https://github.com/koiverse/ArchiveTune)** | UI patterns, adaptive components, and customization inspiration |
| **[BetterLyrics](https://better-lyrics.boidu.dev/)**, **[SimpMusic](https://github.com/maxrave-dev/SimpMusic)**, **YouLyPlus**, **LRCLIB**, **KuGou**, **Paxsenix** | Real-time word-by-word and synced lyrics providers |
| **[NewPipeExtractor](https://github.com/TeamNewPipe/NewPipeExtractor)** | Stream extraction and cipher fallback helpers |

---

## Legal Disclaimer & License

**Ryno Music** is a free, open-source, non-commercial Android client provided strictly for personal and educational use. Ryno Music does not host, store, or distribute copyrighted media files; all playback streams directly from user-initiated third-party public endpoints.

All source code is licensed under the **[GNU General Public License v3.0](./LICENSE)**.
