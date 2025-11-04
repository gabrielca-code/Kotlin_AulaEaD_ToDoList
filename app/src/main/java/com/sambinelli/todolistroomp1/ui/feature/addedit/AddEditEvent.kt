package com.sambinelli.todolistroomp1.ui.feature.addedit

sealed interface AddEditEvent {
    data class TitleChanged(val title: String) : AddEditEvent
    data class DescriptionChanged(val description: String) : AddEditEvent
    data class PrioridadeChanged(val prioridade: String) : AddEditEvent //Adicionado
    data object Save : AddEditEvent
}