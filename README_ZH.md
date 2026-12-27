<p align="center"><a href="README.md">English</a> · 简体中文</p>

<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/icon_dark_512.png" />
    <source media="(prefers-color-scheme: light)" srcset="docs/icon_light_512.png" />
    <img src="docs/icon_light_512.png" width="128" height="128" alt="Fuyao Color" />
  </picture>
</p>

<h1 align="center">Fuyao Color</h1>

<p align="center">
  基于 FuyaoUI 的 Android 图片取色器，支持广色域、感知色彩、CSS Color 4、RAL 参考色与 Ultra HDR 参数查看。
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&amp;logoColor=white" alt="Android 8.0+">
  <img src="https://img.shields.io/badge/version-27.0.5-4F6B00" alt="版本 27.0.5">
  <img src="https://img.shields.io/badge/Kotlin-2.4.21-7F52FF?logo=kotlin&amp;logoColor=white" alt="Kotlin 2.4.21">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-AGPL--3.0--only-blue" alt="AGPL-3.0-only"></a>
</p>

Fuyao Color 通过 Android 系统 Photo Picker 或系统相机导入图片并实时采样像素，保留解码后的原始色彩空间，不把所有图片压成单一显示 RGB。只要图片、系统和屏幕支持，还能查看 Ultra HDR 增益图参数并切换 HDR 窗口显示。

当前版本：**27.0.5** · 应用 ID：`ing.fuyaoskyrocket.colorpicker`

## 功能

- **无宽泛权限取图与精准取色**：调用系统 Photo Picker 或系统相机导入图片。单指按住滑动即可连续取色（四条边缘像素都能碰到，指示水滴自动避开手指）；双指捏合缩放和平移时，图片、取色点和固定放大镜保持同一视口坐标。
- **广色域与感知色彩**：分别给出 sRGB、Display P3、Rec.2020 和 A98 RGB 数值，同时提供 HEX、RGB、HSL、通用 CMYK、CIELAB/CIELCH、OKLab/OKLCH 与 D50/D65 XYZ，长按任意色值行即可复制。
- **CSS Color 4 与 RAL 匹配**：输出 CSS Color 4 的 `rgb()`、`hsl()`、`lab()`、`lch()`、`oklab()`、`oklch()` 和 `color()` 语法；匹配全部 148 个不透明 CSS 命名色（8 位 sRGB 精确匹配或 OKLab 最近似）；查找最近似 RAL 参考色并显示编号、名称、HEX 与 RGB。
- **图片元数据与 Ultra HDR**：查看分辨率、像素格式、解码色彩空间、传递函数、白点、RGB 原色坐标以及 Ultra HDR 增益图参数，支持在可用时开关 HDR 显示。
- **自适应界面**：FuyaoUI 提供 12 套主题和统一设置。取色区与小标题固定，结果独立滚动。针对竖屏、横屏、平板和折叠屏（Jetpack WindowManager）提供独立布局，旋转屏幕自动恢复状态，支持简体中文和英文。

## 使用方法

1. 点**相册**调用系统 Photo Picker 选图，或点**拍照**用系统相机拍摄。
2. 单指按住图片滑动，连续采样像素。
3. 双指捏合缩放，双指同向拖动平移放大后的图片。
4. 切换 `sRGB`、`P3`、`BT.2020`、`A98`、`CIE`、`OKLab`、`XYZ`、`CSS`、`RAL` 标签查看色值，长按任意行复制。
5. 点取样信息旁的信息方框按钮查看完整图片和色彩空间参数。
6. 图片与设备支持时，点 HDR 取景框按钮切换 HDR 显示。

## 环境要求与构建

运行需要 Android 8.0（API 26）及以上；构建需要 JDK 17 与 Android SDK Platform 37.0、37.2（Gradle 9.9.3、AGP 9.5.3、Kotlin 2.4.21）。

将 FuyaoUI 27.2.1 与本仓库放在同一父目录。首次构建或修改公共库后，先生成本地 Maven 制品，再构建应用。如果已有这组制品，可跳过第一条命令，在应用构建时用 `-PfuyaoRepository=<仓库 URI>` 指定位置。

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

本地默认打包签名 Beta（Gradle 的 debug 变体），仅按明确要求或正式发布流程构建 Release。推送到 `main`、`beta`、`beta/**` 或推送 `vY.M.P-beta…` 标签时，GitHub Actions 仅打包可调试的签名 Beta，产物保存在 Actions，不创建 Release。只有正式版本标签 `vY.M.P` 进入发布流程。 各渠道提供四个 ABI 包和一个通用包。

### 签名与构建变体

将 `signing.properties.example` 复制为被 Git 忽略的 `signing.properties`，填入自己的 `storeFile`、`storePassword`、`keyAlias` 和 `keyPassword`。四项齐全时，`release` 使用私钥签名；缺失时仅为了方便本机安装回退到 debug 密钥，不要对外分发这种回退包。

| 变体 | 应用 ID | 应用名称 | Gradle 任务 | 用途 |
| --- | --- | --- | --- | --- |
| Release | `ing.fuyaoskyrocket.colorpicker` | Fuyao Color | `:app:installRelease` | 标准 Release 包（配置私钥后可发布） |
| Beta | `ing.fuyaoskyrocket.colorpicker.beta` | Fuyao Color Beta | `:app:installDebug` | 本地开发安装 |


### 发布基线校验

在仓库根目录使用工作流固定的 FuyaoUI 版本。用 GitHub CLI 登录后，第一条命令读取最近一次正式发布的标签、两种渠道的附件及 SHA-256 清单。完成同一批签名 Beta 和 Release 构建后，运行第二条命令核对各 ABI 的包名、构建号、签名和调试状态。

```bash
python3 ../FuyaoUI/tools/android_ci.py baseline FuyaoColorPicker .
python3 ../FuyaoUI/tools/android_ci.py check FuyaoColorPicker . both
```

次版本号决定正式构建字母（0 对应 A，25 对应 Z，26 对应 AA）。校正字母时保留补丁序号。按包名分别检查 versionCode 严格递增。核验不通过时停止发布，保留本地计数器。新版本正式发布后，确认签名和附件摘要，再给第一条命令追加 `--write`，复查版本、构建号、累计计数和安装版本码的差异后提交。单独的标签或试包不能作为发布回执。

## 仓库结构

| 路径 | 说明 |
| --- | --- |
| `app/src/main/java/.../data/photo/` | `ImageDecoder` 解码与图片、HDR 元数据读取 |
| `app/src/main/java/.../domain/color/` | 像素采样、色彩空间换算、CSS 命名色与 RAL 色表 |
| `app/src/main/java/.../domain/model/` | 颜色、图片与取色器数据模型 |
| `app/src/main/java/.../platform/` | Android 平台封装与 Edge-to-Edge 系统栏处理 |
| `app/src/main/java/.../presentation/` | `ColorPickerViewModel` 与可恢复的视口及取色状态 |
| `app/src/main/java/.../ui/` | FuyaoUI 页面、自适应/折叠屏布局、手势、画布与设计 Token |
| `app/src/main/res/` | 中英文字符串、主题与桌面图标资源 |
| `docs/` | 应用图标与色彩/HDR 技术说明 |
| `.run/`、`signing.properties.example` | Android Studio 共享运行配置与签名模板 |

## 相关文档

- [色彩管线、HDR 与架构说明](docs/COLOR_AND_HDR_ZH.md)（[English](docs/COLOR_AND_HDR.md)）——色彩换算路径、色适应、CSS/RAL 匹配规则、Ultra HDR 条件与数据流
- [更新日志](CHANGELOG_ZH.md)（[English](CHANGELOG.md)）——相对旧版 Color Picker 3.1 基线的版本变更

## 来源与许可

Fuyao Color 基于旧版 **Color Picker 3.1** APK（`com.nauj27.android.colorpicker`，`versionCode` 20130326）的行为与参考色表，使用 Kotlin 和 Jetpack Compose 重新编写。原项目历史归档链接：[Google Code](https://code.google.com/p/colorpicker/)、[F-Droid Archive](https://apt.izzysoft.de/fdroid/index/apk/com.nauj27.android.colorpicker?repo=archive) 与 [Google Play](https://play.google.com/store/apps/details?id=com.nauj27.android.colorpicker)（这些历史链接可能已不再提供源码或安装包）。

项目整体遵循 [AGPL-3.0-only](LICENSE) 开源许可。源自或依据旧版 GPL-3.0-only Color Picker 3.1 重建的材料继续保留上游条款，见 [LICENSES/GPL-3.0.txt](LICENSES/GPL-3.0.txt) 与 [NOTICE](NOTICE)。

## AI 辅助开发

本项目在开发过程中使用生成式 AI 协助编码。

[![Vibe PR](https://raw.githubusercontent.com/fenxer/llm-things/main/stickers/vibe-pr.svg)](https://github.com/fenxer/llm-things/blob/main/stickers/vibe-pr.svg)
