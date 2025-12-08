package com.sambinelli.todolistroomp1.ui.feature.login

interface RegisterEvent {

    data class EmailChanged(val email: String) : RegisterEvent
    data class SenhaChanged(val senha: String) : RegisterEvent
    data class Cadastrar(val email: String, val senha: String) : RegisterEvent
    data object Save : RegisterEvent
}