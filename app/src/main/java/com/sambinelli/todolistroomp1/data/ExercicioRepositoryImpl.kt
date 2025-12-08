package com.sambinelli.todolistroomp1.data

import com.sambinelli.todolistroomp1.model.Exercicio
import com.sambinelli.todolistroomp1.model.Todo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ExercicioRepositoryImpl(
    private val dao: ExercicioDao
) : ExercicioRepository {

    override suspend fun insert(equipamento: String, idTreino: Long, repeticoes: Int, peso: Double, id: Long?) {
        val entity = id?.let {
            dao.getBy(it)?.copy(
                equipamento = equipamento,
                idTreino = idTreino,
                repeticoes = repeticoes,
                peso = peso
            )
        } ?: ExercicioEntity(
            equipamento = equipamento,
            idTreino = idTreino,
            repeticoes = repeticoes,
            peso = peso
        )

        dao.insert(entity)
    }

    override suspend fun delete(id: Long) {
        val existingEntity = dao.getBy(id) ?: return
        dao.delete(existingEntity)
    }

    override fun getAll(): Flow<List<Exercicio>> {
        return dao.getAll().map { entities ->
            entities.map { entity ->
                Exercicio(
                    id = entity.id,
                    equipamento = entity.equipamento,
                    idTreino = entity.idTreino,
                    repeticoes = entity.repeticoes,
                    peso = entity.peso
                )
            }
        }
    }

    override suspend fun getBy(id: Long): Exercicio? {
        return dao.getBy(id)?.let { entity ->
            Exercicio(
                id = entity.id,
                equipamento = entity.equipamento,
                idTreino = entity.idTreino,
                repeticoes = entity.repeticoes,
                peso = entity.peso
            )
        }
    }
}