# Ryno Music Design System (`v1.4.17`)

This document defines the visual language, theme architecture, motion physics, and preserved layout conventions of **Ryno Music** (`com.ikykalok.RynoMusic`).

---

## 1. Visual Philosophy

Ryno Music combines **Material 3 Expressive** foundations and Android 12+ **Dynamic Color** with curated editorial and monochrome themes, responsive 60–120 FPS custom Compose motion, and predictable, clutter-free player ergonomics.

---

## 2. Theme System (`Theme & Colours`)

Ryno Music ships **9 Theme Mode cards** arranged in a uniform 2-column grid in [`ThemeScreen.kt`](app/src/main/kotlin/com/ikykalok/RynoMusic/ui/screens/settings/ThemeScreen.kt):

| Theme Mode | Visual Identity |
| :--- | :--- |
| **NOTHING / NOTHING LIGHT** | Monochrome OLED black / pure white canvas with hardware **Nothing DotMatrix** uppercase display headers, `1.dp` dotted/solid hairline borders, pill switches, and `#D71921` red accents. |
| **Follow system / Light / Dark / AMOLED** | Material 3 Expressive palette powered by Android 12+ Dynamic Color (`DefaultThemeColor` seed `0xFFED5564` fallback via `materialKolor`), with pure `#000000` AMOLED option and optional custom HSV accent color. |
| **NoType** *(7th grid slot)* | Warm ivory paper (`#EFEADF`) in light mode, `#1E1D1A` charcoal ink in dark mode, **Fjord Green (`#034F46`) / Night Teal (`#4FB3A2`)** accents, bundled **`Special Elite`**, **`EB Garamond`**, **`Courier Prime`**, and **`Figtree`** typography, hairline borders (`1.dp`), and locked Dynamic palette protection. |
| **Monochrome / Monochrome OLED** | Pure neutral grayscale high-contrast surface system (`PaletteStyle.Monochrome`). |

### Liquid Glass Support (Android 12+)
For standard Material/Dynamic modes, users can opt into **Liquid Glass** (`Modifier.liquidGlass()`) on the Player, MiniPlayer, and Bottom Navigation Bar (`RENDER_EFFECT` blur with `applyEdgeEffects` on pills and `elevation = 0.dp` flat integration). Nothing and NoType automatically lock out glass overlays to preserve crisp editorial edges.

---

## 3. Organic Ink-Wipe Theme Transition & Toggle Squash

### Organic Ink-Wipe Reveal (`InkWipeTransition.kt`)
- **All-Theme Coverage:** Triggers seamlessly across every theme switch (`NOTHING`, `NOTHING LIGHT`, `Follow system`, `Light`, `Dark`, `AMOLED`, `NoType`, `Monochrome`, `Monochrome OLED`).
- **Tap-Origin Expansion:** `Modifier.captureTapOriginInRoot` records the exact finger-down root coordinate `(x, y)` on each theme card.
- **Fluid Irregular Frontier:** Captures the outgoing theme frame via `GraphicsLayer.toImageBitmap()`, holds briefly (~24ms) so DataStore recomposition settles cleanly underneath, and carves an expanding multi-harmonic spline ink blot + 14 scattered satellite droplets (`ClipOp.Difference`) over `1500ms` (`CubicBezierEasing(0.25f, 0.82f, 0.38f, 1f)`).
- **Double-Tap & Memory Safety:** Rapidly switching mid-animation cancels cleanly, detaches the snapshot before frame-synchronized `Bitmap.recycle()`, and drops safely to `applyChange()` when toggled off.

### Theme Transition Controls (`Theme & Colours`)
- **Ink Wipe Transition Switch (`SquashSwitch`):** Built-in **Toggle Squash** physics pairing leading/trailing spring progress so the thumb horizontally elongates while sliding across the track and squashes softly before settling into a circle.
- **Transition Speed Slider:** Smooth `0.1s`–`5.0s` range in `0.1s` steps (default **`1.5s`**), animated cleanly via `AnimatedVisibility`.

---

## 4. Signature Ryno UI Decisions (Preserved)

1. **Classic Stable 4-Item Bottom Navigation Bar:**
   - Fixed pill bar with **`Home`**, **`Search`**, **`Library`**, and **`...` (More options)**.
   - **No** scroll-collapse shrinking animation on the bottom bar.
   - **`More options` sheet:** Contains `AI Hub`, `Shuffle`, and `Podcast` — **no** duplicate `Recognition` item.
2. **Top App Bar Placement:**
   - **Recognize Music** microphone icon sits directly in the Top App Bar to the **left of Listen Together**.
   - **Profile avatar** keeps a clean boundary with the story red circle removed.
3. **Classic MiniPlayer & Expanded Player:**
   - Classic stable MiniPlayer bar with crisp artwork, title/artist marquee, and playback controls.
   - Full Player features the top centered **`Now Playing`** + dynamic playlist/song subtitle header above artwork, **Best Part** jump pill, and bottom **`Song / Video / Lyrics / Queue`** controls.
4. **Song Share Cards & Unified Share Dialog:**
   - Minimal chooser (`SongShareOptionsDialog`) offering **Share as card** (9:16 ambient gradient card exportable as crisp **PNG** or looping **GIF**) and **Share as URL**.
5. **58+ Uncropped Square App Icons & Appearance Live Previews:**
   - Appearance Settings cards provide live theme/font previews and a high-performance icon picker featuring the official default Ryno Music icon, 58 uncropped `1:1` square icons, and Gallery custom icon shortcuts.
