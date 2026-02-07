# Changelog

All notable changes to the ANSIFlow plugin will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0-SNAPSHOT] - 2026-02-07

### Added - Initial MVP Release

#### Core Features
- ANSI escape sequence parser using state machine architecture
- Real-time syntax highlighting in JetBrains IDEs
- Support for basic 16 colors (foreground and background)
  - Standard colors (30-37, 40-47)
  - Bright colors (90-97, 100-107)
- Support for RGB true color (24-bit)
  - Foreground: `\x1b[38;2;R;G;Bm`
  - Background: `\x1b[48;2;R;G;Bm`
- Text style support
  - Bold (code 1)
  - Italic (code 3)
  - Underline (code 4)
  - Strikethrough (code 9)
- Reset codes (0, 22, 23, 24, 29)

#### User Interface
- Toggle ANSI highlighting action (Ctrl+Shift+A)
- Context menu integration
- System notifications for toggle events
- Persistent settings (survives IDE restart)

#### Performance & Safety
- Configurable file size limit (default 10MB)
- O(n) linear time parsing algorithm
- Graceful handling of malformed ANSI sequences
- Error-tolerant annotator (won't crash on bad input)

#### Developer Experience
- Comprehensive unit tests (19 test cases)
- Test data files for manual testing
- Demo log file with all features
- IntelliJ Platform Gradle Plugin 2.1.0 integration

#### Documentation
- README with project overview
- QUICKSTART guide for immediate testing
- IMPLEMENTATION guide with technical details
- PROJECT_SUMMARY with complete feature list

#### Compatibility
- IntelliJ Platform 2024.1+ (build 241-242.*)
- All JetBrains IDEs (IntelliJ IDEA, PyCharm, WebStorm, etc.)
- JDK 17+
- Kotlin 2.0.0

#### File Type Support
- `.log` files
- `.txt` files
- `.ansi` files

### Implementation Details

#### Architecture
- **Parser**: State machine with 5 states (GROUND, ESCAPE, CSI, PARAMS, FINAL)
- **Annotator**: Registered for TEXT language using IntelliJ Platform API
- **Settings**: Application-level service using PersistentStateComponent
- **Color Mapping**: Standard terminal color palette (optimized for readability)

#### Code Statistics
- 8 Kotlin source files (~560 lines)
- 2 test files (~150 lines)
- 19 unit tests
- 3 test data files

### Known Limitations

- Maximum file size: 10MB (configurable)
- Only SGR (Select Graphic Rendition) codes supported
- 256-color mode (38;5;N, 48;5;N) not yet implemented
- No cursor control or other ANSI features (only colors/styles)

### Deferred Features (Planned for v1.1)

- 256-color mode support
- Settings UI panel
- Export to HTML functionality
- Custom color scheme configuration
- More file type associations

---

## [Unreleased] - Future Versions

### Planned for v1.1.0
- [ ] 256-color mode (38;5;N, 48;5;N)
- [ ] Settings UI in IDE preferences
- [ ] Additional file type associations
- [ ] Performance optimization for very large files

### Planned for v1.2.0
- [ ] Export colored text to HTML
- [ ] Custom color scheme support
- [ ] Theme-aware color adjustments
- [ ] Line-by-line lazy parsing for huge files

### Planned for v2.0.0
- [ ] Full VT100 compatibility
- [ ] Cursor control sequences
- [ ] Clear screen support
- [ ] Terminal emulation mode

---

## Development Milestones

### 2026-02-07 - MVP Complete
- ✅ All Phase 1-3 tasks completed
- ✅ Parser implementation
- ✅ IDE integration
- ✅ Tests written
- ✅ Documentation created
- 🔄 Ready for user testing

### Next Steps
1. User acceptance testing
2. Performance testing with real-world logs
3. Multi-platform testing (Windows, Linux, macOS)
4. Community feedback collection
5. Marketplace preparation

---

## Notes

### Version Numbering
- Major version (X.0.0): Incompatible API changes or major features
- Minor version (0.X.0): New features, backward compatible
- Patch version (0.0.X): Bug fixes, backward compatible
- Snapshot suffix: Development/testing version

### Compatibility Promise
- Starting from 1.0.0, we will maintain backward compatibility within major versions
- Settings format may change between major versions (migration guide provided)
- Plugin API follows JetBrains compatibility guidelines

---

[1.0.0-SNAPSHOT]: https://github.com/yourusername/ansiflow/releases/tag/v1.0.0-snapshot
