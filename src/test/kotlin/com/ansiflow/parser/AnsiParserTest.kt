package com.ansiflow.parser

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import java.awt.Color

class AnsiParserTest {

    @Test
    fun testBasicForegroundColor() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[31mRed\u001b[0m")
        assertEquals(1, result.size)
        assertEquals("Red", result[0].text)
        assertNotNull(result[0].foreground)
    }

    @Test
    fun testBasicBackgroundColor() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[41mRedBg\u001b[0m")
        assertEquals(1, result.size)
        assertEquals("RedBg", result[0].text)
        assertNotNull(result[0].background)
    }

    @Test
    fun testBoldStyle() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[1mBold\u001b[0m")
        assertEquals(1, result.size)
        assertEquals("Bold", result[0].text)
        assertTrue(result[0].isBold)
    }

    @Test
    fun testBoldAndColor() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[1;31mBold Red\u001b[0m")
        assertEquals(1, result.size)
        assertEquals("Bold Red", result[0].text)
        assertTrue(result[0].isBold)
        assertNotNull(result[0].foreground)
    }

    @Test
    fun testRgbForegroundColor() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[38;2;255;100;50mRGB\u001b[0m")
        assertEquals(1, result.size)
        assertEquals("RGB", result[0].text)
        assertEquals(Color(255, 100, 50), result[0].foreground)
    }

    @Test
    fun testRgbBackgroundColor() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[48;2;50;100;255mRGB BG\u001b[0m")
        assertEquals(1, result.size)
        assertEquals("RGB BG", result[0].text)
        assertEquals(Color(50, 100, 255), result[0].background)
    }

    @Test
    fun testItalicStyle() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[3mItalic\u001b[0m")
        assertEquals(1, result.size)
        assertTrue(result[0].isItalic)
    }

    @Test
    fun testUnderlineStyle() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[4mUnderline\u001b[0m")
        assertEquals(1, result.size)
        assertTrue(result[0].isUnderline)
    }

    @Test
    fun testStrikethroughStyle() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[9mStrikethrough\u001b[0m")
        assertEquals(1, result.size)
        assertTrue(result[0].isStrikethrough)
    }

    @Test
    fun testMultipleStyles() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[1;3;4;31mMulti\u001b[0m")
        assertEquals(1, result.size)
        assertTrue(result[0].isBold)
        assertTrue(result[0].isItalic)
        assertTrue(result[0].isUnderline)
        assertNotNull(result[0].foreground)
    }

    @Test
    fun testPlainText() {
        val parser = AnsiParser()
        val result = parser.parse("Plain text")
        assertEquals(1, result.size)
        assertEquals("Plain text", result[0].text)
        assertNull(result[0].foreground)
        assertFalse(result[0].isBold)
    }

    @Test
    fun testMixedContent() {
        val parser = AnsiParser()
        val result = parser.parse("Normal \u001b[31mRed\u001b[0m Normal")
        assertEquals(3, result.size)
        assertEquals("Normal ", result[0].text)
        assertEquals("Red", result[1].text)
        assertEquals(" Normal", result[2].text)
        assertNotNull(result[1].foreground)
    }

    @Test
    fun testBrightColors() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[91mBright Red\u001b[0m")
        assertEquals(1, result.size)
        assertNotNull(result[0].foreground)
    }

    @Test
    fun testResetCode() {
        val parser = AnsiParser()
        val result = parser.parse("\u001b[1;31mBold Red\u001b[0mNormal")
        assertEquals(2, result.size)
        assertTrue(result[0].isBold)
        assertFalse(result[1].isBold)
    }
}
