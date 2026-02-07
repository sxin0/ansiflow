package com.ansiflow.parser

import com.ansiflow.util.AnsiConstants
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import java.awt.Color

class ColorMapperTest {

    @Test
    fun testBasicForegroundColors() {
        assertNotNull(ColorMapper.mapColor(AnsiConstants.FG_RED))
        assertNotNull(ColorMapper.mapColor(AnsiConstants.FG_GREEN))
        assertNotNull(ColorMapper.mapColor(AnsiConstants.FG_BLUE))
    }

    @Test
    fun testBasicBackgroundColors() {
        assertNotNull(ColorMapper.mapColor(AnsiConstants.BG_RED))
        assertNotNull(ColorMapper.mapColor(AnsiConstants.BG_GREEN))
        assertNotNull(ColorMapper.mapColor(AnsiConstants.BG_BLUE))
    }

    @Test
    fun testBrightColors() {
        assertNotNull(ColorMapper.mapColor(AnsiConstants.FG_BRIGHT_RED))
        assertNotNull(ColorMapper.mapColor(AnsiConstants.BG_BRIGHT_RED))
    }

    @Test
    fun testRgbMapping() {
        val color = ColorMapper.mapRgb(255, 100, 50)
        assertEquals(Color(255, 100, 50), color)
    }

    @Test
    fun testRgbClamping() {
        val color = ColorMapper.mapRgb(300, -10, 50)
        assertEquals(Color(255, 0, 50), color)
    }

    @Test
    fun testInvalidCode() {
        assertNull(ColorMapper.mapColor(999))
    }
}
