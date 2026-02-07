package com.ansiflow.util

object AnsiConstants {
    const val ESC = '\u001b'
    const val CSI = '['
    const val SGR_FINAL = 'm'

    // Reset
    const val RESET = 0

    // Text styles
    const val BOLD = 1
    const val ITALIC = 3
    const val UNDERLINE = 4
    const val STRIKETHROUGH = 9

    // Style resets
    const val RESET_BOLD = 22
    const val RESET_ITALIC = 23
    const val RESET_UNDERLINE = 24
    const val RESET_STRIKETHROUGH = 29

    // Foreground colors (30-37)
    const val FG_BLACK = 30
    const val FG_RED = 31
    const val FG_GREEN = 32
    const val FG_YELLOW = 33
    const val FG_BLUE = 34
    const val FG_MAGENTA = 35
    const val FG_CYAN = 36
    const val FG_WHITE = 37

    // Background colors (40-47)
    const val BG_BLACK = 40
    const val BG_RED = 41
    const val BG_GREEN = 42
    const val BG_YELLOW = 43
    const val BG_BLUE = 44
    const val BG_MAGENTA = 45
    const val BG_CYAN = 46
    const val BG_WHITE = 47

    // Bright foreground colors (90-97)
    const val FG_BRIGHT_BLACK = 90
    const val FG_BRIGHT_RED = 91
    const val FG_BRIGHT_GREEN = 92
    const val FG_BRIGHT_YELLOW = 93
    const val FG_BRIGHT_BLUE = 94
    const val FG_BRIGHT_MAGENTA = 95
    const val FG_BRIGHT_CYAN = 96
    const val FG_BRIGHT_WHITE = 97

    // Bright background colors (100-107)
    const val BG_BRIGHT_BLACK = 100
    const val BG_BRIGHT_RED = 101
    const val BG_BRIGHT_GREEN = 102
    const val BG_BRIGHT_YELLOW = 103
    const val BG_BRIGHT_BLUE = 104
    const val BG_BRIGHT_MAGENTA = 105
    const val BG_BRIGHT_CYAN = 106
    const val BG_BRIGHT_WHITE = 107

    // Extended color modes
    const val FG_EXTENDED = 38
    const val BG_EXTENDED = 48
    const val COLOR_MODE_256 = 5
    const val COLOR_MODE_RGB = 2
}
