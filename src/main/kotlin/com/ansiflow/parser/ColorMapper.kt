package com.ansiflow.parser

import com.ansiflow.util.AnsiConstants
import java.awt.Color

object ColorMapper {
    // Standard terminal color palette
    private val basicColors: Map<Int, Color> = mapOf(
        // Standard foreground colors (30-37)
        AnsiConstants.FG_BLACK to Color(0, 0, 0),
        AnsiConstants.FG_RED to Color(205, 49, 49),
        AnsiConstants.FG_GREEN to Color(13, 188, 121),
        AnsiConstants.FG_YELLOW to Color(229, 229, 16),
        AnsiConstants.FG_BLUE to Color(36, 114, 200),
        AnsiConstants.FG_MAGENTA to Color(188, 63, 188),
        AnsiConstants.FG_CYAN to Color(17, 168, 205),
        AnsiConstants.FG_WHITE to Color(229, 229, 229),

        // Standard background colors (40-47)
        AnsiConstants.BG_BLACK to Color(0, 0, 0),
        AnsiConstants.BG_RED to Color(205, 49, 49),
        AnsiConstants.BG_GREEN to Color(13, 188, 121),
        AnsiConstants.BG_YELLOW to Color(229, 229, 16),
        AnsiConstants.BG_BLUE to Color(36, 114, 200),
        AnsiConstants.BG_MAGENTA to Color(188, 63, 188),
        AnsiConstants.BG_CYAN to Color(17, 168, 205),
        AnsiConstants.BG_WHITE to Color(229, 229, 229),

        // Bright foreground colors (90-97)
        AnsiConstants.FG_BRIGHT_BLACK to Color(102, 102, 102),
        AnsiConstants.FG_BRIGHT_RED to Color(241, 76, 76),
        AnsiConstants.FG_BRIGHT_GREEN to Color(35, 209, 139),
        AnsiConstants.FG_BRIGHT_YELLOW to Color(245, 245, 67),
        AnsiConstants.FG_BRIGHT_BLUE to Color(59, 142, 234),
        AnsiConstants.FG_BRIGHT_MAGENTA to Color(214, 112, 214),
        AnsiConstants.FG_BRIGHT_CYAN to Color(41, 184, 219),
        AnsiConstants.FG_BRIGHT_WHITE to Color(255, 255, 255),

        // Bright background colors (100-107)
        AnsiConstants.BG_BRIGHT_BLACK to Color(102, 102, 102),
        AnsiConstants.BG_BRIGHT_RED to Color(241, 76, 76),
        AnsiConstants.BG_BRIGHT_GREEN to Color(35, 209, 139),
        AnsiConstants.BG_BRIGHT_YELLOW to Color(245, 245, 67),
        AnsiConstants.BG_BRIGHT_BLUE to Color(59, 142, 234),
        AnsiConstants.BG_BRIGHT_MAGENTA to Color(214, 112, 214),
        AnsiConstants.BG_BRIGHT_CYAN to Color(41, 184, 219),
        AnsiConstants.BG_BRIGHT_WHITE to Color(255, 255, 255)
    )

    fun mapColor(code: Int): Color? {
        return basicColors[code]
    }

    fun mapRgb(r: Int, g: Int, b: Int): Color {
        // Clamp values to valid range
        val rClamped = r.coerceIn(0, 255)
        val gClamped = g.coerceIn(0, 255)
        val bClamped = b.coerceIn(0, 255)
        return Color(rClamped, gClamped, bClamped)
    }
}
