package com.sambinelli.todolistroomp1.model

data class User(
    val id: Long,
    val email: String,
    val senha: String,
)

// fake objects
val user1 = User(
    id = 1,
    email = "email@email.com",
    senha = "123",
)