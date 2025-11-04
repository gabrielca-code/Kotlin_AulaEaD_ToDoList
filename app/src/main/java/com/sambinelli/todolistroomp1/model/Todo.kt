package com.sambinelli.todolistroomp1.model

data class Todo(
    val id: Long,
    val title: String,
    val description: String?,
    val isCompleted: Boolean,
    val prioridade: String //Adicionado
)

// fake objects
val todo1 = Todo(
    id = 1,
    title = "Todo 1",
    description = "Description for Todo 1",
    isCompleted = false,
    prioridade = "Baixa" //Adicionado
)

val todo2 = Todo(
    id = 2,
    title = "Todo 2",
    description = "Description for Todo 2",
    isCompleted = true,
    prioridade = "Média" //Adicionado
)

val todo3 = Todo(
    id = 3,
    title = "Todo 3",
    description = "Description for Todo 3",
    isCompleted = false,
    prioridade = "Alta" //Adicionado
)


