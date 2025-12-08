package com.sambinelli.todolistroomp1.ui.feature.list

sealed interface ListEventExercicio {

    data class Delete (val id: Long) : ListEventExercicio
    data class AddEdit (val id: Long?): ListEventExercicio

}