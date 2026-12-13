<p align="center">
  English | <a href="README_ZH.md">简体中文</a>
</p>

<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/icon_dark_512.png" />
    <source media="(prefers-color-scheme: light)" srcset="docs/icon_light_512.png" />
    <img src="docs/icon_light_512.png" width="128" height="128" alt="Fuyao Color" />
  </picture>
</p>

<h1 align="center">Fuyao Color</h1>

<p align="center">
  A Material 3 image color picker for wide-gamut, perceptual, CSS, RAL, and Ultra HDR color inspection
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&amp;logoColor=white" alt="Android 8.0 or later">
  <img src="https://img.shields.io/badge/version-27.0.1-4F6B00" alt="Version 27.0.1">
  <img src="https://img.shields.io/badge/Kotlin-2.4.10-7F52FF?logo=kotlin&amp;logoColor=white" alt="Kotlin 2.4.10">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-AGPL--3.0--only-blue" alt="AGPL-3.0-only license"></a>
</p>

Fuyao Color imports an image through the Android system Photo Picker or camera, continuously samples its pixels, and presents the result through RGB color spaces, perceptual color models, CSS Color 4 syntax, CSS named colors, and nearest RAL references.

The app keeps the decoded image's color-space information visible instead of reducing every image to one display value. When the image, Android version, and display support it, Fuyao Color can also inspect Ultra HDR gain-map data and request HDR presentation.

Current release: **27.0.1** · Application ID **`ing.fuyaoskyrocket.colorpicker`**

## Project lineage

Fuyao Color is a substantial Kotlin and Jetpack Compose rewrite based on the behavior and reference data of the legacy **Color Picker 3.1** APK (`com.nauj27.android.colorpicker`, `versionCode` 20130326). It preserves the original project's purpose—selecting or capturing an image, sampling a touched point, displaying RGB/HEX values, and finding the nearest RAL reference—while rebuilding the product identity, architecture, interface, image pipeline, color processing, and adaptive behavior.

The original project was hosted at [Google Code: colorpicker](https://code.google.com/p/colorpicker/). Its historical package record remains available from the [F-Droid Archive](https://apt.izzysoft.de/fdroid/index/apk/com.nauj27.android.colorpicker?repo=archive), and the former package can still be referenced through its [Google Play URL](https://play.google.com/store/apps/details?id=com.nauj27.android.colorpicker). These historical links may no longer provide downloadable source code or an installable release.

Fuyao Color is licensed as a whole under the [GNU Affero General Public License v3 only](LICENSE) (`AGPL-3.0-only`). Material derived from or reconstructed from the GPL-3.0-only Color Picker baseline retains its upstream terms; the preserved license is stored at [LICENSES/GPL-3.0.txt](LICENSES/GPL-3.0.txt), with project lineage documented in [NOTICE](NOTICE).

## Features

### Image input and sampling

- Select an image with the Android system Photo Picker or capture one with the system camera, without broad storage permission.
- Hold and drag with one finger to sample pixels continuously. The sampling geometry keeps all four image edges reachable and clamps outlying touch positions to valid edge pixels.
- Pinch with two fingers to zoom and pan. Image rendering, pixel sampling, the droplet indicator, and the magnifier use the same viewport transform.
- Keep the sampling indicator away from the finger while showing the exact selected point on the image.
- Display a fixed magnifier together with labeled pixel coordinates, relative position, image dimensions, and source color-space summary.

### Color spaces and reference colors

- Inspect separate sRGB, Display P3, Rec.2020, and A98 RGB results instead of collapsing every sampled color into a single RGB space.
- Display HEX, RGB, HSL, generic CMYK, CIELAB, CIELCH, OKLab, OKLCH, and D50/D65 XYZ values.
- Generate CSS Color 4 `rgb()`, `hsl()`, `lab()`, `lch()`, `oklab()`, `oklch()`, and `color()` forms for sRGB, Display P3, Rec.2020, A98 RGB, and XYZ.
- Match all 148 opaque CSS named-color keywords. Exact 8-bit sRGB matches are identified directly; other samples use the nearest perceptual OKLab match and show the reference color's own HEX/RGB values.
- Find the nearest color in the retained RAL reference catalog and display the reference code, name, HEX, and RGB values.
- Switch among full-width scrollable color-space tabs and long-press any value row to copy it.

### Image and HDR inspection

- Inspect image resolution, pixel format, decoded color space, gamut, component range, transfer parameters, white point, and RGB primaries.
- Inspect Ultra HDR gain-map parameters on supported images and Android versions.
- Toggle HDR window presentation when the decoded image contains a gain map and the device supports HDR output.
- Continue sampling ordinary SDR and wide-gamut images when Ultra HDR is unavailable.

### Material 3 and adaptive behavior

- Native Material 3 components, semantic color roles, typography, and dynamic light/dark presentation.
- Compact portrait layout with a square image viewport and a larger scrollable result area.
- Dedicated landscape, tablet, and foldable layouts with bounded panes and folding-feature awareness.
- Edge-to-edge drawing with transparent system bars, including gesture-navigation layouts on HyperOS devices.
- A compact result header with the magnifier, aligned sampling metadata, and vertically arranged image-information and HDR actions.
- Independent vertical scrolling for color-value content and image-information sheets when their content exceeds the available window.
- Restore the selected image URI, sampled point, HDR choice, and zoom/pan viewport after Activity recreation.
- English and Simplified Chinese interface locales.

## Color and HDR boundaries

- Android color management first converts the sampled source color to D50 XYZ. CIELAB/CIELCH use D50; OKLab/OKLCH and D65 XYZ use the W3C Bradford chromatic-adaptation path.
- RGB-space `color()` coordinates retain converted floating-point components, including valid out-of-range values. HEX and RGB rows show clamped 8-bit values for their selected output space.
- HSL and generic CMYK are derived from the displayed sRGB result. CMYK is a mathematical screen-color approximation, not a printer-specific ICC conversion.
- CSS syntax follows [CSS Color Module Level 4](https://www.w3.org/TR/css-color-4/). The named-color catalog excludes transparent and system-dependent keywords and contains the specification's 148 opaque sRGB keywords.
- RAL matching uses the sampled sRGB result and a static reference catalog recovered from the supplied legacy APK. The displayed RAL HEX/RGB values belong to the nearest reference and are not exact equivalents of the sampled pixel.
- Ultra HDR inspection and HDR presentation require Android 14 (API 34) or later, an image containing a gain map, and an HDR-capable display.
- Numeric results describe the decoded image color. Actual screen appearance still depends on the source image, device display, Android color management, and HDR capability.

## Requirements

- Android 8.0 (API 26) or later.
- JDK 17.
- Android SDK Platform 37 for building.

## Usage

1. Tap **Gallery** to open the Android system Photo Picker, or tap **Camera** to capture a photo.
2. Hold and drag on the image with one finger to sample a color continuously.
3. Pinch with two fingers to zoom; move both fingers together to pan the enlarged image.
4. Use the sRGB, P3, BT.2020, A98, CIE, OKLab, XYZ, CSS, and RAL tabs to inspect related color values. Long-press a value to copy it.
5. Use the information-square action beside the sampling metadata to inspect image color parameters.
6. Use the HDR-viewfinder action to enable or disable HDR presentation when it is available.

## Build and install

Use JDK 17 and an Android SDK containing Platform 37.

~~~bash
./gradlew :app:assembleRelease
~~~

The Release APK is written to:

~~~text
app/build/outputs/apk/release/app-release.apk
~~~

Install it on a connected device with:

~~~bash
adb install -r app/build/outputs/apk/release/app-release.apk
~~~

### Signing and build variants

Copy `signing.properties.example` to the ignored project-root file `signing.properties`, then provide your own `storeFile`, `storePassword`, `keyAlias`, and `keyPassword`. When all four values are present, the canonical Release build uses that private key. Otherwise, it falls back to the local debug key only to keep local installation available; do not distribute that fallback artifact.

| Variant | Application ID | App label | Task | Intended use |
| :--- | :--- | :--- | :--- | :--- |
| Release | `ing.fuyaoskyrocket.colorpicker` | Fuyao Color | `:app:installRelease` | Canonical installable and publishable build when privately signed |
| Release Unsigned | `ing.fuyaoskyrocket.colorpicker.unsigned` | Fuyao Color Release Unsigned | `:app:assembleReleaseUnsigned` | Inspectable unsigned release output |
| Debug | `ing.fuyaoskyrocket.colorpicker.debug` | Fuyao Color Debug | `:app:installDebug` | Development installation |
| Debug Unsigned | `ing.fuyaoskyrocket.colorpicker.debug.unsigned` | Fuyao Color Debug Unsigned | `:app:assembleDebugUnsigned` | Inspectable unsigned development output |

Unsigned APKs cannot be installed directly. Shared Android Studio configurations for all four variants are stored in `.run/`.

## Technology

| Area | Main technologies |
| :--- | :---------------- |
| Language and build | Kotlin 2.4.10, Java 17, AGP 9.2.1, Gradle 9.6.1 |
| UI | Jetpack Compose, Material 3, Canvas, adaptive window layouts, edge-to-edge system bars |
| Image input | Android system Photo Picker, `ActivityResultContracts.TakePicture`, `FileProvider` |
| Image and color | `ImageDecoder`, `Bitmap`, Android `ColorSpace`, CSS Color 4 conversions, Ultra HDR gain-map APIs |
| State | ViewModel, `SavedStateHandle`, Compose state |
| Large-screen support | Jetpack WindowManager folding features |
| Release optimization | R8 code shrinking and Android resource shrinking |

## Architecture and performance

~~~text
System Photo Picker / Camera
             │
             ▼
      PhotoLoader + Bitmap decode
             │
             ▼
 ColorPickerViewModel ───── PhotoViewport transform
             │                       │
             ▼                       ▼
 ColorSampler + catalogs      Compose gesture/canvas layer
             │                       │
             └───────────────┬───────┘
                             ▼
              Reusable Material 3 components
~~~

Photo decoding and image metadata stay in the data layer. Sampling, color conversion, CSS matching, and RAL matching are focused domain functions. The ViewModel owns recoverable screen state, while composables render that state and forward user actions. The shared viewport transform keeps drawing and sampling aligned, and bounded result panes avoid nested unbounded scrolling on compact and landscape windows.

## Project layout

~~~text
app/
├── src/main/java/ing/fuyaoskyrocket/colorpicker/
│   ├── data/photo/                       Bitmap decoding and image metadata
│   ├── domain/color/                     Sampling, conversion, and color catalogs
│   ├── domain/model/                     Color, photo, and picker models
│   ├── platform/                         Android platform wrappers
│   ├── presentation/                     ViewModel and recoverable state
│   └── ui/                               Material 3 screens, components, viewport, and tokens
└── src/main/res/                         Localized strings, XML themes, and launcher assets
.run/                                     Shared Android Studio Gradle run configurations
gradle/                                   Gradle Wrapper configuration
signing.properties.example                Private-signing configuration template
README.md                                 English documentation
README_ZH.md                              Simplified Chinese documentation
CHANGELOG.md                              English release history
CHANGELOG_ZH.md                           Simplified Chinese release history
LICENSE                                   GNU AGPL v3 license text
LICENSES/GPL-3.0.txt                      Retained legacy GPLv3 license
NOTICE                                    Project lineage and modification notice
~~~

## Changelog

See [CHANGELOG.md](CHANGELOG.md) for the release-level differences from the original Color Picker 3.1 baseline.

## License

Fuyao Color is licensed under the [GNU Affero General Public License v3 only](LICENSE) (`AGPL-3.0-only`). Material derived from or reconstructed from the legacy Color Picker baseline remains subject to its retained GPL-3.0-only terms; see [LICENSES/GPL-3.0.txt](LICENSES/GPL-3.0.txt) and [NOTICE](NOTICE).

## AI-Assisted Development

Generative AI was used to assist with coding during the development of this project.

[![Vibe PR](https://raw.githubusercontent.com/fenxer/llm-things/main/stickers/vibe-pr.svg)](https://github.com/fenxer/llm-things/blob/main/stickers/vibe-pr.svg)
