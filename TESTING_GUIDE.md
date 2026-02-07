# 🧪 ANSIFlow 完整测试指南

## 📋 目录

1. [环境准备](#环境准备)
2. [快速测试（推荐）](#快速测试推荐)
3. [打包安装](#打包安装)
4. [测试验证](#测试验证)
5. [常见问题](#常见问题)

---

## 环境准备

### 安装 JDK 17+

你的系统目前**没有安装 JDK**，需要先安装：

```bash
# 使用 Homebrew 安装（推荐）
brew install openjdk@17

# 配置环境变量
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc

# 验证安装
java -version
# 应该显示: openjdk version "17.0.x" 或更高
```

或者手动下载：https://adoptium.net/

---

## 快速测试（推荐）

### 方法 1: 沙盒 IDE 测试 ⭐

这是**最安全**的测试方法，不会影响你现有的 IDE：

```bash
cd /Users/tal/Desktop/100tal/ANSIFlow
./gradlew runIde
```

**会发生什么：**
1. 下载 Gradle 和依赖（首次约 5-10 分钟）
2. 编译插件代码
3. 启动一个独立的 IntelliJ IDEA（沙盒环境）

**在沙盒 IDE 中测试：**
1. `File > Open` 选择 `demo.log`
2. 你应该立即看到**彩色文本**！
3. 右键 > "Toggle ANSI Highlighting" 或按 `Ctrl+Shift+A` 测试切换

**demo.log 内容说明：**
- 第 1 行：红色错误信息
- 第 2 行：绿色成功信息
- 第 3 行：粗体黄色警告
- 第 6 行：RGB 自定义颜色
- 第 7 行：粗体+斜体+下划线+绿色
- 第 8 行：自定义背景色
- 第 11 行：明亮红色

---

## 打包安装

### 步骤 1: 运行测试（可选但推荐）

```bash
./gradlew test
```

**预期输出：**
```
> Task :test
BUILD SUCCESSFUL in 15s
20 tests, 20 passed
```

如果所有测试通过，说明代码质量良好。

### 步骤 2: 构建插件

```bash
./gradlew buildPlugin
```

**输出文件：**
```
build/distributions/ANSIFlow-1.0.0-SNAPSHOT.zip
```

**验证：**
```bash
ls -lh build/distributions/
# 应该看到 ANSIFlow-1.0.0-SNAPSHOT.zip (约 50-100KB)
```

### 步骤 3: 安装到 IDE

**方法 A: 通过 IDE 界面（推荐）**

1. 打开你的 JetBrains IDE（任何一个都可以）：
   - IntelliJ IDEA
   - PyCharm
   - WebStorm
   - PhpStorm
   - 等等

2. 打开设置：
   - macOS: `IntelliJ IDEA > Settings` 或 `Cmd + ,`
   - Windows/Linux: `File > Settings` 或 `Ctrl + Alt + S`

3. 进入插件页面：
   - 左侧菜单选择 `Plugins`

4. 安装插件：
   - 点击齿轮图标 ⚙️
   - 选择 `Install Plugin from Disk...`
   - 浏览到 `build/distributions/ANSIFlow-1.0.0-SNAPSHOT.zip`
   - 点击 `OK`

5. 重启 IDE：
   - IDE 会提示重启
   - 点击 `Restart`

**方法 B: 命令行安装**

```bash
# 复制到 IDE 插件目录
cp build/distributions/ANSIFlow-1.0.0-SNAPSHOT.zip \
   ~/Library/Application\ Support/JetBrains/IntelliJIdea2024.1/plugins/

# 然后重启 IDE
```

---

## 测试验证

### 基础验证

**测试 1: 打开 demo.log**
```bash
# 在你的 IDE 中
File > Open > /Users/tal/Desktop/100tal/ANSIFlow/demo.log
```

**预期结果：**
- 应该看到彩色文本，而不是原始的 `[31m` 等代码

**测试 2: 切换功能**
- 右键点击编辑器 > `Toggle ANSI Highlighting`
- 或按快捷键：`Ctrl+Shift+A`

**预期结果：**
- 颜色应该消失/重新出现
- 会显示通知："ANSI highlighting enabled/disabled"

### 创建自己的测试文件

**方法 1: 使用测试脚本**
```bash
# 生成测试文件
./create-test-logs.sh

# 会创建：
# - test-basic.log (基础颜色)
# - test-styles.log (文本样式)
# - test-rgb.log (RGB 颜色)
# - test-complex.log (真实场景)
# - test-mixed.log (混合内容)
```

**方法 2: 手动创建**
```bash
# 创建测试文件
echo -e "\033[31mRed Error\033[0m" > my-test.log
echo -e "\033[32mGreen Success\033[0m" >> my-test.log
echo -e "\033[1;33mBold Yellow Warning\033[0m" >> my-test.log
echo -e "\033[38;2;255;100;50mRGB Color\033[0m" >> my-test.log

# 在 IDE 中打开 my-test.log
```

### 真实场景测试

**Docker 日志：**
```bash
docker logs <container-name> > docker.log
# 在 IDE 中打开 docker.log
```

**npm 构建输出：**
```bash
npm run build 2>&1 | tee npm-build.log
# 在 IDE 中打开 npm-build.log
```

**Python pytest：**
```bash
pytest --color=yes | tee pytest.log
# 在 IDE 中打开 pytest.log
```

**Gradle 构建：**
```bash
./gradlew build --console=rich | tee gradle.log
# 在 IDE 中打开 gradle.log
```

---

## 常见问题

### ❌ 问题：插件不显示颜色

**检查清单：**

1. **文件扩展名正确吗？**
   - ✅ 支持：`.log`, `.txt`, `.ansi`
   - ❌ 不支持：`.java`, `.py`, 等源代码文件

2. **文件包含 ANSI 代码吗？**
   ```bash
   # 查看原始内容（应该看到 ESC[ 序列）
   cat -A demo.log
   ```

3. **文件大小超限吗？**
   - 默认最大 10MB
   - 超过限制会自动禁用高亮

4. **插件已启用吗？**
   - 尝试切换：`Ctrl+Shift+A`
   - 检查是否看到通知

5. **IDE 是否支持？**
   - 需要 IntelliJ Platform 2024.1+
   - 检查 IDE 版本

### ❌ 问题：构建失败

**原因 1: JDK 未安装或版本太低**
```bash
java -version
# 必须是 17 或更高
```

**解决：** 安装 JDK 17+（见上方"环境准备"）

**原因 2: 网络问题**
```bash
# 使用国内镜像（如果需要）
./gradlew build --refresh-dependencies
```

**原因 3: Gradle 缓存损坏**
```bash
./gradlew clean build
```

### ❌ 问题：沙盒 IDE 启动失败

**检查：**
```bash
# 查看详细日志
./gradlew runIde --info
```

**常见原因：**
- 磁盘空间不足（需要约 1GB）
- 防火墙阻止下载
- 端口被占用

### ❌ 问题：看到原始 ANSI 代码

如果看到这样的文本：
```
[31mError[0m
```

而不是彩色的 "Error"，说明：

1. **插件未安装** - 重新安装插件
2. **插件被禁用** - 按 `Ctrl+Shift+A` 启用
3. **文件类型不支持** - 重命名为 `.log` 扩展名

---

## 📊 快速命令参考

```bash
# 环境检查
java -version                      # 检查 JDK

# 测试
./gradlew test                     # 运行单元测试
./gradlew runIde                   # 沙盒 IDE 测试

# 构建
./gradlew buildPlugin              # 构建插件 ZIP
./gradlew clean                    # 清理构建产物

# 生成测试文件
./create-test-logs.sh              # 生成测试日志
```

---

## 🎯 推荐测试流程

### 对于新手（首次使用）

1. ✅ **安装 JDK** (5 分钟)
2. ✅ **沙盒测试** `./gradlew runIde` (5-10 分钟)
3. ✅ **打开 demo.log** 验证效果
4. ✅ **如果满意** → 打包安装到主 IDE

### 对于高级用户（快速上手）

1. ✅ **运行测试** `./gradlew test`
2. ✅ **打包插件** `./gradlew buildPlugin`
3. ✅ **安装到 IDE** Settings > Plugins > Install from Disk

---

## 💡 使用技巧

### 支持的文件类型

默认支持：
- `*.log` - 日志文件（最常用）
- `*.txt` - 文本文件
- `*.ansi` - ANSI 文件

如需支持其他扩展名，可以：
1. 重命名文件为 `.log`
2. 或修改代码添加更多扩展名

### 性能优化

- 文件 < 10MB：自动高亮
- 文件 > 10MB：自动禁用（可配置）

### 快捷键

- `Ctrl+Shift+A` - 切换 ANSI 高亮
- 右键菜单也有切换选项

### 持久化设置

设置会自动保存，重启 IDE 后保持：
- 启用/禁用状态
- 文件大小限制

---

## 📞 获取帮助

如果遇到问题：

1. **查看文档**
   - `QUICKSTART.md` - 快速开始
   - `IMPLEMENTATION.md` - 技术细节
   - `VERIFICATION_REPORT.md` - 验证报告

2. **检查环境**
   ```bash
   java -version          # JDK 版本
   ./gradlew --version    # Gradle 版本
   ```

3. **查看日志**
   ```bash
   ./gradlew runIde --info   # 详细日志
   ```

---

## ✅ 测试检查清单

完成以下测试，确保插件正常工作：

- [ ] JDK 17+ 已安装
- [ ] 单元测试通过 (`./gradlew test`)
- [ ] 沙盒 IDE 成功启动 (`./gradlew runIde`)
- [ ] demo.log 显示彩色文本
- [ ] 切换功能正常工作 (Ctrl+Shift+A)
- [ ] 插件成功打包 (`./gradlew buildPlugin`)
- [ ] 插件成功安装到主 IDE
- [ ] 真实日志文件正常显示
- [ ] 设置持久化工作正常

---

**祝测试顺利！** 🎨

如果一切正常，你现在可以在 IDE 中愉快地查看彩色日志了！
