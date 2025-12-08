package com.sambinelli.todolistroomp1.model

data class Exercicio(
    val id: Long,
    val idTreino: Long,
    val equipamento: String,
    val repeticoes: Int,
    val peso: Double
)

// fake objects
val exercicio1 = Exercicio(
    id = 1,
    idTreino = 1,
    equipamento = "Leg Press",
    repeticoes = 10,
    peso = 100.00
)

// fake objects
val exercicio2 = Exercicio(
    id = 2,
    idTreino = 1,
    equipamento = "Leg Press",
    repeticoes = 8,
    peso = 120.00
)

// fake objects
val exercicio3 = Exercicio(
    id = 3,
    idTreino = 1,
    equipamento = "Leg Press",
    repeticoes = 6,
    peso = 140.00
)