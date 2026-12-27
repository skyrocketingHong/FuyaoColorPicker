English | [简体中文](./CHANGELOG_ZH.md)

# Changelog

Format based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

## 27.0.5 (2026-12-27)

### Fixed

- Settings use the shared title and back transitions. Color space tabs follow the same motion preference as the other Fuyao apps.
- Correct local build numbering so Android can upgrade from the last stable release without a version downgrade.

## 27.0.4 (2026-12-27)

### Improved

- Improved settings transitions. Related controls expand and collapse as you change back animations and toolbar glass options. The sampling area and color calculations are unchanged.

[Full changelog](https://github.com/skyrocketingHong/FuyaoColorPicker/blob/v27.0.4/CHANGELOG.md)

## 27.0.3 (2026-12-27)

### Added

- Choose Mochi among 12 design styles. Each name now includes a short description of its colors, layout or interactions.
- Added five layered launcher icons including the classic eyedropper. Preview icons and splash animations before switching.

### Improved

- Refined highlights and press feedback on glass toolbar buttons. The sampler stays fixed and the lenses exclude the image being sampled.
- Aligned preference rows, dropdown options and slider labels. Long text wraps to fit the available width.

[Full changelog](https://github.com/skyrocketingHong/FuyaoColorPicker/blob/v27.0.3/CHANGELOG.md)

## 27.0.2 (2026-12-24)

- Beta builds install alongside Release and keep debugging and crash reporting enabled. About shows the product version and installed build number.

## 27.0.1 (2026-12-13)

### Changed

- Updated the launcher icon with light and dark backgrounds and a new monochrome layer for themed icons. The About dialog now shows the full-color artwork.
- Updated the Google Play icon asset and added light and dark icons to both READMEs.

## 27.0 (2026-08-14)

Fuyao Color is a substantial rewrite of the original Color Picker 3.1 baseline (`com.nauj27.android.colorpicker`, `versionCode` 20130326), preserving image selection or capture, touched-point sampling, RGB/HEX output, and nearest-RAL lookup while rebuilding the product, architecture, interface, and color workflow around current Android and Material 3 capabilities.

### Added

- Added image import through the Android system Photo Picker and photo capture through the system camera and `FileProvider`, without broad storage permissions.
- Added continuous one-finger pixel sampling, an offset droplet indicator, edge-aware clamping, and a fixed magnifier with labeled pixel coordinates, relative position, image dimensions, and source color-space summary.
- Added compatible two-finger zooming and panning with one shared viewport transform for image rendering, gestures, indicators, magnification, and pixel sampling.
- Added separate sRGB, Display P3, Rec.2020, and A98 RGB results instead of collapsing every sampled color into one RGB space.
- Added HEX, RGB, HSL, generic CMYK, CIELAB, CIELCH, OKLab, OKLCH, and D50/D65 XYZ representations.
- Added CSS Color 4 `rgb()`, `hsl()`, `lab()`, `lch()`, `oklab()`, `oklch()`, and `color()` output for sRGB, Display P3, Rec.2020, A98 RGB, and XYZ.
- Added all 148 opaque CSS named colors, distinguishing exact 8-bit sRGB matches from nearest perceptual OKLab matches and showing the reference color's own HEX/RGB values.
- Added image resolution, pixel format, color space, gamut, component range, transfer parameters, white point, RGB primaries, display mode, and Ultra HDR gain-map inspection.
- Added Ultra HDR presentation control on supported Android 14+ devices, images, and displays while retaining SDR and wide-gamut operation elsewhere.
- Added full-width scrollable color-space tabs, long-press value copying, and a dedicated nearest-RAL result with the matched reference's code, name, HEX, and RGB.
- Added Material 3 light/dark presentation, edge-to-edge drawing, portrait and landscape layouts, foldable-aware layouts, and bounded scrolling for result panes and image-information sheets.
- Added state restoration for the selected image URI, sampled point, HDR choice, and zoom/pan viewport across Activity recreation.
- Added English and Simplified Chinese application locales.
- Added dedicated Release, Release Unsigned, Debug, and Debug Unsigned identities, plus private signing through an ignored `signing.properties` file.

### Changed

- Renamed the product from Color Picker to Fuyao Color and changed the publication application ID from `com.nauj27.android.colorpicker` to `ing.fuyaoskyrocket.colorpicker`.
- Adopted version 27.0 and raised the minimum supported platform from Android 2.2 to Android 8.0 while targeting API 37.
- Rebuilt the application around Kotlin 2.4.10, Java 17, AGP 9.2.1, Jetpack Compose, Material 3, ViewModel state, Android color management, and Jetpack WindowManager.
- Replaced the legacy gallery and camera integration with Activity Result APIs, the system Photo Picker, and scoped URI sharing.
- Reorganized image decoding, platform integration, color conversion, sampling, state, gestures, adaptive layout, and reusable UI into focused data, domain, platform, presentation, and UI packages.
- Extended the original RGB/HEX output into explicit wide-gamut and perceptual representations while preserving nearest-RAL matching as an approximation with clearly separated sampled and reference values.
- Replaced the legacy About content with Fuyao Color project information, the original Color Picker links, and the applicable AGPL-3.0-only and GPL-3.0-only notices.
- Licensed Fuyao Color as a whole under AGPL-3.0-only while retaining the upstream GPL-3.0-only license and attribution for Color Picker-derived or reconstructed material.
- Updated the application, adaptive, and monochrome launcher branding for Fuyao Color.
