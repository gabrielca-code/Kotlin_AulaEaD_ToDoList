package com.sambinelli.todolistroomp1.data

import com.sambinelli.todolistroomp1.model.Todo
import com.sambinelli.todolistroomp1.model.Treino
import kotlinx.coroutines.flow.Flow

interface TreinoRepository {

    suspend fun insert(nome: String, idUser: Long, id: Long? = null)

    suspend fun delete(id: Long)

    fun getAll(): Flow<List<Treino>>

    suspend fun getBy(id: Long): Treino?
}