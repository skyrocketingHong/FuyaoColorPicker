<p align="center">English · <a href="COLOR_AND_HDR_ZH.md">简体中文</a></p>

# Color Pipeline, HDR, and Architecture

## Color Conversion Rules and Boundaries

- **Chromatic adaptation**: Android color management first converts the sampled source pixel to D50 XYZ. CIELAB and CIELCH are computed directly in D50; OKLab, OKLCH, and D65 XYZ follow the W3C Bradford chromatic-adaptation path.
- **RGB spaces (`sRGB`, `Display P3`, `Rec.2020`, `A98 RGB`)**: CSS `color()` outputs keep full converted floating-point components, including valid out-of-range coordinates. HEX and integer RGB rows display clamped 8-bit values for the selected space.
- **HSL and CMYK**: Derived from the displayed sRGB result. CMYK is a generic mathematical approximation for screen colors, not an ICC profile conversion for a specific printer.
- **CSS Color 4**: Syntax follows [CSS Color Module Level 4](https://www.w3.org/TR/css-color-4/). The named-color matcher covers all 148 opaque sRGB keywords (excluding `transparent` and system color keywords). Exact 8-bit sRGB hits are flagged directly; all other samples match the nearest keyword in perceptual OKLab and display the reference keyword's own HEX/RGB values.
- **RAL matching**: Uses the sampled sRGB value against the static RAL catalog recovered from the legacy Color Picker 3.1 APK. Displayed RAL HEX/RGB values belong to the nearest RAL reference, not an exact match to the sampled pixel.
- **Ultra HDR**: Gain-map inspection and HDR window presentation require Android 14 (API 34)+, an image containing a gain map, and an HDR-capable display. Standard SDR and wide-gamut images continue working normally when Ultra HDR is unavailable.
- **Decoded values vs. on-screen appearance**: Displayed numbers describe the decoded pixel in its color space. What you actually see on screen still depends on the image, display panel, Android color management, and HDR support.

## Architecture and Data Flow

```text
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
```

- **Data layer (`data/photo/`)**: Handles `ImageDecoder` bitmap decoding and reads resolution, pixel format, color space, transfer parameters, white point, RGB primaries, and Ultra HDR gain-map metadata.
- **Domain layer (`domain/color/`, `domain/model/`)**: Pure functions for pixel sampling, color-space conversion, CSS Color 4 formatting, and CSS/RAL matching.
- **Presentation (`presentation/`)**: `ColorPickerViewModel` holds recoverable screen state (selected URI, sampled point, HDR toggle, zoom/pan viewport) via `SavedStateHandle` across Activity recreation.
- **UI (`ui/`)**: Shares one `PhotoViewportTransform` across rendering, touch sampling, droplet indicator, and magnifier so zoomed/panned picks stay pixel-accurate. Result panes and info sheets scroll independently without nested unbounded scroll containers on compact, landscape, or foldable windows.

## Technology Stack

| Layer | Technologies |
| --- | --- |
| Language and build | Kotlin 2.4.10, Java 17, AGP 9.2.1, Gradle 9.6.1, R8 code & resource shrinking |
| UI and layout | Jetpack Compose, Material 3, Canvas, Jetpack WindowManager folding features, edge-to-edge system bars |
| Image and color | Android Photo Picker, `ActivityResultContracts.TakePicture`, `FileProvider`, `ImageDecoder`, `Bitmap`, `ColorSpace`, Ultra HDR gain-map APIs |
| State | `ViewModel`, `SavedStateHandle`, Compose state |
