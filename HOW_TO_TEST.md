# 🧪 ANSIFlow 测试与打包指南

## 步骤 1: 安装 JDK 17+

### macOS 安装方法

**方法 A: 使用 Homebrew (推荐)**
```bash
# 安装 Homebrew (如果还没有)
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# 安装 JDK 17
brew install openjdk@17

# 配置环境变量
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc
```

**方法 B: 手动下载**
1. 访问 https://adoptium.net/
2. 选择 JDK 17 (LTS)
3. 下载 macOS 安装包
4. 运行安装程序

**验证安装**
```bash
java -version
# 应该显示类似: openjdk version "17.0.x"
```

---

## 步骤 2: 在沙盒 IDE 中测试 (推荐)

这是最安全的测试方法，不会影响你现有的 IDE。

### 启动沙盒 IDE

```bash
cd /Users/tal/Desktop/100tal/ANSIFlow
./gradlew runIde
```

**首次运行会：**
1. 下载 Gradle (约 100MB)
2. 下载 IntelliJ Platform SDK (约 500MB)
3. 编译插件代码
4. 启动一个独立的 IntelliJ IDEA

**预计时间：** 首次 5-10 分钟，后续 1-2 分钟

### 在沙盒 IDE 中测试

沙盒 IDE 启动后：

**测试 1: 打开演示文件**
```
File > Open > 选择 demo.log
```
你应该立即看到彩色文本！

**测试 2: 测试切换功能**
- 右键点击编辑器 > "Toggle ANSI Highlighting"
- 或按 Ctrl+Shift+A
- 颜色应该消失/出现

**测试 3: 使用真实日志**
```bash
# 在终端生成带颜色的日志
echo -e "\033[31mRed Error\033[0m" > test.log
echo -e "\033[32mGreen Success\033[0m" >> test.log
echo -e "\033[1;33mBold Yellow Warning\033[0m" >> test.log
echo -e "\033[38;2;255;100;50mRGB Color\033[0m" >> test.log

# 在沙盒 IDE 中打开 test.log
```

**测试 4: Docker 日志**
```bash
# 如果你有 Docker 容器在运行
docker logs your-container > docker.log

# 在沙盒 IDE 中打开 docker.log
```

---

## 步骤 3: 运行单元测试

在打包之前，建议运行测试确保一切正常：

```bash
./gradlew test
```

**输出示例：**
```
> Task :test
AnsiParserTest > testBasicForegroundColor() PASSED
AnsiParserTest > testBoldAndColor() PASSED
...
ColorMapperTest > testRgbMapping() PASSED

BUILD SUCCESSFUL in 15s
20 tests, 20 passed
```

---

## 步骤 4: 打包插件

### 构建插件 ZIP

```bash
./gradlew buildPlugin
```

**输出位置：**
```
build/distributions/ANSIFlow-1.0.0-SNAPSHOT.zip
```

**文件大小：** 约 50-100KB

### 验证打包成功

```bash
ls -lh build/distributions/
# 应该看到 ANSIFlow-1.0.0-SNAPSHOT.zip
```

---

## 步骤 5: 安装到你的 IDE

### 方法 A: 从磁盘安装 (推荐)

1. **打开你的 JetBrains IDE**
   - IntelliJ IDEA
   - PyCharm
   - WebStorm
   - 或其他任何 JetBrains IDE

2. **进入插件设置**
   - macOS: `IntelliJ IDEA > Settings > Plugins`
   - 或: `Cmd + ,` > Plugins

3. **安装插件**
   - 点击齿轮图标 ⚙️
   - 选择 "Install Plugin from Disk..."
   - 选择 `build/distributions/ANSIFlow-1.0.0-SNAPSHOT.zip`
   - 点击 OK

4. **重启 IDE**
   - IDE 会提示重启
   - 点击 "Restart"

5. **验证安装**
   - 重启后，打开 demo.log
   - 应该看到彩色文本！

### 方法 B: 手动安装

```bash
# 解压到 IDE 插件目录
unzip build/distributions/ANSIFlow-1.0.0-SNAPSHOT.zip -d ~/Library/Application\ Support/JetBrains/IntelliJIdea2024.1/plugins/

# 重启 IDE
```

---

## 步骤 6: 验证插件工作

### 快速测试

1. **创建测试文件**
   ```bash
   echo -e "\033[31mError\033[0m" > test.log
   echo -e "\033[32mSuccess\033[0m" >> test.log
   ```

2. **在 IDE 中打开**
   - File > Open > test.log
   - 应该看到彩色文本

3. **测试切换**
   - 右键 > "Toggle ANSI Highlighting"
   - 或 Ctrl+Shift+A

### 真实场景测试

**Docker 日志：**
```bash
docker logs my-container > docker.log
# 在 IDE 中打开 docker.log
```

**npm 构建输出：**
```bash
npm run build 2>&1 | tee npm.log
# 在 IDE 中打开 npm.log
```

**Python pytest：**
```bash
pytest --color=yes > pytest.log
# 在 IDE 中打开 pytest.log
```

**Gradle 构建：**
```bash
./gradlew build --console=rich > gradle.log
# 在 IDE 中打开 gradle.log
```

---

## 🐛 故障排除

### 问题 1: "Command not found: java"

**解决方法：**
```bash
# 安装 JDK
brew install openjdk@17

# 添加到 PATH
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc

# 验证
java -version
```

### 问题 2: Gradle 下载很慢

**解决方法：**
首次运行会下载依赖，需要耐心等待。可以看到进度：
```bash
./gradlew runIde --info
```

### 问题 3: 插件不显示颜色

**检查清单：**
1. 文件扩展名是 `.log`, `.txt`, 或 `.ansi` 吗？
2. 文件包含 ANSI 转义码吗？（用 `cat -A file.log` 查看）
3. 文件大小 < 10MB 吗？
4. 插件已启用吗？（检查设置）
5. 尝试切换开关：Ctrl+Shift+A

### 问题 4: 构建失败

**常见原因：**
```bash
# JDK 版本太低
java -version  # 必须是 17+

# Gradle 缓存问题
./gradlew clean build

# 网络问题
./gradlew build --refresh-dependencies
```

---

## 📋 完整命令速查表

```bash
# 1. 验证环境
java -version                      # 检查 JDK

# 2. 测试
./gradlew test                     # 运行单元测试
./gradlew runIde                   # 启动沙盒 IDE

# 3. 构建
./gradlew build                    # 完整构建
./gradlew buildPlugin              # 只构建插件 ZIP

# 4. 清理
./gradlew clean                    # 清理构建产物

# 5. 其他
./gradlew tasks                    # 查看所有任务
./gradlew --version                # 查看 Gradle 版本
```

---

## ⚡ 快速开始（一键流程）

如果你已经安装了 JDK 17+，只需要：

```bash
cd /Users/tal/Desktop/100tal/ANSIFlow

# 运行测试（可选）
./gradlew test

# 在沙盒 IDE 中测试
./gradlew runIde
# 打开 demo.log 查看效果

# 如果满意，打包插件
./gradlew buildPlugin

# 安装到你的 IDE
# IDE > Settings > Plugins > 齿轮 > Install from Disk
# 选择 build/distributions/ANSIFlow-1.0.0-SNAPSHOT.zip
```

---

## 🎯 推荐测试流程

1. ✅ **安装 JDK** (一次性操作)
2. ✅ **运行测试** `./gradlew test` (2 分钟)
3. ✅ **沙盒测试** `./gradlew runIde` (5 分钟)
4. ✅ **打包插件** `./gradlew buildPlugin` (1 分钟)
5. ✅ **安装使用** 在你的 IDE 中安装

总耗时：约 10-15 分钟（首次）

---

## 📞 需要帮助？

如果遇到问题：

1. 查看 QUICKSTART.md 的故障排除部分
2. 检查 VERIFICATION_REPORT.md 确保文件完整
3. 查看 Gradle 输出的错误信息
4. 确保 JDK 版本正确：`java -version`

---

**祝测试顺利！** 🎨
