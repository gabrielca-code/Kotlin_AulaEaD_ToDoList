package com.sambinelli.todolistroomp1.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ExercicioDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: ExercicioEntity)

    @Delete
    suspend fun delete(entity: ExercicioEntity)

    @Query("SELECT * FROM exercicios")
    fun getAll(): Flow<List<ExercicioEntity>>

    @Query("SELECT * FROM exercicios WHERE id = :id")
    suspend fun getBy(id: Long): ExercicioEntity?

}