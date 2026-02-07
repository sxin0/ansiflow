#!/bin/bash

# ANSIFlow 测试日志生成器

echo "🎨 ANSIFlow 测试日志生成器"
echo "================================"
echo ""

# 创建基础颜色测试
echo "📝 生成 test-basic.log..."
cat > test-basic.log << 'LOGEOF'
[31mERROR: Connection timeout[0m
[32mSUCCESS: File uploaded[0m
[33mWARNING: Disk space low[0m
[34mINFO: Starting server...[0m
[35mDEBUG: Variable x = 42[0m
[36mTRACE: Function entry[0m
LOGEOF

# 创建样式测试
echo "📝 生成 test-styles.log..."
cat > test-styles.log << 'LOGEOF'
[1mBold text[0m
[3mItalic text[0m
[4mUnderlined text[0m
[9mStrikethrough text[0m
[1;31mBold Red Error[0m
[3;32mItalic Green Success[0m
[4;33mUnderlined Yellow Warning[0m
LOGEOF

# 创建 RGB 颜色测试
echo "📝 生成 test-rgb.log..."
cat > test-rgb.log << 'LOGEOF'
[38;2;255;0;0mRGB Red[0m
[38;2;0;255;0mRGB Green[0m
[38;2;0;0;255mRGB Blue[0m
[38;2;255;165;0mRGB Orange[0m
[48;2;100;100;100mGray Background[0m
LOGEOF

# 创建复杂测试
echo "📝 生成 test-complex.log..."
cat > test-complex.log << 'LOGEOF'
[2024-02-07 10:00:00] [31mERROR[0m Failed to connect to database
[2024-02-07 10:00:01] [33mWARNING[0m Retrying connection...
[2024-02-07 10:00:02] [32mSUCCESS[0m Connected successfully
[2024-02-07 10:00:03] [34mINFO[0m Processing [1m1000[0m records
[2024-02-07 10:00:04] [35mDEBUG[0m Memory usage: [1;33m75%[0m
[2024-02-07 10:00:05] [1;32m✓[0m All tests passed
LOGEOF

# 创建混合测试
echo "📝 生成 test-mixed.log..."
cat > test-mixed.log << 'LOGEOF'
Normal text before color
[31mRed text[0m back to normal
[32mGreen[0m and [33myellow[0m and [34mblue[0m
[1;3;4;31mBold italic underline red[0m
[38;2;255;100;50mCustom RGB[0m with normal text after
LOGEOF

echo ""
echo "✅ 测试文件已生成："
echo "   - test-basic.log     (基础颜色)"
echo "   - test-styles.log    (文本样式)"
echo "   - test-rgb.log       (RGB 颜色)"
echo "   - test-complex.log   (真实场景)"
echo "   - test-mixed.log     (混合内容)"
echo ""
echo "💡 使用方法："
echo "   1. 在终端运行: ./create-test-logs.sh"
echo "   2. 在 IDE 中打开这些 .log 文件"
echo "   3. 验证颜色显示是否正确"
echo ""
