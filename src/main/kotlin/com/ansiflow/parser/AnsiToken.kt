package com.ansiflow.parser

import java.awt.Color

data class AnsiToken(
    val text: String,
    val startOffset: Int,
    val endOffset: Int,
    val foreground: Color? = null,
    val background: Color? = null,
    val isBold: Boolean = false,
    val isItalic: Boolean = false,
    val isUnderline: Boolean = false,
    val isStrikethrough: Boolean = false
)
