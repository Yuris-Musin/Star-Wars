package com.musin.starwars.domain.repository

import com.musin.starwars.domain.entity.Character
import kotlinx.coroutines.flow.Flow

interface CharactersRepository {

    fun getCharacters(): Flow<List<Character>>

    suspend fun getCharacterDetails(id: Int): Character

    suspend fun refreshCharacters()

    fun searchCharacters(query: String): Flow<List<Character>>
}