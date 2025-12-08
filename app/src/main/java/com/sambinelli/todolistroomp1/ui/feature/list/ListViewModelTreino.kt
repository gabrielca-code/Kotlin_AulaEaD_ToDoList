package com.sambinelli.todolistroomp1.ui.feature.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sambinelli.todolistroomp1.data.TreinoRepository
import com.sambinelli.todolistroomp1.navigation.AddEditRoute
import com.sambinelli.todolistroomp1.navigation.AddEditRouteTreino
import com.sambinelli.todolistroomp1.navigation.ListRouteExercicio
import com.sambinelli.todolistroomp1.ui.UiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ListViewModelTreino(
    private val repository: TreinoRepository
): ViewModel() {

    val treinos = repository.getAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun onEvent(event: ListEventTreino) {
        when (event) {
            is ListEventTreino.Delete -> {
                delete(event.id)
            }
            is ListEventTreino.AddEdit -> {
                viewModelScope.launch {
                    _uiEvent.send(UiEvent.Navigate(AddEditRouteTreino(event.id))) //alterar isso provavelmente
                }
            }
            is ListEventTreino.Open -> {
                viewModelScope.launch {
                    _uiEvent.send(UiEvent.Navigate(ListRouteExercicio(event.id?: 1))) //alterar isso provavelmente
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