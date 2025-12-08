package com.sambinelli.todolistroomp1.ui.feature.addedit

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sambinelli.todolistroomp1.data.TodoDatabaseProvider
import com.sambinelli.todolistroomp1.data.TodoRepositoryImpl
import com.sambinelli.todolistroomp1.data.TreinoRepositoryImpl

class AddEditViewModelFactoryTreino(
    private val id: Long?,
    private val idUser: Long,
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val database = TodoDatabaseProvider.provide(context)
        val repository = TreinoRepositoryImpl(database.treinoDao)

        @Suppress("UNCHECKED_CAST")
        return AddEditViewModelTreino(id, idUser, repository) as T
    }
}