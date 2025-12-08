package com.sambinelli.todolistroomp1.data

import com.sambinelli.todolistroomp1.model.Todo
import com.sambinelli.todolistroomp1.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepositoryImpl(
    private val dao: UserDao
) : UserRepository {

    override fun insert(email: String, senha: String, id: Long?) {
        val entity = id?.let {
            dao.getBy(it)?.copy(
                email = email,
                senha = senha,
            )
        } ?: UserEntity(
            email = email,
            senha = senha,
        )

        dao.insert(entity)
    }

    override fun getBy(id: Long): User? {
        return dao.getBy(id)?.let { entity ->
            User(
                id = entity.id,
                email = entity.email,
                senha = entity.senha,
            )
        }
    }

    override fun getByLogin(email: String, senha: String): User? {
        return dao.getByLogin(email, senha)?.let { entity ->
            User(
                id = entity.id,
                email = entity.email,
                senha = entity.senha,
            )
        }
    }


}