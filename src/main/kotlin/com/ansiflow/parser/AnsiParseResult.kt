package com.ansiflow.parser

data class AnsiParseResult(
    val tokens: List<AnsiToken>,
    val escapeRanges: List<IntRange>  // Ranges of ANSI escape sequences to hide
)
