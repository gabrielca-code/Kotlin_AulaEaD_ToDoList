package com.sambinelli.todolistroomp1.ui.feature.addedit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sambinelli.todolistroomp1.data.TodoRepository
import com.sambinelli.todolistroomp1.ui.UiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class AddEditViewModel(
    private val id: Long? = null,
    private val repository: TodoRepository,
) : ViewModel() {

    var title by mutableStateOf("")
        private set

    var description by mutableStateOf<String?>(null)
        private set

    var prioridade by mutableStateOf("") //Adicionado
        private set

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        id?.let {
            viewModelScope.launch {
                val todo = repository.getBy(it)
                title = todo?.title ?: ""
                description = todo?.description
                prioridade = todo?.prioridade ?: "" //Adicionado
            }
        }
    }

    fun onEvent(event: AddEditEvent) {
        when (event) {
            is AddEditEvent.TitleChanged -> {
                title = event.title
            }

            is AddEditEvent.DescriptionChanged -> {
                description = event.description
            }

            is AddEditEvent.PrioridadeChanged -> { //Adicionado
                prioridade = event.prioridade
            }

            AddEditEvent.Save -> {
                saveTodo()
            }
        }
    }

    private fun saveTodo() {
        viewModelScope.launch {
            if (title.isBlank()) {
                _uiEvent.send(UiEvent.ShowSnackbar("Title cannot be empty"))
                return@launch
            }
            repository.insert(title, description, id, prioridade) //Adicionado
            _uiEvent.send(UiEvent.NavigateBack)
        }
    }
}


//private set - Define que apenas a escrita (setter) é privada, ou seja:
//A variável pode ser lida de fora da classe
//Apenas a própria classe pode modificar seu valor


//viewModelScope.launch { // como vai trabalhar com coroutines (assincrono), tem que inicializar

//private val _uiEvent = Channel<UiEvent>()
//Cria um Channel privado que pode enviar eventos do tipo UiEvent
//Channel é como um "tubo" para enviar dados de forma assíncrona
//É privado para que só a própria classe possa enviar eventos

//val uiEvent = _uiEvent.receiveAsFlow()
//Converte o Channel em um Flow público para leitura
//A UI pode "escutar" esse Flow para receber eventos
//É público para que a UI possa observar os eventos

//O _ (underscore) no início de _uiEvent é uma convenção de nomenclatura em Kotlin para indicar uma
// propriedade de suporte (backing property) que é privada.

//return@launch, return do launch, nao segue


//init - Executa automaticamente quando o ViewModel é criado