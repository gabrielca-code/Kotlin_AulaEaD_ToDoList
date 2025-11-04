package com.sambinelli.todolistroomp1.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: TodoEntity)

    @Delete
    suspend fun delete(entity: TodoEntity)

    @Query("SELECT * FROM todos")
    fun getAll(): Flow<List<TodoEntity>>

    @Query("SELECT * FROM todos WHERE id = :id")
    suspend fun getBy(id: Long): TodoEntity?
}


//onConflict: se ja existir, sobrescreve. Vamos usar insert para inserir e atualizar
//suspend: usa coreroutines do android (uso assincrono)
//flow: arquitetura reativa - fica escutando todos os metodos de manupulam essa lista. se ocorrerem mudancas, ele atualiza automaticamente

