# ANSIFlow Quick Start Guide

## Prerequisites

- JDK 17 or higher installed
- Internet connection (for first build to download dependencies)

## Quick Test

### Option 1: Run in Sandbox IDE (Recommended for Testing)

```bash
cd /Users/tal/Desktop/100tal/ANSIFlow
./gradlew runIde
```

This will:
1. Download Gradle (if not already cached)
2. Download IntelliJ Platform SDK
3. Build the plugin
4. Launch a sandbox IntelliJ IDEA with the plugin installed

In the sandbox IDE:
1. File > Open > Select the `demo.log` file in this directory
2. You should see colorized output immediately
3. Right-click in editor > "Toggle ANSI Highlighting" to test the toggle

### Option 2: Run Tests

```bash
./gradlew test
```

This will run all unit tests for the parser and color mapper.

### Option 3: Build Plugin for Installation

```bash
./gradlew buildPlugin
```

The plugin ZIP will be created at:
`build/distributions/ANSIFlow-1.0.0-SNAPSHOT.zip`

To install:
1. Open your JetBrains IDE (IntelliJ IDEA, PyCharm, WebStorm, etc.)
2. Go to Settings/Preferences > Plugins
3. Click the gear icon > Install Plugin from Disk
4. Select the ZIP file
5. Restart the IDE

## Verify Installation

1. Create a new file called `test.log`
2. Paste this content:

```
[31mRed text[0m
[32mGreen text[0m
[1;33mBold yellow text[0m
[38;2;255;100;50mCustom RGB color[0m
```

3. The text should appear in colors

## Troubleshooting

### "Command not found: java"
Install JDK 17+. On macOS:
```bash
brew install openjdk@17
```

### "Gradle download is slow"
The first run downloads Gradle (~100MB) and IntelliJ Platform SDK (~500MB).
This is normal and only happens once.

### "Plugin not highlighting"
- Check file extension is `.log`, `.txt`, or `.ansi`
- Try toggling: Ctrl+Shift+A or right-click > "Toggle ANSI Highlighting"
- Check file size is under 10MB (configurable in settings)

### "Build fails"
Make sure you have JDK 17 or higher:
```bash
java -version
```

## Features

- **16 standard colors**: Black, red, green, yellow, blue, magenta, cyan, white (normal + bright)
- **RGB true color**: Full 24-bit color support
- **Text styles**: Bold, italic, underline, strikethrough
- **Toggle on/off**: Ctrl+Shift+A
- **Performance limits**: Automatically skips files > 10MB

## Supported Formats

The plugin recognizes standard ANSI escape sequences:
- `\x1b[31m` - Red foreground
- `\x1b[41m` - Red background
- `\x1b[1m` - Bold
- `\x1b[38;2;R;G;Bm` - RGB foreground
- `\x1b[48;2;R;G;Bm` - RGB background
- `\x1b[0m` - Reset all

## Examples

Try these commands in your terminal and save the output to a .log file:

```bash
# Docker logs with color
docker logs <container> --since 1h > docker.log

# npm with color
npm run build 2>&1 | tee npm.log

# pytest with color
pytest --color=yes | tee pytest.log

# Gradle with rich console
./gradlew build --console=rich | tee gradle.log
```

Then open the .log files in your JetBrains IDE!

## Next Steps

- See IMPLEMENTATION.md for technical details
- Check README.md for project overview
- Run `./gradlew tasks` to see all available Gradle tasks
