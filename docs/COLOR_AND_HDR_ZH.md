<p align="center"><a href="COLOR_AND_HDR.md">English</a> · 简体中文</p>

# 色彩管线、HDR 与架构说明

## 色彩换算规则与边界

- **色适应路径**：Android 色彩管理先把采样像素转到 D50 XYZ。CIELAB 和 CIELCH 直接基于 D50 计算；OKLab、OKLCH 和 D65 XYZ 走 W3C Bradford 色适应路径。
- **RGB 空间（`sRGB`、`Display P3`、`Rec.2020`、`A98 RGB`）**：CSS `color()` 保留换算后的完整浮点分量（包含规范允许的越界值）；HEX 和整数 RGB 行显示当前目标空间钳制后的 8 位值。
- **HSL 与 CMYK**：由当前显示的 sRGB 结果推导。这里的 CMYK 只是面向屏幕色的通用数学近似，不是针对某台印刷机 ICC 配置的分色结果。
- **CSS Color 4**：语法遵循 [CSS Color Module Level 4](https://www.w3.org/TR/css-color-4/)。命名色表收录规范中全部 148 个不透明 sRGB 关键字（不含 `transparent` 和系统颜色关键字）。8 位 sRGB 完全相同时标记为精确匹配，其余按 OKLab 感知距离找最近似命名色，并同时列出该参考色自身的 HEX/RGB。
- **RAL 匹配**：用采样得到的 sRGB 查旧版 Color Picker 3.1 APK 保留下来的静态 RAL 色表。展示的 RAL HEX/RGB 是该参考色自身的值，不一定和采样像素完全一致。
- **Ultra HDR**：读取增益图参数和开启 HDR 窗口展示需要 Android 14（API 34）及以上、图片本身带增益图，且设备屏幕支持 HDR。条件不满足时，普通 SDR 与广色域图片照常取色。
- **解码数值与肉眼观感**：数值反映的是解码后像素在对应色彩空间里的值；屏幕最终观感仍受原图、面板特性、Android 色彩管理和 HDR 能力影响。

## 架构与数据流

```text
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
```

- **数据层（`data/photo/`）**：通过 `ImageDecoder` 解码图片，提取分辨率、像素格式、色彩空间、传递参数、白点、RGB 原色坐标以及 Ultra HDR 增益图元数据。
- **领域层（`domain/color/`、`domain/model/`）**：负责像素采样、色彩空间转换、CSS Color 4 格式化以及 CSS/RAL 色表匹配。
- **状态层（`presentation/`）**：`ColorPickerViewModel` 结合 `SavedStateHandle` 保存已选图片 URI、取色点、HDR 开关和缩放/平移视口，Activity 重建后自动恢复。
- **界面层（`ui/`）**：图片绘制、手势采样、水滴指示和放大镜共用同一份 `PhotoViewportTransform`，缩放和平移后像素坐标依然对齐。色值列表和图片信息弹窗各自独立滚动，避免紧凑屏、横屏和折叠屏出现嵌套无限高度滚动问题。

## 技术栈

| 模块 | 主要技术 |
| --- | --- |
| 语言与构建 | Kotlin 2.4.10、Java 17、AGP 9.2.1、Gradle 9.6.1、R8 代码与资源压缩 |
| 界面与布局 | Jetpack Compose、Material 3、Canvas、Jetpack WindowManager 折叠特征、Edge-to-Edge 系统栏 |
| 图片与色彩 | Android Photo Picker、`ActivityResultContracts.TakePicture`、`FileProvider`、`ImageDecoder`、`Bitmap`、`ColorSpace`、Ultra HDR 增益图 API |
| 状态管理 | `ViewModel`、`SavedStateHandle`、Compose State |
