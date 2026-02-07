# ANSIFlow - JetBrains Plugin 开发 TODO

## 项目信息
- **项目名称**: ANSIFlow
- **目标平台**: JetBrains IDEs (IntelliJ IDEA, WebStorm, PyCharm 等)
- **主要语言**: Java/Kotlin
- **功能**: ANSI 转义序列高亮显示插件

---

## Phase 1: 项目初始化

- [ ] 创建 JetBrains 插件项目结构
  - [ ] 使用 Gradle 构建系统
  - [ ] 配置 `build.gradle.kts`
  - [ ] 创建 `plugin.xml` 描述文件
  - [ ] 配置插件基本信息（名称、版本、描述、兼容性）

- [ ] 设置开发环境
  - [ ] 安装 IntelliJ IDEA Community/Ultimate
  - [ ] 配置 Plugin DevKit
  - [ ] 配置 JDK (推荐 Java 17+)

- [ ] 项目结构规划
  ```
  ANSIFlow/
  ├── src/main/
  │   ├── java/com/ansiflow/
  │   │   ├── parser/          # ANSI 解析器
  │   │   ├── highlighter/     # 高亮渲染器
  │   │   ├── listener/        # 文档监听器
  │   │   └── action/          # 插件动作
  │   └── resources/
  │       ├── META-INF/
  │       │   └── plugin.xml   # 插件配置
  │       └── icons/           # 图标资源
  ├── build.gradle.kts
  └── gradle.properties
  ```

---

## Phase 2: 核心功能开发

### 2.1 ANSI 解析器
- [ ] 实现 `AnsiParser` 类
  - [ ] 解析基本颜色代码（30-37: 前景色, 40-47: 背景色）
  - [ ] 解析高亮颜色（90-97, 100-107）
  - [ ] 解析 256 色模式 (`\x1b[38;5;Nm`, `\x1b[48;5;Nm`)
  - [ ] 解析 RGB 真彩色 (`\x1b[38;2;R;G;Bm`, `\x1b[48;2;R;G;Bm`)
  - [ ] 解析文本样式（粗体、斜体、下划线、删除线）
    - [ ] 粗体 (1)
    - [ ] 斜体 (3)
    - [ ] 下划线 (4)
    - [ ] 删除线 (9)
  - [ ] 解析重置代码 (0, 22, 23, 24, 29 等)
  - [ ] 处理复合序列 (`\x1b[1;31m`)

- [ ] 创建 `AnsiToken` 数据类
  - [ ] 存储文本内容
  - [ ] 存储前景色
  - [ ] 存储背景色
  - [ ] 存储文本样式标志

- [ ] 单元测试
  - [ ] 测试各种 ANSI 序列解析
  - [ ] 测试边界情况
  - [ ] 测试性能（大文件处理）

### 2.2 高亮渲染器
- [ ] 实现 `AnsiHighlighter` 类
  - [ ] 使用 JetBrains `HighlightInfo` API
  - [ ] 将 ANSI token 转换为编辑器高亮
  - [ ] 处理文本属性（TextAttributes）
    - [ ] 前景色
    - [ ] 背景色
    - [ ] 字体样式（粗体、斜体）
    - [ ] 效果类型（下划线、删除线）

- [ ] 颜色映射
  - [ ] 创建标准 ANSI 颜色表
  - [ ] 实现 256 色查找表
  - [ ] RGB 颜色直接映射

- [ ] 性能优化
  - [ ] 增量更新策略
  - [ ] 缓存解析结果
  - [ ] 限制单文件高亮范围

### 2.3 实时预览
- [ ] 实现文档监听器
  - [ ] 监听文档内容变化
  - [ ] 触发重新解析和渲染
  - [ ] 防抖处理（避免频繁更新）

- [ ] 实现 `AnsiAnnotator` 类
  - [ ] 继承 `Annotator` 接口
  - [ ] 在 `annotate()` 方法中应用高亮
  - [ ] 注册到 `plugin.xml`

- [ ] 文件类型支持
  - [ ] 默认支持 `.log` 文件
  - [ ] 支持 `.txt` 文件
  - [ ] 支持 `.ansi` 文件
  - [ ] 可配置的文件类型过滤

---

## Phase 3: 用户交互与体验

- [ ] 实现切换功能
  - [ ] 添加工具栏按钮
  - [ ] 快捷键配置（如 `Ctrl+Shift+A`）
  - [ ] 右键菜单项

- [ ] 状态指示
  - [ ] 状态栏显示插件状态
  - [ ] 图标提示（启用/禁用）

- [ ] 错误处理
  - [ ] 优雅处理格式错误的 ANSI 序列
  - [ ] 日志记录（使用 IDE Logger）
  - [ ] 用户友好的错误提示

---

## Phase 4: 文档与资源

- [ ] 创建 README.md
  - [ ] 插件介绍
  - [ ] 功能列表
  - [ ] 安装指南
  - [ ] 使用说明
  - [ ] 截图示例

- [ ] 设计插件图标
  - [ ] 创建 16x16 图标
  - [ ] 创建 32x32 图标
  - [ ] 创建 128x128 图标（Marketplace）

- [ ] 准备测试文件
  - [ ] 各种 ANSI 代码示例
  - [ ] 性能测试用大文件
  - [ ] 边界情况测试文件

---

## Phase 5: 测试与调试

- [ ] 单元测试
  - [ ] ANSI 解析器测试覆盖率 > 80%
  - [ ] 颜色映射测试
  - [ ] Token 生成测试

- [ ] 集成测试
  - [ ] 在真实 IDE 环境中测试
  - [ ] 测试多种文件类型
  - [ ] 测试大文件性能

- [ ] 兼容性测试
  - [ ] IntelliJ IDEA (Community & Ultimate)
  - [ ] PyCharm
  - [ ] WebStorm
  - [ ] Android Studio
  - [ ] 其他 JetBrains IDE

- [ ] 性能测试
  - [ ] 大文件（>10MB）加载时间
  - [ ] 内存使用情况
  - [ ] CPU 占用率

---

## Phase 6: 打包与发布

- [ ] 打包插件
  - [ ] 配置版本号
  - [ ] 生成 `.zip` 插件包
  - [ ] 验证插件包完整性

- [ ] 准备发布材料
  - [ ] 编写更新日志 (CHANGELOG.md)
  - [ ] 准备 Marketplace 描述
  - [ ] 准备宣传图片/GIF 演示

- [ ] 发布到 JetBrains Marketplace
  - [ ] 注册 JetBrains 账号
  - [ ] 上传插件
  - [ ] 填写插件信息
  - [ ] 提交审核

---

## Phase 7: 维护与优化

- [ ] 收集用户反馈
- [ ] 修复 bug
- [ ] 添加新功能
- [ ] 性能优化
- [ ] 文档更新

---

## 技术参考

### ANSI 转义序列参考
- 基本格式: `\x1b[<code>m` 或 `\033[<code>m` 或 `ESC[<code>m`
- 颜色代码:
  - 前景色: 30-37 (标准), 90-97 (高亮)
  - 背景色: 40-47 (标准), 100-107 (高亮)
- 样式代码:
  - 0: 重置, 1: 粗体, 3: 斜体, 4: 下划线, 9: 删除线

### JetBrains Plugin API 参考
- [IntelliJ Platform SDK](https://plugins.jetbrains.com/docs/intellij/)
- [Plugin DevKit](https://plugins.jetbrains.com/docs/intellij/plugin-development.html)
- [Annotator](https://plugins.jetbrains.com/docs/intellij/annotator.html)
- [Color Scheme Management](https://plugins.jetbrains.com/docs/intellij/color-scheme-management.html)

---

## 依赖项

- IntelliJ Platform SDK
- Gradle 8.0+
- JDK 17+
- Kotlin 1.9+ (可选，推荐使用 Kotlin)

---

## 预计时间

- Phase 1: 1-2 天
- Phase 2: 3-5 天
- Phase 3: 1-2 天
- Phase 4: 1 天
- Phase 5: 2-3 天
- Phase 6: 1 天
- **总计**: 约 9-14 天

---

## 注意事项

1. **性能优先**: 大文件处理必须高效，避免卡顿
2. **向后兼容**: 支持多个 IDE 版本
3. **代码质量**: 遵循 JetBrains 编码规范
4. **用户体验**: 简洁、直观、无侵入
5. **错误处理**: 不能因解析失败导致 IDE 崩溃

---

## 额外功能（可选）

- [ ] 导出为 HTML（保留颜色）
- [ ] 自定义颜色方案（如果后续需要）
- [ ] 搜索支持（忽略 ANSI 代码）
- [ ] 性能监控面板
- [ ] 多语言支持（i18n）