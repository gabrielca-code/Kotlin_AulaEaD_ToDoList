package com.sambinelli.todolistroomp1.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(entity: UserEntity)

    @Query("SELECT * FROM users WHERE id = :id")
    fun getBy(id: Long): UserEntity?

    @Query("SELECT * FROM users WHERE email = :email AND senha = :senha")
    fun getByLogin(email: String, senha: String): UserEntity?
}