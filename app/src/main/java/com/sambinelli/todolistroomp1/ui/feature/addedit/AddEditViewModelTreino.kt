package com.sambinelli.todolistroomp1.ui.feature.addedit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sambinelli.todolistroomp1.data.TodoRepository
import com.sambinelli.todolistroomp1.data.TreinoRepository
import com.sambinelli.todolistroomp1.ui.UiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class AddEditViewModelTreino(
    private val id: Long? = null,
    private val idUser: Long,
    private val repository: TreinoRepository,
) : ViewModel() {

    var nome by mutableStateOf("")
        private set

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        id?.let {
            viewModelScope.launch {
                val treino = repository.getBy(it)
                nome = treino?.nome ?: ""
            }
        }
    }

    fun onEvent(event: AddEditEventTreino) {
        when (event) {
            is AddEditEventTreino.NomeChanged -> {
                nome = event.nome
            }

            AddEditEventTreino.Save -> {
                saveTreino()
            }
        }
    }

    private fun saveTreino() {
        viewModelScope.launch {
            if (nome.isBlank()) {
                _uiEvent.send(UiEvent.ShowSnackbar("Nome cannot be empty"))
                return@launch
            }
            repository.insert(nome, idUser, id) //Adicionado
            _uiEvent.send(UiEvent.NavigateBack)
        }
    }
}