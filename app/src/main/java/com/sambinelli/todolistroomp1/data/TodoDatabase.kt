package com.sambinelli.todolistroomp1.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [TodoEntity::class, UserEntity::class, TreinoEntity::class, ExercicioEntity::class],
    version = 3,
)
abstract class TodoDatabase : RoomDatabase() {
    abstract val todoDao: TodoDao
    abstract val userDao: UserDao
    abstract val treinoDao: TreinoDao
    abstract val exercicioDao: ExercicioDao

}

/*
abstract class UserDatabase : RoomDatabase() {
    abstract val userDao: UserDao
}

abstract class TreinoDatabase : RoomDatabase() {
    abstract val treinoDao: TreinoDao
}

abstract class ExercicioDatabase : RoomDatabase() {
    abstract val exercicioDao: ExercicioDao
}
*/


object TodoDatabaseProvider {

    @Volatile
    private var INSTANCE: TodoDatabase? = null

    fun provide(context: Context): TodoDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                TodoDatabase::class.java,
                "todo-app"
            ).fallbackToDestructiveMigration() //Adicionado
            .build()
            INSTANCE = instance
            instance
        }
    }
}