<div align="center">
  <img src="./Ryno%20Music%20App%20Logo.png" alt="Ryno Music Logo" width="132" />

  <h1>Ryno Music</h1>

  <p><b>A fast, ad-free Material 3 YouTube Music &amp; high-fidelity audio player for Android.</b></p>

  <p>
    <a href="https://github.com/ikykalok/Ryno-App/releases/latest">
      <img src="https://img.shields.io/github/v/release/ikykalok/Ryno-App?style=for-the-badge&color=E53935&label=Latest%20Release" alt="Latest Release" />
    </a>
    <a href="https://github.com/ikykalok/Ryno-App/releases">
      <img src="https://img.shields.io/github/downloads/ikykalok/Ryno-App/total?style=for-the-badge&color=1E88E5&label=Downloads" alt="Downloads" />
    </a>
    <a href="./LICENSE">
      <img src="https://img.shields.io/github/license/ikykalok/Ryno-App?style=for-the-badge&color=43A047" alt="GPL-3.0 License" />
    </a>
    <img src="https://img.shields.io/badge/Platform-Android%20%7C%20Kotlin-7F52FF?style=for-the-badge&logo=android&logoColor=white" alt="Android Kotlin" />
    <a href="https://t.me/Tero_music1">
      <img src="https://img.shields.io/badge/Telegram-Community-26A5E4?style=for-the-badge&logo=telegram&logoColor=white" alt="Telegram Community" />
    </a>
    <a href="https://music.itsalok.in">
      <img src="https://img.shields.io/badge/Website-music.itsalok.in-111111?style=for-the-badge" alt="Official Website" />
    </a>
  </p>
</div>

---

## Table of Contents

- [Overview](#overview)
- [Key Features](#key-features)
- [Download & Installation](#download--installation)
- [Building from Source](#building-from-source)
- [Community & Connect](#community--connect)
- [Support the Project](#support-the-project)
- [Maintainer & Special Thanks](#maintainer--special-thanks)
- [Legal Disclaimer & License](#legal-disclaimer--license)

---

## Overview

**Ryno Music** delivers a fast, ad-free listening experience powered by YouTube Music's vast catalog alongside lossless and high-bitrate audio extensions, real-time word-by-word synced lyrics, advanced DSP audio processing, and expressive Material 3 personalization.

- **100% Free & Ad-Free:** Stream, download, and customize your listening experience with zero ads.
- **Built-In System Update Checker:** Automatically checks for new official releases directly from [`ikykalok/Ryno-App` Releases](https://github.com/ikykalok/Ryno-App/releases/latest) and [music.itsalok.in](https://music.itsalok.in).

---

## Key Features

### Playback & Audio Engine
| Feature | Details |
| :--- | :--- |
| **Ad-Free Streaming** | Seamless playback across songs, albums, playlists, and podcasts. |
| **Mix (Beta) & Smart Crossmix** | DJ-style song transitions with selectable styles, length presets, and transition planning. |
| **Best Part** | Jump straight to the chorus or highlight section of a track. |
| **Audio Lab & Signal Path** | Live visual signal path with Custom Equalizer + Peak Limiter, Progenitor Stereo Reverb, Spatial 8D audio, and Bit-Perfect USB DAC support. |
| **Artist Video** | Apple Music style motion artwork on Artist pages. |
| **Offline & Auto Downloads** | Smart automatic downloads based on listening history and likes, with retry logic. |
| **Hardware & Screen-Off Controls** | Screen-off volume key track skipping, headset controls, Bluetooth metadata, and Android Auto / TV support. |

### High-Fidelity Audio Sources
- **Monochrome:** Built-in lossless **FLAC** audio source.
- **JioSaavn:** Built-in **AAC 320 kbps** audio source.
- **Custom Extensions:** Support for custom audio source extension servers.

### Synced Lyrics & Translation
- **Multi-Provider Word-by-Word Lyrics:** Real-time synced lyrics from BetterLyrics, YouLyPlus, LRCLIB, KuGou, SimpMusic, and Paxsenix.
- **Local Lyrics & Song Editor:** Edit track metadata, pick custom cover art, and edit `.lrc`, `.srt`, `.ttml`, and `.txt` lyrics right from the song menu.
- **Kilo Translation:** Free, API-keyless in-app lyrics translation.

### Personalization & Themes
- **Adaptive Themes:** Material You dynamic theming, **Nothing UI** (Nothing OLED Dark & Nothing Light), and Liquid Glass live previews.
- **58+ Uncropped App Icons:** Choose from the official Default Ryno Music icon, 58 curated uncropped 1:1 square launcher icons, or pin custom gallery shortcut icons.
- **Clean & Familiar Navigation:** Stable bottom navigation bar, classic MiniPlayer, dynamic `Now Playing` Player header, and bottom `Song / Video / Lyrics` switcher.
- **Ryno Wrapped & Listening Summary:** Explore your top tracks, artists, and listening stats with shareable summary cards.

### Discovery, Podcasts & Smart Tools
- **Recognize Music:** Instant song recognition accessible directly from the top app bar.
- **Listen Together:** Synchronized group listening sessions with friends.
- **Podcasts:** Dedicated Podcasts experience with auto-loading categories and episode tracking.
- **Spotify Library Import & Sync:** Connect your Spotify account to import playlists and liked songs cleanly.
- **Music DNA, AI Hub & Ringtone Trimmer:** Discover listening patterns, use AI tools, and trim custom ringtones with a Material 3 Expressive 48-bar waveform editor.

---

## Download & Installation

1. Visit the **[Official Website](https://music.itsalok.in)** or **[GitHub Releases](https://github.com/ikykalok/Ryno-App/releases/latest)**.
2. Download the latest signed **`Ryno Music v<version>.apk`** asset.
3. Open the APK on your Android device and allow installation from unknown sources if prompted.

> [!NOTE]
> All official releases from `ikykalok/Ryno-App` are signed with the permanent release certificate, so new versions upgrade seamlessly in place without uninstalling.

---

## Building from Source

### Prerequisites
- **JDK 21** (Temurin / OpenJDK)
- **Android SDK** (`compileSdk = 37`, `minSdk = 26`, `targetSdk = 36`)
- **Android NDK** `28.2.13676358` & **CMake** `3.22.1` (for `usbaudio` native DSP/USB module)

### One-Command Release Build
```bash
# Windows (CMD / PowerShell)
.\gradlew.bat assembleArm64FossRelease

# Linux / macOS
./gradlew assembleArm64FossRelease
```

Compiled release APKs are automatically copied to `output/Ryno Music v.<version>.apk`.

---

## Community & Connect

- **Official Website:** [music.itsalok.in](https://music.itsalok.in)
- **Telegram Community:** [t.me/Tero_music1](https://t.me/Tero_music1)
- **GitHub:** [github.com/ikykalok](https://github.com/ikykalok)
- **Instagram:** [@ikyk.alok](https://www.instagram.com/ikyk.alok)
- **X (Twitter):** [@ikykAlok](https://x.com/ikykAlok)

---

## Support the Project

If you enjoy using **Ryno Music** and want to support ongoing development:

- **Buy Me a Coffee:** [buymeacoffee.com/ikyk](https://buymeacoffee.com/ikyk)
- **UPI:** `7014180967@fam`

---

## Maintainer & Special Thanks

- **Maintainer:** **Alok** ([@ikykalok](https://github.com/ikykalok))
- **Open-Source Special Thanks:** Echo Music, Metrolist, InnerTune, Vivi Music, ArchiveTune, Better Lyrics, SimpMusic, NewPipeExtractor, and all open-source contributors whose GPL-3.0 work makes projects like this possible.

---

## Legal Disclaimer & License

**Ryno Music** is a free, open-source, non-commercial Android client distributed strictly for personal and educational use. Ryno Music does not host, store, or distribute copyrighted audio files; all content is streamed from third-party public sources.

For repository inquiries or copyright/legal notices, please reach out via [GitHub Issues](https://github.com/ikykalok/Ryno-App/issues) on `ikykalok/Ryno-App`.

Licensed under the **[GNU General Public License v3.0](./LICENSE)**.
