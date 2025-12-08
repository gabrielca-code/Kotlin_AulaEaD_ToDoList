package com.sambinelli.todolistroomp1.ui.feature.addedit

sealed interface AddEditEventTreino {

    data class NomeChanged(val nome: String) : AddEditEventTreino
    data object Save : AddEditEventTreino
}