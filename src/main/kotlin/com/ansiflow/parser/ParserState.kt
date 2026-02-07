package com.ansiflow.parser

enum class ParserState {
    GROUND,      // Normal text
    ESCAPE,      // Detected ESC
    CSI,         // Detected CSI (ESC[)
    PARAMS,      // Reading parameters
    FINAL        // Final byte
}
