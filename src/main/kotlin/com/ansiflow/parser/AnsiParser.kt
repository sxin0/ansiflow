package com.ansiflow.parser

import com.ansiflow.util.AnsiConstants
import java.awt.Color

class AnsiParser {
    private var state = ParserState.GROUND
    private val paramBuffer = StringBuilder()
    private var currentFg: Color? = null
    private var currentBg: Color? = null
    private var isBold = false
    private var isItalic = false
    private var isUnderline = false
    private var isStrikethrough = false

    fun parse(text: String): List<AnsiToken> {
        return parseWithEscapes(text).tokens
    }

    fun parseWithEscapes(text: String): AnsiParseResult {
        val tokens = mutableListOf<AnsiToken>()
        val escapeRanges = mutableListOf<IntRange>()
        val textBuffer = StringBuilder()
        var textStartOffset = 0
        var offset = 0
        var escapeStartOffset = -1

        for (char in text) {
            when (state) {
                ParserState.GROUND -> {
                    if (char == AnsiConstants.ESC) {
                        // Save current text token if any
                        if (textBuffer.isNotEmpty()) {
                            tokens.add(createToken(textBuffer.toString(), textStartOffset, offset))
                            textBuffer.clear()
                        }
                        escapeStartOffset = offset
                        state = ParserState.ESCAPE
                    } else {
                        if (textBuffer.isEmpty()) {
                            textStartOffset = offset
                        }
                        textBuffer.append(char)
                    }
                }

                ParserState.ESCAPE -> {
                    if (char == AnsiConstants.CSI) {
                        state = ParserState.CSI
                        paramBuffer.clear()
                    } else {
                        // Invalid escape sequence, return to ground
                        state = ParserState.GROUND
                        escapeStartOffset = -1
                        if (textBuffer.isEmpty()) {
                            textStartOffset = offset
                        }
                        textBuffer.append(AnsiConstants.ESC).append(char)
                    }
                }

                ParserState.CSI -> {
                    state = ParserState.PARAMS
                    if (char.isDigit() || char == ';') {
                        paramBuffer.append(char)
                    } else if (char == AnsiConstants.SGR_FINAL) {
                        applyParams(paramBuffer.toString())
                        // Record escape sequence range
                        if (escapeStartOffset >= 0) {
                            escapeRanges.add(escapeStartOffset..offset)
                            escapeStartOffset = -1
                        }
                        state = ParserState.GROUND
                    } else {
                        // Invalid CSI sequence, return to ground
                        escapeStartOffset = -1
                        state = ParserState.GROUND
                    }
                }

                ParserState.PARAMS -> {
                    if (char.isDigit() || char == ';') {
                        paramBuffer.append(char)
                    } else if (char == AnsiConstants.SGR_FINAL) {
                        applyParams(paramBuffer.toString())
                        // Record escape sequence range
                        if (escapeStartOffset >= 0) {
                            escapeRanges.add(escapeStartOffset..offset)
                            escapeStartOffset = -1
                        }
                        state = ParserState.GROUND
                    } else {
                        // Invalid parameter, return to ground
                        escapeStartOffset = -1
                        state = ParserState.GROUND
                    }
                }

                ParserState.FINAL -> {
                    // Should not reach here
                    state = ParserState.GROUND
                }
            }
            offset++
        }

        // Add remaining text
        if (textBuffer.isNotEmpty()) {
            tokens.add(createToken(textBuffer.toString(), textStartOffset, offset))
        }

        return AnsiParseResult(tokens, escapeRanges)
    }

    private fun createToken(text: String, startOffset: Int, endOffset: Int): AnsiToken {
        return AnsiToken(
            text = text,
            startOffset = startOffset,
            endOffset = endOffset,
            foreground = currentFg,
            background = currentBg,
            isBold = isBold,
            isItalic = isItalic,
            isUnderline = isUnderline,
            isStrikethrough = isStrikethrough
        )
    }

    private fun applyParams(paramsStr: String) {
        if (paramsStr.isEmpty()) {
            // Empty params means reset
            resetAll()
            return
        }

        val params = paramsStr.split(';').mapNotNull { it.toIntOrNull() }
        var i = 0
        while (i < params.size) {
            val param = params[i]
            when (param) {
                AnsiConstants.RESET -> resetAll()
                AnsiConstants.BOLD -> isBold = true
                AnsiConstants.ITALIC -> isItalic = true
                AnsiConstants.UNDERLINE -> isUnderline = true
                AnsiConstants.STRIKETHROUGH -> isStrikethrough = true
                AnsiConstants.RESET_BOLD -> isBold = false
                AnsiConstants.RESET_ITALIC -> isItalic = false
                AnsiConstants.RESET_UNDERLINE -> isUnderline = false
                AnsiConstants.RESET_STRIKETHROUGH -> isStrikethrough = false

                // Foreground colors (30-37, 90-97)
                in 30..37, in 90..97 -> {
                    currentFg = ColorMapper.mapColor(param)
                }

                // Background colors (40-47, 100-107)
                in 40..47, in 100..107 -> {
                    currentBg = ColorMapper.mapColor(param)
                }

                // Extended foreground color (38;2;R;G;B or 38;5;N)
                AnsiConstants.FG_EXTENDED -> {
                    if (i + 1 < params.size) {
                        val mode = params[i + 1]
                        if (mode == AnsiConstants.COLOR_MODE_RGB && i + 4 < params.size) {
                            // RGB mode: 38;2;R;G;B
                            val r = params[i + 2]
                            val g = params[i + 3]
                            val b = params[i + 4]
                            currentFg = ColorMapper.mapRgb(r, g, b)
                            i += 4 // Skip the next 4 params
                        } else if (mode == AnsiConstants.COLOR_MODE_256 && i + 2 < params.size) {
                            // 256 color mode: 38;5;N (not fully implemented yet)
                            i += 2 // Skip the next 2 params
                        } else {
                            i++ // Skip invalid mode
                        }
                    }
                }

                // Extended background color (48;2;R;G;B or 48;5;N)
                AnsiConstants.BG_EXTENDED -> {
                    if (i + 1 < params.size) {
                        val mode = params[i + 1]
                        if (mode == AnsiConstants.COLOR_MODE_RGB && i + 4 < params.size) {
                            // RGB mode: 48;2;R;G;B
                            val r = params[i + 2]
                            val g = params[i + 3]
                            val b = params[i + 4]
                            currentBg = ColorMapper.mapRgb(r, g, b)
                            i += 4 // Skip the next 4 params
                        } else if (mode == AnsiConstants.COLOR_MODE_256 && i + 2 < params.size) {
                            // 256 color mode: 48;5;N (not fully implemented yet)
                            i += 2 // Skip the next 2 params
                        } else {
                            i++ // Skip invalid mode
                        }
                    }
                }
            }
            i++
        }
    }

    private fun resetAll() {
        currentFg = null
        currentBg = null
        isBold = false
        isItalic = false
        isUnderline = false
        isStrikethrough = false
    }
}
