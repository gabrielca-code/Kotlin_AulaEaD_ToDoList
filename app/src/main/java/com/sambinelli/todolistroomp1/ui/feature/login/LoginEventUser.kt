package com.sambinelli.todolistroomp1.ui.feature.login

import com.sambinelli.todolistroomp1.ui.feature.addedit.AddEditEvent
import com.sambinelli.todolistroomp1.ui.feature.list.ListEventTreino

interface LoginEventUser {

    data class EmailChanged(val email: String) : LoginEventUser
    data class SenhaChanged(val senha: String) : LoginEventUser
    data class Logar(val email: String, val senha: String) : LoginEventUser
    data class AddEdit (val id: Long?): LoginEventUser
    data object Save : LoginEventUser
}