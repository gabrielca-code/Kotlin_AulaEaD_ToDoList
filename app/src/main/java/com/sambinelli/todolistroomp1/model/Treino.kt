package com.sambinelli.todolistroomp1.model

data class Treino(
    val id: Long,
    val idUser: Long,
    val nome: String,
)

// fake objects
val treino1 = Treino(
    id = 1,
    idUser = 1,
    nome = "Treino Fake",
)

// fake objects
val treino2 = Treino(
    id = 2,
    idUser = 1,
    nome = "Treino Fake 2",
)