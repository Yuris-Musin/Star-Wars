package com.musin.starwars.domain.usecase

import com.musin.starwars.domain.repository.CharactersRepository
import com.musin.starwars.domain.entity.Character
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharacterDetailsUseCase @Inject constructor(
    private val repository: CharactersRepository
) {
    suspend operator fun invoke(id: Int): Result<Character> {
        return repository.getCharacterDetails(id)
    }
}