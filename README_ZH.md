<p align="center">
  <a href="README.md">English</a> | 简体中文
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
  用于查看广色域、感知色彩、CSS、RAL 与 Ultra HDR 信息的 Material 3 图片取色器
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&amp;logoColor=white" alt="Android 8.0 或更高版本">
  <img src="https://img.shields.io/badge/version-27.0.1-4F6B00" alt="版本 27.0.1">
  <img src="https://img.shields.io/badge/Kotlin-2.4.10-7F52FF?logo=kotlin&amp;logoColor=white" alt="Kotlin 2.4.10">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-AGPL--3.0--only-blue" alt="AGPL-3.0-only 许可证"></a>
</p>

Fuyao Color 通过 Android 系统 Photo Picker 或系统相机导入图片，连续采样图片像素，并以 RGB 色彩空间、感知色彩模型、CSS Color 4 语法、CSS 命名色和最近似 RAL 参考色展示结果。

应用会保留解码后图片的色彩空间信息，而不是把所有图片归并为一个显示值。当图片、Android 版本和显示设备均支持时，Fuyao Color 还可以读取 Ultra HDR 增益图参数并请求 HDR 展示。

当前版本：**27.0.1** · 应用 ID **`ing.fuyaoskyrocket.colorpicker`**

## 项目脉络

Fuyao Color 是基于旧版 **Color Picker 3.1** APK（`com.nauj27.android.colorpicker`，`versionCode` 20130326）的行为和参考数据进行的 Kotlin 与 Jetpack Compose 大幅重写。项目保留了选择或拍摄图片、获取触摸位置颜色、显示 RGB/HEX 以及查找最近似 RAL 参考色的原始用途，同时重新构建了产品标识、代码架构、界面、图片流程、色彩处理和自适应行为。

原项目曾托管于 [Google Code：colorpicker](https://code.google.com/p/colorpicker/)。其历史包记录仍可在 [F-Droid Archive](https://apt.izzysoft.de/fdroid/index/apk/com.nauj27.android.colorpicker?repo=archive) 查看，原包名对应的 [Google Play 链接](https://play.google.com/store/apps/details?id=com.nauj27.android.colorpicker) 也保留在此作为历史引用。这些历史链接目前可能已经无法提供可下载源码或可安装版本。

Fuyao Color 整体采用 [GNU Affero General Public License v3 only](LICENSE)（`AGPL-3.0-only`）。源自或依据 GPL-3.0-only 旧版 Color Picker 基准重建的材料继续保留上游条款；对应许可证存放于 [LICENSES/GPL-3.0.txt](LICENSES/GPL-3.0.txt)，项目来源与修改说明见 [NOTICE](NOTICE)。

## 核心功能

### 图片输入与取色

- 使用 Android 系统 Photo Picker 选择图片，或调用系统相机拍照，无需申请宽泛的存储权限。
- 单指按住并滑动可连续采样图片像素；取色几何保证图片四条边均可触达，并将超出位置钳制到有效的边缘像素。
- 双指捏合缩放和平移；图片绘制、像素采样、水滴指示和放大镜共用同一套视口变换。
- 将取色指示避开手指，同时在图片上明确显示实际选中的像素位置。
- 固定展示放大镜，以及带小标题的像素坐标、相对位置、图片尺寸和源色彩空间摘要。

### 色彩空间与参考色

- 分别展示 sRGB、Display P3、Rec.2020 和 A98 RGB 结果，不把所有采样颜色归并为单一 RGB 色彩空间。
- 展示 HEX、RGB、HSL、通用 CMYK、CIELAB、CIELCH、OKLab、OKLCH 与 D50/D65 XYZ 数值。
- 生成 CSS Color 4 的 `rgb()`、`hsl()`、`lab()`、`lch()`、`oklab()`、`oklch()`，以及 sRGB、Display P3、Rec.2020、A98 RGB 和 XYZ 的 `color()` 形式。
- 匹配全部 148 个不透明 CSS 命名色。8 位 sRGB 完全相同时标记为精确对应，其他采样结果按 OKLab 感知距离查找最近似颜色，并显示参考色自身的 HEX/RGB。
- 在保留的 RAL 参考色表中查找最近似颜色，并显示参考色编号、名称、HEX 与 RGB。
- 通过占满整行的可滚动色彩空间 Tab 切换结果；长按任意色值即可复制。

### 图片与 HDR 参数

- 查看图片分辨率、像素格式、解码色彩空间、色域、通道范围、传递参数、白点和 RGB 原色坐标。
- 在支持的图片与 Android 版本上查看 Ultra HDR 增益图参数。
- 当解码图片包含增益图且设备支持 HDR 输出时，切换 HDR 窗口展示。
- Ultra HDR 不可用时，普通 SDR 与广色域图片仍可正常展示和取色。

### Material 3 与自适应交互

- 使用原生 Material 3 组件、语义颜色、字体层级和动态明暗主题。
- 紧凑竖屏使用正方形图片视口，并将更多高度留给可滚动色值区域。
- 横屏、平板和折叠屏使用独立的受约束布局，并识别折叠特征。
- 使用透明系统栏进行 Edge-to-Edge 绘制，适配包括 HyperOS 在内的全面屏手势布局。
- 结果区顶部紧凑展示放大镜、对齐的取样参数，以及竖排的图片信息和 HDR 操作。
- 色值内容和图片信息弹窗在超出窗口可用高度时均可独立纵向滚动。
- Activity 重建后恢复已选图片 URI、取色点、HDR 选择和缩放/平移视口。
- Fuyao Color 自身支持英文和简体中文界面。

## 色彩与 HDR 边界

- Android 色彩管理先将采样源颜色转换为 D50 XYZ。CIELAB/CIELCH 使用 D50；OKLab/OKLCH 与 D65 XYZ 使用 W3C Bradford 色适应路径。
- RGB 色彩空间的 `color()` 坐标保留转换后的浮点通道，包括规范允许的越界值；HEX 与 RGB 行显示所选输出空间钳制后的 8 位值。
- HSL 和通用 CMYK 由当前显示的 sRGB 结果推导。这里的 CMYK 是屏幕颜色的通用数学近似，不是针对具体印刷机 ICC 配置的转换。
- CSS 语法遵循 [CSS Color Module Level 4](https://www.w3.org/TR/css-color-4/)。命名色目录不包含透明色与依赖系统的关键字，共收录规范定义的 148 个不透明 sRGB 关键字。
- RAL 匹配使用采样后的 sRGB 结果，并基于从用户提供的旧版 APK 中恢复的静态参考色表。显示的 RAL HEX/RGB 属于最近似参考色，不是采样像素的精确等价值。
- Ultra HDR 参数读取与 HDR 展示需要 Android 14（API 34）及以上、包含增益图的图片和支持 HDR 的显示设备。
- 数值描述的是解码后的图片颜色；实际屏幕观感仍取决于源图片、设备屏幕、Android 色彩管理与 HDR 能力。

## 使用条件

- Android 8.0（API 26）或更高版本。
- JDK 17。
- 构建时需要 Android SDK Platform 37。

## 使用方式

1. 点击**相册**打开 Android 系统 Photo Picker，或点击**拍照**调用系统相机。
2. 在图片上单指按住并滑动，连续采样颜色。
3. 双指捏合缩放；两指同时移动可平移放大后的图片。
4. 使用 sRGB、P3、BT.2020、A98、CIE、OKLab、XYZ、CSS 与 RAL Tab 查看对应色值；长按色值即可复制。
5. 使用取样参数右侧的信息方框按钮查看图片色彩参数。
6. 在 HDR 可用时，使用 HDR 取景框按钮启用或关闭 HDR 展示。

## 构建与安装

请使用 JDK 17，以及包含 Platform 37 的 Android SDK。

~~~bash
./gradlew :app:assembleRelease
~~~

Release APK 输出路径：

~~~text
app/build/outputs/apk/release/app-release.apk
~~~

安装到已连接设备：

~~~bash
adb install -r app/build/outputs/apk/release/app-release.apk
~~~

### 签名与构建变体

将 `signing.properties.example` 复制为项目根目录下已被 Git 忽略的 `signing.properties`，再填写自己的 `storeFile`、`storePassword`、`keyAlias` 与 `keyPassword`。四项均存在时，标准 Release 会使用私钥签名；否则仅为保持本机安装可用而回退至 debug 密钥，不应分发该回退产物。

| 变体 | 应用 ID | 应用名称 | 任务 | 用途 |
| :--- | :--- | :--- | :--- | :--- |
| Release | `ing.fuyaoskyrocket.colorpicker` | Fuyao Color | `:app:installRelease` | 配置私钥后用于标准安装和发布 |
| Release Unsigned | `ing.fuyaoskyrocket.colorpicker.unsigned` | Fuyao Color Release Unsigned | `:app:assembleReleaseUnsigned` | 用于检查的未签名 Release 产物 |
| Debug | `ing.fuyaoskyrocket.colorpicker.debug` | Fuyao Color Debug | `:app:installDebug` | 开发安装 |
| Debug Unsigned | `ing.fuyaoskyrocket.colorpicker.debug.unsigned` | Fuyao Color Debug Unsigned | `:app:assembleDebugUnsigned` | 用于检查的未签名开发产物 |

未签名 APK 不能直接安装。四个变体对应的 Android Studio 共享运行配置存放在 `.run/`。

## 技术栈

| 范围 | 主要技术 |
| :--- | :------- |
| 语言与构建 | Kotlin 2.4.10、Java 17、AGP 9.2.1、Gradle 9.6.1 |
| UI | Jetpack Compose、Material 3、Canvas、自适应窗口布局、Edge-to-Edge 系统栏 |
| 图片输入 | Android 系统 Photo Picker、`ActivityResultContracts.TakePicture`、`FileProvider` |
| 图片与色彩 | `ImageDecoder`、`Bitmap`、Android `ColorSpace`、CSS Color 4 转换、Ultra HDR 增益图 API |
| 状态 | ViewModel、`SavedStateHandle`、Compose State |
| 大屏适配 | Jetpack WindowManager 折叠特征 |
| Release 优化 | R8 代码压缩和 Android 资源压缩 |

## 架构与性能

~~~text
系统 Photo Picker / 相机
             │
             ▼
      PhotoLoader + Bitmap 解码
             │
             ▼
 ColorPickerViewModel ───── PhotoViewport 视口变换
             │                       │
             ▼                       ▼
 ColorSampler + 色表          Compose 手势/Canvas 层
             │                       │
             └───────────────┬───────┘
                             ▼
              可复用 Material 3 组件
~~~

图片解码和图片参数读取归属数据层；像素采样、色彩转换、CSS 匹配和 RAL 匹配由聚焦的领域函数完成；ViewModel 保存可恢复的页面状态；Composable 负责渲染状态并分发用户操作。共享视口变换保证绘制与取色一致，受约束的结果面板避免紧凑窗口和横屏布局出现嵌套无限滚动问题。

## 项目结构

~~~text
app/
├── src/main/java/ing/fuyaoskyrocket/colorpicker/
│   ├── data/photo/                       Bitmap 解码与图片参数读取
│   ├── domain/color/                     像素采样、色彩转换与色表
│   ├── domain/model/                     颜色、图片与取色模型
│   ├── platform/                         Android 平台能力封装
│   ├── presentation/                     ViewModel 与可恢复状态
│   └── ui/                               Material 3 页面、组件、视口与设计 Token
└── src/main/res/                         本地化字符串、XML 主题与启动资源
.run/                                     Android Studio 共享 Gradle 运行配置
gradle/                                   Gradle Wrapper 配置
signing.properties.example                私钥签名配置模板
README.md                                 英文文档
README_ZH.md                              简体中文文档
CHANGELOG.md                              英文更新日志
CHANGELOG_ZH.md                           简体中文更新日志
LICENSE                                   GNU AGPL v3 许可证全文
LICENSES/GPL-3.0.txt                      保留的旧版 GPLv3 许可证
NOTICE                                    项目来源与修改说明
~~~

## 更新日志

版本级变化请参阅 [CHANGELOG_ZH.md](CHANGELOG_ZH.md)。该日志只汇总当前版本相对最初 Color Picker 3.1 基线的最终差异。

## 许可证

Fuyao Color 采用 [GNU Affero General Public License v3 only](LICENSE)（`AGPL-3.0-only`）。源自或依据旧版 Color Picker 基准重建的材料仍须保留其 GPL-3.0-only 条款，详见 [LICENSES/GPL-3.0.txt](LICENSES/GPL-3.0.txt) 和 [NOTICE](NOTICE)。

## AI 辅助开发

本项目在开发过程中使用生成式 AI 协助编码。

[![Vibe PR](https://raw.githubusercontent.com/fenxer/llm-things/main/stickers/vibe-pr.svg)](https://github.com/fenxer/llm-things/blob/main/stickers/vibe-pr.svg)
