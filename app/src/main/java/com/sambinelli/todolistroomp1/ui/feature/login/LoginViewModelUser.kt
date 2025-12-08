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
import com.sambinelli.todolistroomp1.navigation.AddUserRoute
import com.sambinelli.todolistroomp1.navigation.ListRouteTreino
import com.sambinelli.todolistroomp1.ui.UiEvent
import com.sambinelli.todolistroomp1.ui.UiEvent.Navigate
import com.sambinelli.todolistroomp1.ui.feature.list.ListScreenTreino
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class LoginViewModelUser(
    private val repository: UserRepository
): ViewModel() {

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    var email by mutableStateOf("")
        private set

    var senha by mutableStateOf("")
        private set

    var idUser by mutableLongStateOf(0)
        private set

    fun onEvent(event: LoginEventUser) {
        when (event) {
            is LoginEventUser.EmailChanged -> {
                email = event.email
            }

            is LoginEventUser.SenhaChanged -> {
                senha = event.senha
            }

            is LoginEventUser.AddEdit -> {
                viewModelScope.launch {
                    _uiEvent.send(Navigate(AddUserRoute)) //alterar isso provavelmente
                }
            }

            is LoginEventUser.Logar -> {
                //login(event.email,event.senha)
                viewModelScope.launch {
                    _uiEvent.send(Navigate(ListRouteTreino(1))) //alterar isso provavelmente
                }

            }
        }
    }

    private fun login(email: String, senha: String) {
        val usuario = repository.getByLogin(email, senha)
        idUser = usuario?.id?: 0
    }

}