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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sambinelli.todolistroomp1.data.TodoDatabaseProvider
import com.sambinelli.todolistroomp1.data.TodoRepositoryImpl
import com.sambinelli.todolistroomp1.data.TreinoRepositoryImpl
import com.sambinelli.todolistroomp1.model.Todo
import com.sambinelli.todolistroomp1.model.Treino
import com.sambinelli.todolistroomp1.model.User
import com.sambinelli.todolistroomp1.navigation.AddEditRoute
import com.sambinelli.todolistroomp1.navigation.AddEditRouteTreino
import com.sambinelli.todolistroomp1.navigation.ListRouteExercicio
import com.sambinelli.todolistroomp1.ui.UiEvent
import com.sambinelli.todolistroomp1.ui.components.TodoItem
import com.sambinelli.todolistroomp1.ui.components.TreinoItem

@Composable
fun ListScreenTreino(
    idUser: Long,
    navigateToAddEditScreen: (id: Long?) -> Unit,
    navigateBack: () -> Unit,
) {

    val context = LocalContext.current.applicationContext
    val database = TodoDatabaseProvider.provide(context)
    val repository = TreinoRepositoryImpl(
        dao = database.treinoDao
    )
    val viewModel = viewModel<ListViewModelTreino> {
        ListViewModelTreino(
            repository = repository
        )
    }

    val treinos by viewModel.treinos.collectAsState()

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

                        is AddEditRouteTreino -> {
                            navigateToAddEditScreen(uiEvent.route.id)
                        }

                        is ListRouteExercicio -> {
                            navigateToAddEditScreen(uiEvent.route.id)
                        }
                    }
                }
            }
        }
    }

    ListContentTreino(
        treinos = treinos,
        onEvent = {
            viewModel.onEvent(it)
        }
    )

}

@Composable
fun ListContentTreino(
    treinos: List<Treino>,
    onEvent: (ListEventTreino) -> Unit

) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                onEvent(ListEventTreino.AddEdit(null))
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) {
        paddingValues ->
        LazyColumn(
            modifier = Modifier
                .consumeWindowInsets(paddingValues),
            contentPadding = PaddingValues(16.dp)
        ) {
            itemsIndexed(treinos) { index, treino ->
                TreinoItem(
                    treino = treino,
                    onItemClick = {
                        onEvent(ListEventTreino.AddEdit(treino.id))
                    },
                    onDeleteClick = {
                        onEvent(ListEventTreino.Delete(treino.id))
                    },
                    onItemOpen = {
                        onEvent(ListEventTreino.Open(treino.id))
                    }
                )
                if (index < treinos.lastIndex) {
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}