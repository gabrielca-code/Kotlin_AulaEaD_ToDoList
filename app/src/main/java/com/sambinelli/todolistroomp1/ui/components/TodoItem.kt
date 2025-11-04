package com.sambinelli.todolistroomp1.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sambinelli.todolistroomp1.model.Todo
import com.sambinelli.todolistroomp1.model.todo1
import com.sambinelli.todolistroomp1.model.todo2
import com.sambinelli.todolistroomp1.ui.theme.ToDoListRoomP1Theme

@Composable
fun TodoItem(
    todo: Todo,  //os estados "descem para os componentes
    onCompletedChange: (Boolean) -> Unit,  //e os eventos(acoes) sobem dos metodos os componentes para app
    onItemClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier   //recomendado sempre passar o modified nos componentes de tela
) {
    Surface(
        onClick = onItemClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        shadowElevation = 2.dp,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = todo.isCompleted,
                onCheckedChange = onCompletedChange,
            )

            Spacer(modifier = Modifier.width(8.dp))

            Column(
                modifier = Modifier
                    .weight(1f), //preencher completamente o espaco disponivel na column, os demais componentes tem tamanho fixo
            ) {
                Text(
                    text = todo.title,
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text( //Adicionado
                    text = todo.prioridade,
                    style = MaterialTheme.typography.bodyLarge
                )

                todo.description?.let {       //?. (Safe Call Operator): Verifica se "description" não é nulo
                                              // .let: Se não for nulo, executa o bloco de código dentro das chaves {}
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = todo.description,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = onDeleteClick
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete"
                )
            }
        }
    }
}

@Preview
@Composable
private fun TodoItemPreview() {
    ToDoListRoomP1Theme {
        TodoItem(
            todo = todo1,
            onCompletedChange = {},
            onItemClick = {},
            onDeleteClick = {},
        )
    }
}

@Preview
@Composable
private fun TodoItemCompletedPreview() {
    ToDoListRoomP1Theme {
        TodoItem(
            todo = todo2,
            onCompletedChange = {},
            onItemClick = {},
            onDeleteClick = {},
        )
    }
}