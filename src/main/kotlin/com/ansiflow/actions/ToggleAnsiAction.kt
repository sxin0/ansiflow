package com.ansiflow.actions

import com.ansiflow.highlighter.AnsiEditorListener
import com.ansiflow.settings.AnsiSettings
import com.intellij.notification.Notification
import com.intellij.notification.NotificationType
import com.intellij.notification.Notifications
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.actionSystem.ToggleAction
import com.intellij.openapi.fileEditor.FileEditorManager

class ToggleAnsiAction : ToggleAction() {
    override fun isSelected(e: AnActionEvent): Boolean {
        return AnsiSettings.getInstance().state.enabled
    }

    override fun setSelected(e: AnActionEvent, state: Boolean) {
        AnsiSettings.getInstance().state.enabled = state

        // Refresh all open editors
        e.project?.let { project ->
            val fileEditorManager = FileEditorManager.getInstance(project)
            fileEditorManager.allEditors.forEach { fileEditor ->
                val editor = (fileEditor as? com.intellij.openapi.fileEditor.TextEditor)?.editor
                editor?.let {
                    val highlighter = it.getUserData(AnsiEditorListener.ANSI_HIGHLIGHTER_KEY)
                    if (state) {
                        highlighter?.applyHighlighting()
                    } else {
                        highlighter?.clearHighlighting()
                    }
                }
            }
        }

        // Show notification
        val message = if (state) "ANSI highlighting enabled" else "ANSI highlighting disabled"
        Notifications.Bus.notify(
            Notification(
                "ANSIFlow",
                "ANSIFlow",
                message,
                NotificationType.INFORMATION
            )
        )
    }

    override fun update(e: AnActionEvent) {
        super.update(e)

        // Only show for log files
        val file = e.getData(CommonDataKeys.VIRTUAL_FILE)
        val isLogFile = file?.let {
            val extension = it.extension?.lowercase()
            extension in listOf("log", "txt", "ansi")
        } ?: false

        e.presentation.isEnabledAndVisible = e.project != null && isLogFile
    }
}
