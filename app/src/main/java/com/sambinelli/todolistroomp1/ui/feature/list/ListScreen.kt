package com.sambinelli.todolistroomp1.ui.feature.list

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sambinelli.todolistroomp1.data.TodoDatabaseProvider
import com.sambinelli.todolistroomp1.data.TodoRepositoryImpl
import com.sambinelli.todolistroomp1.model.Todo
import com.sambinelli.todolistroomp1.model.todo1
import com.sambinelli.todolistroomp1.model.todo2
import com.sambinelli.todolistroomp1.model.todo3
import com.sambinelli.todolistroomp1.navigation.AddEditRoute
import com.sambinelli.todolistroomp1.ui.UiEvent
import com.sambinelli.todolistroomp1.ui.components.TodoItem
import com.sambinelli.todolistroomp1.ui.theme.ToDoListRoomP1Theme

@Composable
fun ListScreen(
    navigateToAddEditScreen: (id: Long?) -> Unit
) {

    val context = LocalContext.current.applicationContext
    val database = TodoDatabaseProvider.provide(context)
    val repository = TodoRepositoryImpl(
        dao = database.todoDao
    )
    val viewModel = viewModel<ListViewModel> {
        ListViewModel(
            repository = repository
        )
    }

    val todos by viewModel.todos.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { uiEvent ->
            when (uiEvent) {
                is UiEvent.ShowSnackbar -> {
                }

                UiEvent.NavigateBack -> {
                }

                is UiEvent.Navigate<*> -> {
                    when(uiEvent.route){
                        is AddEditRoute -> {
                            navigateToAddEditScreen(uiEvent.route.id)
                        }
                    }
                }
            }
        }
    }

    ListContent(
        todos = todos,
        onEvent = {
            viewModel.onEvent(it)
        }
    )
}

@Composable
fun ListContent(
    todos: List<Todo>,
    onEvent: (ListEvent) -> Unit

) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                onEvent(ListEvent.AddEdit(null))
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .consumeWindowInsets(paddingValues),
            contentPadding = PaddingValues(16.dp)
        ) {
            //items (listOf("1", "2", "3"))
            itemsIndexed(todos) { index, todo ->
                TodoItem(
                    todo = todo,
                    onCompletedChange = {
                        onEvent(ListEvent.CompleteChanged(todo.id, it))
                    },
                    onItemClick = {
                        onEvent(ListEvent.AddEdit(todo.id))
                    },
                    onDeleteClick = {
                        onEvent(ListEvent.Delete(todo.id))
                    }
                )
                if (index < todos.lastIndex) {
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Preview
@Composable
private fun ListContentPreview() {
    ToDoListRoomP1Theme  {
        ListContent(
            todos = listOf(
                todo1,
                todo2,
                todo3,
            ),
            onEvent = {}
        )
    }
}


//navigateToAddEditScreen: (id: Long?) -> Unit   //deixa a resposabilidade de navegacao para classe TodoNavHost
// .consumeWindowInsets(paddingValues),  //padding na listagem (pega it do scaffold)
