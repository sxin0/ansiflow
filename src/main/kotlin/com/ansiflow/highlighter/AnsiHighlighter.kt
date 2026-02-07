package com.ansiflow.highlighter

import com.ansiflow.parser.AnsiParser
import com.ansiflow.settings.AnsiSettings
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.editor.markup.HighlighterLayer
import com.intellij.openapi.editor.markup.HighlighterTargetArea
import com.intellij.openapi.editor.markup.TextAttributes
import java.awt.Font

class AnsiHighlighter(private val editor: Editor) {
    private val parser = AnsiParser()
    private val settings = AnsiSettings.getInstance()

    fun applyHighlighting() {
        // Check if enabled
        if (!settings.state.enabled) {
            clearHighlighting()
            return
        }

        // Check file type
        val virtualFile = com.intellij.openapi.fileEditor.FileDocumentManager.getInstance().getFile(editor.document) ?: return
        if (!isSupportedFile(virtualFile.name)) {
            return
        }

        // Check file size
        val maxSize = settings.state.maxFileSizeMB * 1024 * 1024
        if (virtualFile.length > maxSize) {
            return
        }

        // Clear existing highlighting
        clearHighlighting()

        // Get text
        val text = editor.document.text
        if (text.isEmpty() || !text.contains('\u001b')) {
            return
        }

        // Parse and apply highlighting
        try {
            val result = parser.parseWithEscapes(text)
            val markupModel = editor.markupModel
            val foldingModel = editor.foldingModel

            // Hide ANSI escape sequences using folding
            foldingModel.runBatchFoldingOperation {
                for (range in result.escapeRanges) {
                    if (range.first <= range.last && range.last < text.length) {
                        val foldRegion = foldingModel.addFoldRegion(range.first, range.last + 1, "")
                        foldRegion?.isExpanded = false
                    }
                }
            }

            // Apply color highlighting to visible text
            for (token in result.tokens) {
                // Skip tokens with no styling
                if (token.foreground == null && token.background == null &&
                    !token.isBold && !token.isItalic && !token.isUnderline && !token.isStrikethrough) {
                    continue
                }

                val textAttributes = TextAttributes().apply {
                    foregroundColor = token.foreground
                    backgroundColor = token.background

                    var fontType = 0
                    if (token.isBold) {
                        fontType = fontType or Font.BOLD
                    }
                    if (token.isItalic) {
                        fontType = fontType or Font.ITALIC
                    }
                    this.fontType = fontType

                    if (token.isUnderline) {
                        effectType = com.intellij.openapi.editor.markup.EffectType.LINE_UNDERSCORE
                        effectColor = token.foreground
                    }
                    if (token.isStrikethrough) {
                        effectType = com.intellij.openapi.editor.markup.EffectType.STRIKEOUT
                        effectColor = token.foreground
                    }
                }

                markupModel.addRangeHighlighter(
                    token.startOffset,
                    token.endOffset,
                    HighlighterLayer.SYNTAX,
                    textAttributes,
                    HighlighterTargetArea.EXACT_RANGE
                )
            }
        } catch (e: Exception) {
            // Silently ignore errors
        }
    }

    fun clearHighlighting() {
        editor.markupModel.removeAllHighlighters()

        // Clear all fold regions
        editor.foldingModel.runBatchFoldingOperation {
            editor.foldingModel.allFoldRegions.forEach { region ->
                editor.foldingModel.removeFoldRegion(region)
            }
        }
    }

    private fun isSupportedFile(fileName: String): Boolean {
        val extension = fileName.substringAfterLast('.', "").lowercase()
        return extension in listOf("log", "txt", "ansi")
    }
}
