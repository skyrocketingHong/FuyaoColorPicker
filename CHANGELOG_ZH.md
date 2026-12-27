[English](./CHANGELOG.md) | 简体中文

# 更新日志

格式基于 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.0.0/)。

## 27.0.5（2026-12-27）

### 修复

- 设置页使用统一的标题平移和返回动效，色彩空间标签切换跟随公共动效偏好。
- 修正本地构建的版本码，避免从上一正式版升级时被系统识别为降级。

## 27.0.4（2026-12-27）

### 优化

- 改进设置页转场。切换返回动画和顶栏玻璃选项时，相关设置随选择展开或收起。取色区域和颜色计算保持不变。

[完整更新日志](https://github.com/skyrocketingHong/FuyaoColorPicker/blob/v27.0.4/CHANGELOG_ZH.md)

## 27.0.3（2026-12-27）

### 新增

- 可在 12 套设计风格中选择 Mochi。每个风格名称下方都列出了配色、布局或交互特点。
- 新增五款分层桌面图标，包括经典取色器图标。切换前可预览图标和启动动画。

### 优化

- 改进顶部玻璃按钮的高光和按压反馈。取色工作区保持固定，镜片不采样取色图像。
- 调整设置行、下拉选项和滑杆的对齐方式，长文本随可用宽度换行。

[完整更新日志](https://github.com/skyrocketingHong/FuyaoColorPicker/blob/v27.0.3/CHANGELOG_ZH.md)

## 27.0.2（2026-12-24）

- Beta 包可与正式版并行安装，保留调试能力和异常报告。关于页统一展示产品版本和构建号。

## 27.0.1（2026-12-13）

### 优化

- 更新桌面图标，提供浅色和深色背景，并为系统主题图标更新单色图层。“关于”弹窗改为显示彩色图标。
- 更新 Google Play 图标素材，中英文 README 均可根据明暗主题切换图标。

## 27.0（2026-08-14）

Fuyao Color 以最初的 Color Picker 3.1（`com.nauj27.android.colorpicker`，`versionCode` 20130326）为基线进行了大幅重写，在保留选择或拍摄图片、获取触摸位置颜色、显示 RGB/HEX 和查找最近似 RAL 颜色能力的同时，按照当前 Android 与 Material 3 能力重新构建产品功能、代码架构、界面和色彩工作流。

### 新增

- 增加通过 Android 系统 Photo Picker 选择图片，以及通过系统相机和 `FileProvider` 拍照导入图片的能力，不再申请宽泛的存储权限。
- 增加单指连续取色、偏离手指的水滴指示、图片边缘钳制，以及包含像素坐标、相对位置、图片尺寸和源色彩空间摘要的固定放大镜。
- 增加兼容取色的双指缩放和平移；图片绘制、手势、指示器、放大镜和像素采样共用同一套视口变换。
- 增加独立的 sRGB、Display P3、Rec.2020 和 A98 RGB 结果，不再把所有采样颜色归并为一个 RGB 色彩空间。
- 增加 HEX、RGB、HSL、通用 CMYK、CIELAB、CIELCH、OKLab、OKLCH 和 D50/D65 XYZ 表示。
- 增加 CSS Color 4 的 `rgb()`、`hsl()`、`lab()`、`lch()`、`oklab()`、`oklch()`，以及 sRGB、Display P3、Rec.2020、A98 RGB 和 XYZ 的 `color()` 输出。
- 增加全部 148 个不透明 CSS 命名色；区分 8 位 sRGB 精确匹配与基于 OKLab 感知距离的最近似匹配，并显示参考色自身的 HEX/RGB。
- 增加图片分辨率、像素格式、色彩空间、色域、通道范围、传递参数、白点、RGB 原色坐标、显示模式和 Ultra HDR 增益图参数查看。
- 在 Android 14 及以上、图片和显示设备均支持时增加 Ultra HDR 展示控制；其他环境继续使用 SDR 或广色域模式。
- 增加占满整行的可滚动色彩空间 Tab、长按复制色值，以及展示参考色编号、名称、HEX 与 RGB 的最近似 RAL 结果。
- 增加 Material 3 明暗主题、Edge-to-Edge、横竖屏布局、折叠屏适配，以及适用于色值面板和图片信息弹窗的受约束滚动。
- 增加 Activity 重建后的状态恢复，保留已选图片 URI、取色点、HDR 选择和缩放/平移视口。
- 增加英文和简体中文应用界面。
- 增加 Release、Release Unsigned、Debug 和 Debug Unsigned 四种独立构建身份，并通过已忽略的 `signing.properties` 支持私钥签名。

### 优化

- 将产品从 Color Picker 更名为 Fuyao Color，将发布应用 ID 从 `com.nauj27.android.colorpicker` 调整为 `ing.fuyaoskyrocket.colorpicker`。
- 版本更新为 27.0，将最低系统要求从 Android 2.2 提升到 Android 8.0，并以 API 37 为目标平台。
- 将应用重构为 Kotlin 2.4.10、Java 17、AGP 9.2.1、Jetpack Compose、Material 3、ViewModel 状态、Android 色彩管理和 Jetpack WindowManager 技术栈。
- 将旧式相册和相机调用替换为 Activity Result API、系统 Photo Picker 与受限 URI 共享。
- 将图片解码、平台集成、色彩转换、取样、状态、手势、自适应布局和可复用 UI 拆分到职责聚焦的数据、领域、平台、展示与 UI 包。
- 将原有 RGB/HEX 结果扩展为明确的广色域和感知色彩表示，同时保留最近似 RAL 匹配的近似属性，并明确区分采样值与参考值。
- 将旧版关于内容替换为 Fuyao Color 项目信息、Color Picker 原项目链接，以及适用的 AGPL-3.0-only 与 GPL-3.0-only 许可说明。
- Fuyao Color 整体改用 AGPL-3.0-only，同时为源自或依据 Color Picker 重建的材料保留上游 GPL-3.0-only 许可证与署名。
- 更新 Fuyao Color 的应用图标、自适应图标和单色启动图标。
