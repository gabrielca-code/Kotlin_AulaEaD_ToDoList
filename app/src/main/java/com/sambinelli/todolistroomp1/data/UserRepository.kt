package com.sambinelli.todolistroomp1.data

import com.sambinelli.todolistroomp1.model.Todo
import com.sambinelli.todolistroomp1.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    fun insert(email: String, senha: String, id: Long? = null)

    fun getBy(id: Long): User?

    fun getByLogin(email: String, senha: String) : User?
}