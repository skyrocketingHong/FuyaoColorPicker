<p align="center">English · <a href="README_ZH.md">简体中文</a></p>

<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/icon_dark_512.png" />
    <source media="(prefers-color-scheme: light)" srcset="docs/icon_light_512.png" />
    <img src="docs/icon_light_512.png" width="128" height="128" alt="Fuyao Color" />
  </picture>
</p>

<h1 align="center">Fuyao Color</h1>

<p align="center">
  An Android image color picker built with FuyaoUI. Inspect wide-gamut and perceptual colors, CSS Color 4 values, RAL matches, and Ultra HDR metadata.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&amp;logoColor=white" alt="Android 8.0+">
  <img src="https://img.shields.io/badge/version-27.0.5-4F6B00" alt="Version 27.0.5">
  <img src="https://img.shields.io/badge/Kotlin-2.4.21-7F52FF?logo=kotlin&amp;logoColor=white" alt="Kotlin 2.4.21">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-AGPL--3.0--only-blue" alt="AGPL-3.0-only"></a>
</p>

Fuyao Color picks pixels from any photo opened via the Android system Photo Picker or camera, keeping the image's decoded color space intact instead of collapsing everything into one display RGB value. On supported photos, devices, and Android versions, it also inspects Ultra HDR gain maps and toggles HDR window display.

Project version **27.0.5** · Application ID: `ing.fuyaoskyrocket.colorpicker`

## Features

- **Photo input and accurate sampling**: Opens photos through the Android Photo Picker or system camera without broad storage permissions. Drag with one finger to sample continuously (all four edges stay reachable, with the indicator offset away from your finger), or pinch/pan with two fingers while keeping drawing, sampling, and the fixed magnifier aligned.
- **Wide-gamut and perceptual values**: Displays separate sRGB, Display P3, Rec.2020, and A98 RGB results alongside HEX, RGB, HSL, generic CMYK, CIELAB/CIELCH, OKLab/OKLCH, and D50/D65 XYZ. Long-press any value row to copy it.
- **CSS Color 4 and RAL matching**: Generates CSS Color 4 `rgb()`, `hsl()`, `lab()`, `lch()`, `oklab()`, `oklch()`, and `color()` expressions, matches all 148 opaque CSS named colors (exact 8-bit sRGB or nearest perceptual OKLab), and finds the nearest RAL reference with code, name, HEX, and RGB.
- **Image metadata and Ultra HDR**: Inspects resolution, pixel format, decoded color space, transfer function, white point, RGB primaries, and Ultra HDR gain-map parameters, with an HDR presentation toggle when supported.
- **Adaptive UI**: FuyaoUI supplies 12 themes and shared settings. The compact title and sampler stay fixed while results scroll. Layouts adapt to portrait, landscape, tablets, and foldables using Jetpack WindowManager. The app preserves state across rotation and supports English and Simplified Chinese.

## Usage

1. Tap **Gallery** to pick an image via the system Photo Picker, or **Camera** to take one.
2. Touch and drag with one finger to sample pixels continuously.
3. Pinch with two fingers to zoom, and drag with two fingers to pan.
4. Switch tabs (`sRGB`, `P3`, `BT.2020`, `A98`, `CIE`, `OKLab`, `XYZ`, `CSS`, `RAL`) to read values; long-press any row to copy it.
5. Tap the info-square button beside the sampling metadata to inspect full image and color-space details.
6. Tap the HDR viewfinder button to toggle HDR display when the photo and device support it.

## Prerequisites and Build

Requires Android 8.0 (API 26)+ to run, and JDK 17 with Android SDK platforms 37.0 and 37.2 (Gradle 9.9.3, AGP 9.5.3, Kotlin 2.4.21) to build.

Place FuyaoUI 27.2.1 next to this checkout. Publish its local Maven artifacts before the first build and after library changes. If the artifacts already exist, skip the first command and pass `-PfuyaoRepository=<repository URI>` to the app build.

```bash
(cd ../FuyaoUI && ./gradlew :core:publishReleasePublicationToStagingRepository :ui:publishReleasePublicationToStagingRepository :liquidglass:publishReleasePublicationToStagingRepository)
./gradlew :app:assembleDebug
python3 - <<'PY'
import json, pathlib, subprocess
folder = pathlib.Path('app/build/outputs/apk/debug')
outputs = json.loads((folder / 'output-metadata.json').read_text())['elements']
apk = folder / next(item['outputFile'] for item in outputs if not item['filters'])
subprocess.run(['adb', 'install', '-r', apk], check=True)
PY
```

Use signed Beta APKs (the Gradle debug variant) for local development. Select Release explicitly for production builds. Pushes to `main`, `beta`, `beta/**` or `vY.M.P-beta…` tags build only signed, debuggable Beta APKs as Actions artifacts. Only stable `vY.M.P` tags enter the release workflow. Each channel provides four ABI splits and a universal APK.

### Signing and Variants

Copy `signing.properties.example` to `signing.properties` (Git-ignored) and fill in `storeFile`, `storePassword`, `keyAlias`, and `keyPassword`. If all four are set, `release` signs with your private keystore; otherwise it falls back to the local debug keystore only so local installs keep working (do not distribute debug-signed fallback APKs).

| Variant | Application ID | App label | Gradle task | Purpose |
| --- | --- | --- | --- | --- |
| Release | `ing.fuyaoskyrocket.colorpicker` | Fuyao Color | `:app:installRelease` | Standard release build (publishable when privately signed) |
| Beta | `ing.fuyaoskyrocket.colorpicker.beta` | Fuyao Color Beta | `:app:installDebug` | Local development |


### Release baseline checks

From the repository root, use the FuyaoUI revision pinned in the workflow. Sign in with GitHub CLI. The first command checks the latest stable release tag, both sets of assets and their SHA-256 manifest. After building signed Beta and Release APKs together, run the second command to check identities, build numbers, signatures and debug flags across ABIs.

```bash
python3 ../FuyaoUI/tools/android_ci.py baseline FuyaoColorPicker .
python3 ../FuyaoUI/tools/android_ci.py check FuyaoColorPicker . both
```

The minor version selects the release letter (0 = A, 25 = Z, 26 = AA). Correcting the letter preserves patch numbering. Require a strictly higher versionCode for each package ID. On failure, stop publication and keep the local counter. After publication, verify the certificates and asset digests, then append `--write` to the first command. Review and commit the four fields for version, build number, counter and versionCode. A tag or a local build alone cannot establish a release baseline.

## Project Structure

| Path | Description |
| --- | --- |
| `app/src/main/java/.../data/photo/` | `ImageDecoder` bitmap loading and image/HDR metadata extraction |
| `app/src/main/java/.../domain/color/` | Pixel sampling, color-space conversions, CSS named colors, and RAL catalog |
| `app/src/main/java/.../domain/model/` | Color, photo, and picker data models |
| `app/src/main/java/.../platform/` | Android platform and edge-to-edge system bar wrappers |
| `app/src/main/java/.../presentation/` | `ColorPickerViewModel` and recoverable viewport/picker state |
| `app/src/main/java/.../ui/` | FuyaoUI screens, adaptive/foldable layouts, gestures, canvas, and tokens |
| `app/src/main/res/` | English / Simplified Chinese strings, themes, and launcher icons |
| `docs/` | App icons and color/HDR technical reference |
| `.run/`, `signing.properties.example` | Shared Android Studio run configs and signing template |

## Related Documentation

- [Color Pipeline, HDR, and Architecture](docs/COLOR_AND_HDR.md) ([简体中文](docs/COLOR_AND_HDR_ZH.md)) — Color-space math, chromatic adaptation, CSS/RAL matching rules, Ultra HDR requirements, and data flow
- [Changelog](CHANGELOG.md) ([简体中文](CHANGELOG_ZH.md)) — Release-level changes from the Color Picker 3.1 baseline

## Provenance and License

Fuyao Color is a Kotlin and Jetpack Compose rewrite based on the behavior and reference data of the legacy **Color Picker 3.1** APK (`com.nauj27.android.colorpicker`, `versionCode` 20130326). Historical links for the original project: [Google Code](https://code.google.com/p/colorpicker/), [F-Droid Archive](https://apt.izzysoft.de/fdroid/index/apk/com.nauj27.android.colorpicker?repo=archive), and [Google Play](https://play.google.com/store/apps/details?id=com.nauj27.android.colorpicker) (these archival URLs may no longer host downloadable source or APKs).

Fuyao Color is licensed as a whole under [AGPL-3.0-only](LICENSE). Material derived or reconstructed from the GPL-3.0-only Color Picker 3.1 baseline keeps its upstream license terms in [LICENSES/GPL-3.0.txt](LICENSES/GPL-3.0.txt) and lineage notes in [NOTICE](NOTICE).

## AI-Assisted Development

This project was developed with assistance from generative AI.

[![Vibe PR](https://raw.githubusercontent.com/fenxer/llm-things/main/stickers/vibe-pr.svg)](https://github.com/fenxer/llm-things/blob/main/stickers/vibe-pr.svg)
