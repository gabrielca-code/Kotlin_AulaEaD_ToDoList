package com.sambinelli.todolistroomp1.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [TodoEntity::class],
    version = 2,
)
abstract class TodoDatabase : RoomDatabase() {

    abstract val todoDao: TodoDao
}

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