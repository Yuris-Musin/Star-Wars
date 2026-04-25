package com.musin.starwars.domain.repository

import com.musin.starwars.domain.entity.Character
import kotlinx.coroutines.flow.Flow

interface CharactersRepository {

    fun getCharacters(): Flow<Result<List<Character>>>

    //fun getCharacterDetails(characterId: Int): Flow<Result<Character>>
    suspend fun getCharacterDetails(name: String): Result<Character>

    suspend fun refreshCharacters(): Result<Unit>

    fun searchCharacters(query: String): Flow<Result<List<Character>>>

}