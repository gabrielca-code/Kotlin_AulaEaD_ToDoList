package com.sambinelli.todolistroomp1.ui.feature.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sambinelli.todolistroomp1.data.UserRepository
import com.sambinelli.todolistroomp1.navigation.AddEditRouteTreino
import com.sambinelli.todolistroomp1.navigation.ListRouteTreino
import com.sambinelli.todolistroomp1.ui.UiEvent
import com.sambinelli.todolistroomp1.ui.UiEvent.Navigate
import com.sambinelli.todolistroomp1.ui.feature.list.ListScreenTreino
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val repository: UserRepository
): ViewModel() {

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    var email by mutableStateOf("")
        private set

    var senha by mutableStateOf("")
        private set

    fun onEvent(event: RegisterEvent) {
        when (event) {

            is RegisterEvent.EmailChanged -> {
                email = event.email
            }

            is RegisterEvent.SenhaChanged -> {
                senha = event.senha
            }

            is RegisterEvent.Cadastrar -> {
                login(event.email, event.senha)
            }
        }
    }

    private fun login(email: String, senha: String) {
        repository.insert(email, senha) //Adicionado
        //_uiEvent.send(UiEvent.NavigateBack)
    }

}