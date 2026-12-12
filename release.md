# Ryno Music v1.4.12

A fast, clean, and modern Material 3 YouTube Music client for Android.

## What's New in v1.4.12
- **Smoothness & Lag Fixes:** Eliminated main-thread `runBlocking` and `WorkManager` startup blocking in `App.kt`, and converted the App Icon Picker to a `LazyColumn` with off-main-thread `Dispatchers.IO` icon decoding for instant, lag-free scrolling.
- **Permanent Official Release Signing:** Automated GitHub Actions release builds now sign every APK with the permanent official release certificate (`SHA-256` verified) so all future updates install directly over `v1.4.12+` without uninstalling.
- **Stability & UI Polish:** Preserves all 9 custom selectable app icons, cleaner More Options menu, and hardened launcher icon switching.

## Install / Update Note
- Installing **v1.4.12** establishes the permanent official release signature so every future update (`v1.4.13+`) upgrades seamlessly in-place with zero uninstall required.
