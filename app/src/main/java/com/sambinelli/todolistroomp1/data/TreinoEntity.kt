package com.sambinelli.todolistroomp1.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "treinos")
data class TreinoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val idUser: Long,
    val nome: String,
)

