package com.sambinelli.todolistroomp1.ui.feature.list

sealed interface ListEventTreino {

    data class Delete (val id: Long) : ListEventTreino
    data class AddEdit (val id: Long?): ListEventTreino
    data class Open (val id: Long?): ListEventTreino

}