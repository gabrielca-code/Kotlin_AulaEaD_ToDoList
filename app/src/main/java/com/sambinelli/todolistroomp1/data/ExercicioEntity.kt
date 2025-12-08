package com.sambinelli.todolistroomp1.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exercicios")
data class ExercicioEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val idTreino: Long,
    val equipamento: String,
    val repeticoes: Int,
    val peso: Double,
)
