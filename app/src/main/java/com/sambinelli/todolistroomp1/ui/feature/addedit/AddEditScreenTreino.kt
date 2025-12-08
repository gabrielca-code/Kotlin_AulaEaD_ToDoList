package com.sambinelli.todolistroomp1.ui.feature.addedit

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sambinelli.todolistroomp1.data.TodoDatabaseProvider
import com.sambinelli.todolistroomp1.data.TodoRepositoryImpl
import com.sambinelli.todolistroomp1.data.TreinoRepositoryImpl
import com.sambinelli.todolistroomp1.ui.UiEvent
import com.sambinelli.todolistroomp1.ui.theme.ToDoListRoomP1Theme

@Composable
fun AddEditScreenTreino(
    id: Long?,
    navigateBack: () -> Unit,
) {
    val context = LocalContext.current.applicationContext
    val database = TodoDatabaseProvider.provide(context)
    val repository = TreinoRepositoryImpl(
        dao = database.treinoDao
    )
    val viewModel = viewModel<AddEditViewModelTreino> {
        AddEditViewModelTreino(
            id = id,
            idUser = 1,
            repository = repository
        )
    }

    val nome = viewModel.nome

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { uiEvent ->
            when (uiEvent) {
                is UiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(
                        message = uiEvent.message,
                    )
                }

                UiEvent.NavigateBack -> {
                    navigateBack()
                }

                is UiEvent.Navigate<*> -> {
                }
            }
        }
    }



    AddEditContent(
        nome = nome,
        snackbarHostState = snackbarHostState,
        onEvent = {
            viewModel.onEvent(it)
        }
    )

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditContent(
    nome: String,
    snackbarHostState: SnackbarHostState,
    onEvent: (AddEditEventTreino) -> Unit,
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onEvent(AddEditEventTreino.Save)
                }
            ) {
                Icon(Icons.Default.Check, contentDescription = "Save")
            }
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .consumeWindowInsets(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                value = nome,
                onValueChange = {
                    onEvent(
                        AddEditEventTreino.NomeChanged(it)
                    )
                },
                placeholder = {
                    Text(text = "Nome do treino")
                }
            )
        }
    }
}