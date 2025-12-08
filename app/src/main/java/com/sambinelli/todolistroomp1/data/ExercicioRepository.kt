package com.sambinelli.todolistroomp1.data

import com.sambinelli.todolistroomp1.model.Exercicio
import com.sambinelli.todolistroomp1.model.Todo
import com.sambinelli.todolistroomp1.model.User
import kotlinx.coroutines.flow.Flow

interface ExercicioRepository {

    suspend fun insert(equipamento: String, idTreino: Long, repeticoes: Int, peso: Double, id: Long? = null)

    suspend fun delete(id: Long)

    fun getAll(): Flow<List<Exercicio>>

    suspend fun getBy(id: Long): Exercicio?

}