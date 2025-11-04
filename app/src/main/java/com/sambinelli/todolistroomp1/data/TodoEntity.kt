package com.sambinelli.todolistroomp1.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String?,
    val isCompleted: Boolean,
    val prioridade: String //Adicionado
)


//usar-se uma entidade e nao a classe de dominio (model)
// para manter o isolamento da app, caso mude de ROOM para outra lib de persistencia