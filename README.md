# ANSIFlow

ANSIFlow is a JetBrains IDE plugin that renders ANSI escape sequences in log files, making colored terminal output readable directly in your IDE.

## Features

- Supports basic 16 colors (30-37, 40-47, 90-97, 100-107)
- Supports RGB true color (38;2;R;G;B and 48;2;R;G;B)
- Text styles: bold, italic, underline, strikethrough
- Toggle ANSI highlighting on/off with Ctrl+Shift+A
- Automatic file size limits for performance

## Installation

1. Build the plugin: `./gradlew buildPlugin`
2. Install from disk in IntelliJ IDEA

## Usage

Open any .log, .txt, or .ansi file containing ANSI escape sequences. The plugin will automatically highlight them.

To toggle highlighting: Right-click in editor > Toggle ANSI Highlighting (or Ctrl+Shift+A)

## Development

- Kotlin 2.0
- JDK 17+
- IntelliJ Platform 2024.1+

Build: `./gradlew buildPlugin`
Run: `./gradlew runIde`
Test: `./gradlew test`

## License

MIT
