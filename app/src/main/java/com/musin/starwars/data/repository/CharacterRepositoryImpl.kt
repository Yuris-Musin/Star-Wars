package com.musin.starwars.data.repository

import com.musin.starwars.data.local.CharacterDao
import com.musin.starwars.data.mapper.toDbModel
import com.musin.starwars.data.mapper.toDomain
import com.musin.starwars.data.remote.CharactersApiService
import com.musin.starwars.domain.entity.Character
import com.musin.starwars.domain.repository.CharactersRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: CharactersApiService,
    private val dao: CharacterDao
) : CharactersRepository {

    override fun getCharacters(): Flow<Result<List<Character>>> {
        return dao.getAllCharacters().map {
            Result.success(it.map { db -> db.toDomain() })
        }
    }

    override suspend fun getCharacterDetails(id: Int): Result<Character> =
        runCatching {
            dao.getCharacterById(id)?.toDomain()
                ?: throw Exception("Character not found")
        }

    override suspend fun refreshCharacters(): Result<Unit> = runCatching {
        val response = api.loadCharacters()
        val dbModels = response.results.map { it.toDbModel() }
        dao.insertCharacters(dbModels)
    }

    override fun searchCharacters(query: String): Flow<Result<List<Character>>> {
        return dao.searchCharacters(query).map {
            Result.success(it.map { db -> db.toDomain() })
        }
    }
}