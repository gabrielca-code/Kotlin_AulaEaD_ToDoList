package com.sambinelli.todolistroomp1.ui.feature.addedit

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sambinelli.todolistroomp1.data.TodoDatabaseProvider
import com.sambinelli.todolistroomp1.data.TodoRepositoryImpl

class AddEditViewModelFactory(
    private val id: Long?,
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val database = TodoDatabaseProvider.provide(context)
        val repository = TodoRepositoryImpl(database.todoDao)

        @Suppress("UNCHECKED_CAST")
        return AddEditViewModel(id, repository) as T
    }
}
