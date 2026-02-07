package com.ansiflow.annotator

import com.ansiflow.parser.AnsiParser
import com.ansiflow.settings.AnsiSettings
import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.Annotator
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.editor.markup.EffectType
import com.intellij.openapi.editor.markup.TextAttributes
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import java.awt.Font

class AnsiAnnotator : Annotator {
    private val parser = AnsiParser()

    override fun annotate(element: PsiElement, holder: AnnotationHolder) {
        // Check if enabled
        val settings = AnsiSettings.getInstance()
        if (!settings.state.enabled) return

        // Check file type
        val file = element.containingFile?.virtualFile ?: return
        if (!isSupportedFile(file.name)) return

        // Check file size
        val maxSize = settings.state.maxFileSizeMB * 1024 * 1024
        if (file.length > maxSize) {
            return
        }

        // Only process leaf elements to avoid duplicate processing
        if (element.firstChild != null) return

        // Parse text
        val text = element.text
        if (text.isEmpty() || !text.contains('\u001b')) return

        try {
            val tokens = parser.parse(text)

            // Apply highlighting
            for (token in tokens) {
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
                        effectType = EffectType.LINE_UNDERSCORE
                        effectColor = token.foreground
                    }
                    if (token.isStrikethrough) {
                        effectType = EffectType.STRIKEOUT
                        effectColor = token.foreground
                    }
                }

                val startOffset = element.textRange.startOffset + token.startOffset
                val endOffset = element.textRange.startOffset + token.endOffset
                val range = TextRange(startOffset, endOffset)

                holder.newSilentAnnotation(HighlightSeverity.INFORMATION)
                    .range(range)
                    .enforcedTextAttributes(textAttributes)
                    .create()
            }
        } catch (e: Exception) {
            // Silently ignore parsing errors to avoid disrupting the editor
        }
    }

    private fun isSupportedFile(fileName: String): Boolean {
        val extension = fileName.substringAfterLast('.', "").lowercase()
        return extension in listOf("log", "txt", "ansi")
    }
}
