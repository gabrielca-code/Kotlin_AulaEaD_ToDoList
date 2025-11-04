package com.sambinelli.todolistroomp1.data

import com.sambinelli.todolistroomp1.model.Todo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl(
    private val dao: TodoDao
) : TodoRepository {

    override suspend fun insert(title: String, description: String?, id: Long?, prioridade: String) { //Adicionado
        val entity = id?.let {
            dao.getBy(it)?.copy(
                title = title,
                description = description,
                prioridade = prioridade //Adicionado
            )
        } ?: TodoEntity(
            title = title,
            description = description,
            isCompleted = false,
            prioridade = prioridade //Adicionado
        )

        dao.insert(entity)
    }

    override suspend fun updateCompleted(id: Long, isCompleted: Boolean) {
        val existingEntity = dao.getBy(id) ?: return
        val updatedEntity = existingEntity.copy(isCompleted = isCompleted)
        dao.insert(updatedEntity)
    }

    override suspend fun delete(id: Long) {
        val existingEntity = dao.getBy(id) ?: return
        dao.delete(existingEntity)
    }

    override fun getAll(): Flow<List<Todo>> {
        return dao.getAll().map { entities ->
            entities.map { entity ->
                Todo(
                    id = entity.id,
                    title = entity.title,
                    description = entity.description,
                    isCompleted = entity.isCompleted,
                    prioridade = entity.prioridade //Adicionado
                )
            }
        }
    }

    override suspend fun getBy(id: Long): Todo? {
        return dao.getBy(id)?.let { entity ->
            Todo(
                id = entity.id,
                title = entity.title,
                description = entity.description,
                isCompleted = entity.isCompleted,
                prioridade = entity.prioridade //Adicionado
            )
        }
    }
}