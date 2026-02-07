package com.ansiflow.highlighter

import com.intellij.openapi.editor.event.EditorFactoryEvent
import com.intellij.openapi.editor.event.EditorFactoryListener
import com.intellij.openapi.fileEditor.FileDocumentManager

class AnsiEditorListener : EditorFactoryListener {
    override fun editorCreated(event: EditorFactoryEvent) {
        val editor = event.editor

        // Only process editors with files
        val virtualFile = FileDocumentManager.getInstance().getFile(editor.document) ?: return

        // Check if it's a supported file type
        val extension = virtualFile.extension?.lowercase()
        if (extension !in listOf("log", "txt", "ansi")) {
            return
        }

        // Apply ANSI highlighting
        val highlighter = AnsiHighlighter(editor)
        highlighter.applyHighlighting()

        // Store highlighter for later use (toggle)
        editor.putUserData(ANSI_HIGHLIGHTER_KEY, highlighter)
    }

    override fun editorReleased(event: EditorFactoryEvent) {
        // Cleanup
        event.editor.putUserData(ANSI_HIGHLIGHTER_KEY, null)
    }

    companion object {
        val ANSI_HIGHLIGHTER_KEY = com.intellij.openapi.util.Key.create<AnsiHighlighter>("ANSI_HIGHLIGHTER")
    }
}
