# AGENTS.md · FuyaoColorPicker

- 任务开始：先读取本文件；项目内另有 README.md / README_ZH.md / CHANGELOG.md，按需阅读。
- 新增的团队约定就近维护，避免重复。

## 版本号与升级规则
Verify baseline, batch & repo exceptions. Explicit target wins. Unpadded decimal Y.M.P. New Y=(target year+1)%100. Existing Y changes only by explicit annual/target request. Annual +1 resets M,P. Judge maturity, cumulative unreleased behavior, architecture/data compatibility, impact, risk & checks, never counts/labels.
M: present reviewable changes, old/new, basis & impact. Ask unless preapproved. Only with approval M+1,P=0. Pending: continue authorized work without bump or patch substitution. Small deliverable fix: auto P+1. Highest bump once/batch, higher fields unchanged, 9→10. No bumps for builds, retries, commits or non-product changes.
Sync manifests/locks via canonical tools. Flag conflicting automation, never bypass approval. Keep build counters/trains, versionCode, protocol/API, content and dependency versions independent. Align new release titles/commits/logs and tags. Display may omit only zero P. Preserve history. Report before/after or unchanged, authority/rationale & verification.

## 文档与发布

- 双语 README：英文 `README.md` + 简体中文 `README_ZH.md`，顶部语言切换行、居中标题、shields.io 徽章行；修改任一侧必须同一次提交内同步另一侧，章节结构与技术结论保持一致。
- 许可证：`AGPL-3.0-only`；基于上游重建的材料必须保留上游许可证（`LICENSES/`）与来源说明（`NOTICE`），不得删除上游归属。
- Commit：英文 Conventional Commits；发布提交固定为 `chore(release): <营销版本>`；默认不 push，仅在用户明确要求时推送远程。
- 产品版本遵循“版本号与升级规则”。当前 Android 的 `versionName`、`versionCode` 以 `app/build.gradle.kts` 为准。如使用 Build Number，按既有约定拼接 Build Train 与十进制构建序号，不补前导零。
- 安全红线：私钥路径、密码、别名、令牌、订阅地址等敏感信息不得写进源码、文档、日志或长期记忆。

## 项目档案

- 从项目 Git 根目录操作，不向历史副本写入。
- 定位：Material 3 图片取色器（Fuyao Color），查看广色域、感知色彩、CSS Color 4、RAL 参考色与 Ultra HDR 信息。基于旧版 Color Picker 3.1 APK（`com.nauj27.android.colorpicker`）行为用 Kotlin + Jetpack Compose 大幅重写。应用 ID `ing.fuyaoskyrocket.colorpicker`。
- 技术栈：Kotlin 2.4.10、Jetpack Compose、Material 3、Android 8.0+；Gradle Kotlin DSL；`signing.properties` 本地签名（仓库只保留 `signing.properties.example`）。

### 关键约束

- 图片解码后必须保留原始色彩空间信息，禁止把所有图片归并为单一显示 RGB；分别展示 sRGB / Display P3 / Rec.2020 / A98 RGB 结果。
- 取色几何保证图片四边可触达，超出位置钳制到有效边缘像素；取色指示避开手指但明确显示实际选中像素。
- 源自 GPL-3.0-only 旧版的基准材料保留上游条款（`LICENSES/GPL-3.0.txt` + `NOTICE`）。
- 本项目紧凑顶栏设计（48dp、搜索框入顶栏）是 FuyaoLocale 的参照基线，改动时注意两项目一致性。
- 构建变体固定为 `release`、`releaseUnsigned`、`debug`、`debugUnsigned`；真实签名只放被忽略的 `signing.properties`，仓库仅保留 `signing.properties.example`。默认只执行 Release 构建与 `git diff --check`，不额外构建 Debug；构建通过不代表真机视觉、Ultra HDR 或厂商系统行为已验证。

### 界面与窗口约定

- 窗口采用 edge-to-edge：导航栏透明，允许手势指示线覆盖背景；内容不增加底部安全区 padding 或 `fitsSystemWindows`。状态栏与横向刘海/挖孔保护仍需保留。
- 顶栏固定为紧凑 48dp，不在顶栏外再加手工顶部或底部间距。竖屏照片区域保持 1:1，释放出的高度交给底部颜色结果；底部面板贴合窗口底边，不预留圆角底边或额外底部空白。
- 横屏、折叠屏和窄高窗口必须可用；不要把内部 `LazyColumn` 再包进 `verticalScroll`，该组合会造成无限高度约束崩溃。颜色值列表与照片信息 sheet 在内容超高时应由自身滚动。
- 放大镜不显示额外文字标签。坐标、照片信息、HDR/亮度与控制项放在紧凑的顶部信息区；紧凑按钮以 32dp 控件、20dp 图标为基线，色彩空间标签占满可用宽度。

### 色彩与信息展示

- 坐标统一显示为等宽 `(x, y)`，同时给出像素位置、相对位置、图像分辨率和源色彩空间。
- 颜色结果需覆盖 RGB、Hex、HSL、CMYK、Lab/LCH、OKLab/OKLCH、XYZ、CSS `color()`、命名色和 RAL 等现有项目已支持表示；近似色板同时显示 RGB 与 Hex，不能只给名称。
- 对支持的图片保留源色彩空间、原始 HDR 和亮度信息，并同时展示 sRGB 与 Display P3 等换算结果；不得为简化界面把所有数值裁剪为 SDR。
- Compose 状态应在旋转后保持；数据访问和昂贵计算放在 ViewModel/数据层，避免巨型单文件和在 Composable/Lazy 列表项中重复计算。
- README、README_ZH 与 CHANGELOG 同步维护。由旧版 3.1 重写至 27.0 的首版保留原比较基线。后续按当次指定基线归纳最终变化，不记录临时往返或已替代的中间状态。

Public-safe rules only: relative paths, sanitized examples. Keep personal settings, credentials, device IDs, internal endpoints and ops notes out. Check diff and references before commit. Preserve safety checks.
