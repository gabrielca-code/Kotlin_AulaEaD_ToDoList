package com.sambinelli.todolistroomp1.ui.feature.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sambinelli.todolistroomp1.data.ExercicioRepository
import com.sambinelli.todolistroomp1.navigation.AddEditRoute
import com.sambinelli.todolistroomp1.ui.UiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ListViewModelExercicio(
    private val repository: ExercicioRepository
): ViewModel() {

    val exercicios = repository.getAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun onEvent(event: ListEventExercicio) {
        when (event) {
            is ListEventExercicio.Delete -> {
                delete(event.id)
            }
            is ListEventExercicio.AddEdit -> {
                viewModelScope.launch {
                    _uiEvent.send(UiEvent.Navigate(AddEditRoute(event.id))) //alterar isso provavelmente
                }
            }
        }
    }

    private fun delete(id: Long) {
        viewModelScope.launch {
            repository.delete(id)
        }
    }

}