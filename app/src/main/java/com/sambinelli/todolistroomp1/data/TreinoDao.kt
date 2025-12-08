package com.sambinelli.todolistroomp1.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TreinoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: TreinoEntity)

    @Delete
    suspend fun delete(entity: TreinoEntity)

    @Query("SELECT * FROM treinos")
    fun getAll(): Flow<List<TreinoEntity>>

    @Query("SELECT * FROM treinos WHERE id = :id")
    suspend fun getBy(id: Long): TreinoEntity?
}