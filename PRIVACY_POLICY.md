# Privacy Policy — Ryno Music

**Last Updated:** December 25, 2026  
**Application:** Ryno Music (`com.ikykalok.RynoMusic`) — v1.4.17  
**Maintainer:** Alok ([@ikykalok](https://github.com/ikykalok)) · [https://music.itsalok.in](https://music.itsalok.in)

---

## 1. Core Privacy Promise

**Ryno Music** is built around user privacy and local ownership:

- **Zero Developer Analytics or Tracking Servers:** The developer does not collect, log, rent, or sell your listening history, search queries, playlists, account credentials, or personal device data. The default FOSS build contains **zero** Firebase Analytics, **zero** Crashlytics telemetry, and **zero** advertising SDKs.
- **Zero Ads:** Ryno Music is 100% free and ad-free.
- **Local-First Storage:** Your playlists, listening history, downloaded tracks, lyrics edits, Equalizer/Audio Lab presets, theme choices, and **Ryno Wrapped** analytics are stored **locally on your Android device** inside the app's private storage and Room database.

---

## 2. Permissions Declared & Why They Are Used

Every permission declared in `AndroidManifest.xml` serves a specific user-facing function:

| Permission | Purpose & Scope |
| :--- | :--- |
| **`INTERNET` / `ACCESS_NETWORK_STATE` / `ACCESS_WIFI_STATE` / `CHANGE_WIFI_MULTICAST_STATE`** | Streams audio, artwork, lyrics, and metadata from third-party sources and checks GitHub Releases for app updates. |
| **`RECORD_AUDIO` / `FOREGROUND_SERVICE_MICROPHONE`** | Used **strictly on demand** when you explicitly tap the **Recognize Music** microphone icon. Audio snippets are never recorded passively or in the background. |
| **`POST_NOTIFICATIONS`** | Shows Android media playback controls, download/update progress, and optional on-device **2026–2027 India Festivals & Special Days** greetings (computed locally from an embedded calendar with zero network calls). Permission is requested explicitly on Android 13+. |
| **`READ_MEDIA_AUDIO` / `READ_EXTERNAL_STORAGE`** | Reads local audio files for offline playback, custom Ringtone Trimmer exports, Share Card media exports, and Gallery custom app-icon selection. |
| **`BLUETOOTH_CONNECT` / `BLUETOOTH` / `BLUETOOTH_ADMIN` (API ≤ 30)** | Reads Bluetooth audio connection/codec state to display hardware info, support headset/car media controls, and enable optional Bluetooth resume / Android Auto integration. |
| **`FOREGROUND_SERVICE` / `FOREGROUND_SERVICE_MEDIA_PLAYBACK` / `FOREGROUND_SERVICE_DATA_SYNC` / `WAKE_LOCK`** | Keeps audio playback, background Mix analysis, and offline downloads running smoothly when the screen is off. |
| **`RECEIVE_BOOT_COMPLETED`** | Re-arms the battery-efficient daily WorkManager festive greeting check after device reboots or app updates. |
| **`ACCESS_COARSE_LOCATION` / `ACCESS_FINE_LOCATION`** | Declared optionally (`location.gps` not required) for hardware/Wi-Fi state or optional visual overlays if enabled; Ryno Music never collects or transmits GPS coordinates to any developer server. |
| **`WRITE_SETTINGS`** | Used solely when you explicitly confirm setting a trimmed audio clip as your device ringtone in the **Ringtone Trimmer**. |
| **`REQUEST_INSTALL_PACKAGES`** | Allows launching the Android package installer if you download an official APK update through the in-app updater. |

---

## 3. Third-Party Services & Network Connections

When you use streaming, discovery, lyrics, or optional sync features, your device communicates **directly** with those respective third-party services under their own privacy policies:

- **YouTube / YouTube Music:** Audio streams, metadata, search results, and optional authenticated Google/YouTube Music library sync (using your locally stored session tokens only when signed in).
- **Spotify (Optional):** Only used if you choose to connect your Spotify account in Settings to import or view your Spotify playlists and liked songs. Tokens stay stored locally on-device and can be cleared anytime via Settings or **Troubleshoot**.
- **Lyrics & Translation Providers:** Queries song title/artist/duration directly to enabled providers (**BetterLyrics**, **YouLyPlus**, **LRCLIB**, **KuGou**, **SimpMusic**, **Paxsenix**, and **Kilo** for optional lyrics translation — or your own custom AI provider key if configured).
- **Audio Extension & High-Quality Sources:** Optional built-in **High Quality (320kbps) Music** (`https://saavn.itsalok.in`), **JioSaavn**, **Monochrome FLAC**, or user-added custom extension URLs.
- **Apple Music Artwork (Optional):** Fetches looping Artist Video motion artwork when Artist Video is enabled.
- **In-App Update Checker:** Requests public release JSON from `https://api.github.com/repos/ikykalok/Ryno-App/releases/latest` (and `/releases`) to check whether a newer Ryno Music APK exists.

---

## 4. Data Control & Deletion

You remain in full control of your local data at all times:

- **Backup & Restore:** Export or restore your local database and preferences locally under `Settings → Backup & Restore`.
- **One-Tap Troubleshoot Reset:** Use `Settings → Troubleshoot` to clear stale Google/YouTube/Spotify sign-in sessions while preserving your local library and downloads.
- **Complete Removal:** Clearing Ryno Music app data in Android Settings or uninstalling the app permanently removes all local databases, preferences, cached artwork, and sign-in tokens from your device.

---

## 5. Children's Privacy & Policy Updates

Ryno Music does not knowingly collect personal data from children under 13 (as it operates without developer user accounts or tracking servers). Material updates to this policy will be published in `PRIVACY_POLICY.md` inside `ikykalok/Ryno-App` with an updated **Last Updated** date.

---

## 6. Contact

For privacy questions or repository concerns, contact maintainer **Alok (`@ikykalok`)** through:

- **GitHub Repository & Issues:** [https://github.com/ikykalok/Ryno-App](https://github.com/ikykalok/Ryno-App)
- **Official Website:** [https://music.itsalok.in](https://music.itsalok.in)
