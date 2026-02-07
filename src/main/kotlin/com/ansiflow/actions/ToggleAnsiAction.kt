package com.ansiflow.actions

import com.ansiflow.settings.AnsiSettings
import com.intellij.codeInsight.daemon.DaemonCodeAnalyzer
import com.intellij.notification.Notification
import com.intellij.notification.NotificationType
import com.intellij.notification.Notifications
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.ToggleAction

class ToggleAnsiAction : ToggleAction() {
    override fun isSelected(e: AnActionEvent): Boolean {
        return AnsiSettings.getInstance().state.enabled
    }

    override fun setSelected(e: AnActionEvent, state: Boolean) {
        AnsiSettings.getInstance().state.enabled = state

        // Trigger editor refresh
        e.project?.let { project ->
            DaemonCodeAnalyzer.getInstance(project).restart()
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
        e.presentation.isEnabledAndVisible = e.project != null
    }
}
