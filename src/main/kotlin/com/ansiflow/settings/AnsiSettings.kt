package com.ansiflow.settings

import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.components.Service
import com.intellij.openapi.components.service

@State(
    name = "AnsiFlowSettings",
    storages = [Storage("AnsiFlowSettings.xml")]
)
@Service(Service.Level.APP)
class AnsiSettings : PersistentStateComponent<AnsiSettings.State> {
    data class State(
        var enabled: Boolean = true,
        var maxFileSizeMB: Int = 10
    )

    private var myState = State()

    override fun getState(): State = myState

    override fun loadState(state: State) {
        myState = state
    }

    companion object {
        fun getInstance(): AnsiSettings = service()
    }
}
