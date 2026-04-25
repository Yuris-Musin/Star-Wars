package com.musin.starwars.domain.usecase

import com.musin.starwars.domain.repository.CharactersRepository
import com.musin.starwars.domain.entity.Character
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchCharactersUseCase@Inject constructor(
    private val repository: CharactersRepository
) {

    operator fun invoke(query: String): Flow<Result<List<Character>>> {
        return repository.searchCharacters(query)
    }
}