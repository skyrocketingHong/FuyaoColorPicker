# AGENTS.md · FuyaoColorPicker

- 任务开始：先读取本文件；项目内另有 README.md / README_ZH.md / CHANGELOG.md，按需阅读。
- 新增的团队约定就近维护，避免重复。

## 版本号与升级规则
- 发布前按[打包规范](README_ZH.md#发布基线校验)核对上一正式回执及同包历史最高 versionCode，执行 Release Lint 和双渠道实包校验。正式发布后核验签名及摘要再同步四项基线，禁止回拨本地计数。
- 本地默认打包签名 Beta（Gradle 的 debug 变体），仅按明确要求或正式发布流程构建 Release。推送到 `main`、`beta`、`beta/**` 或推送 `vY.M.P-beta…` 标签时，GitHub Actions 仅打包可调试的签名 Beta，产物保存在 Actions，不创建 Release。只有正式版本标签 `vY.M.P` 进入发布流程。
- 核对最近正式发布、当前批次、指定目标、冻结与项目特例。声明公开 API，按 [SemVer 2.0.0](https://semver.org/) 校验 `Y.M.P[-预发布][+元数据]`，首段改用年度，首个稳定版确立公开 API。沿用传统 SemVer 的项目以 0.y.z 为初期开发，1.0.0 确立公开 API。新建或获准换年按目标发布日期取 Y，1–5 月取当年末两位，6–12 月取次年末两位。既有 Y 仅明确换年或指定目标才改，换年清零 M、P。破坏兼容须说明影响与迁移方案，确认新年度或保持兼容，不得降作 M/P。
- 三段非负十进制，不补零、不进位。后缀由非空标识以点分隔，仅含 ASCII 字母、数字、连字符，纯数字预发布段禁前导零。三段逐项按数值比较，同版本预发布低于正式，预发布逐段比较，数字按值且低于非数字，其余按 ASCII，同前缀段多者高，忽略元数据。仅无后缀的展示值逐级省略末尾零段，至少保留 Y。已发布内容不可覆盖。
- 按成熟度、累计未发布行为变化、架构与数据兼容性、影响、风险及验证定级，不按数量或标签。每批只升最高一级一次。兼容新增或弃用公开功能升 M，重大内部改进可提议升 M。先给可审查变更、前后版本、依据与影响，获准才 M+1、P 清零。已授权不重问，待批继续授权工作，保持原版，禁改升 P。仅兼容修复在发版或获准升版时自动 P+1。提交、构建、重试及非产品改动不触发升版。
- 发布后未要求发版或升版，修复、开发及提交只推进适用的构建编号。上次正式 Build Train T、序号 r，后续第 k 批（从 1 起，同批只计一次）n=r+k−1。Beta 的 Build Number 拼接 T、标记 9、n。正式版去标记，升 P 沿用 T 和 n（至少 r+1），升 M 字母递增（Z 后 AA），换年数字加一并回到 A，升 M 或换年序号为 n−r+1（至少 1）。
- 按渠道识别标记，不凭数字含 9 判断。Beta 用独立包名后缀 `.beta` 和应用名后缀 ` Beta`，仅替换 Debug 对外名称，保留调试能力、诊断与签名隔离。末版 Beta 和正式版使用同一份业务源码，正式版关闭调试。Android versionCode 后缀对应构建号数字部分（含 Beta 标记 9），同包递增，跨包不强求递增。
- 用项目权威工具同步清单、锁与派生文件，核对新发布标题、日志、提交与标签。项目特例优先，自动化冲突先说明。协议、API、数据、内容与依赖版本独立。交代前后版本或未改、依据与验证。

## 文档与发布

- 双语 README：英文 `README.md` + 简体中文 `README_ZH.md`，顶部语言切换行、居中标题、shields.io 徽章行；修改任一侧必须同一次提交内同步另一侧，章节结构与技术结论保持一致。
- 许可证：`AGPL-3.0-only`；基于上游重建的材料必须保留上游许可证（`LICENSES/`）与来源说明（`NOTICE`），不得删除上游归属。
- Commit：英文 Conventional Commits；发布提交固定为 `chore(release): <营销版本>`；默认不 push，仅在用户明确要求时推送远程。
- `app/build.gradle.kts` 声明完整产品版本，FuyaoUI 插件按 `build-baseline.properties` 分配渠道构建号和安装版本码。公共关于页展示产品版本与构建号。只按核验后的正式回执推进基线。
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
- 构建变体固定为 `release` 和 `debug`（Beta）；真实签名只放被忽略的 `signing.properties`，仓库仅保留 `signing.properties.example`。默认执行 Beta 构建与 `git diff --check`；构建通过不代表真机视觉、Ultra HDR 或厂商系统行为已验证。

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
