package com.sambinelli.todolistroomp1.data

import com.sambinelli.todolistroomp1.model.Todo
import com.sambinelli.todolistroomp1.model.Treino
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TreinoRepositoryImpl(
    private val dao: TreinoDao
) : TreinoRepository {

    override suspend fun insert(nome: String, idUser: Long, id: Long?) {
        val entity = id?.let {
            dao.getBy(it)?.copy(
                nome = nome,
                idUser = idUser
            )
        } ?: TreinoEntity(
            nome = nome,
            idUser = idUser
        )

        dao.insert(entity)
    }

    override suspend fun delete(id: Long) {
        val existingEntity = dao.getBy(id) ?: return
        dao.delete(existingEntity)
    }

    override fun getAll(): Flow<List<Treino>> {
        return dao.getAll().map { entities ->
            entities.map { entity ->
                Treino(
                    id = entity.id,
                    idUser = entity.idUser,
                    nome = entity.nome
                )
            }
        }
    }

    override suspend fun getBy(id: Long): Treino? {
        return dao.getBy(id)?.let { entity ->
            Treino(
                id = entity.id,
                idUser = entity.idUser,
                nome = entity.nome
            )
        }
    }
}