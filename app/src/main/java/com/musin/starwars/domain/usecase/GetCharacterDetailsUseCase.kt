package com.musin.starwars.domain.usecase

import com.musin.starwars.domain.repository.CharactersRepository
import com.musin.starwars.domain.entity.Character
import javax.inject.Inject

class GetCharacterDetailsUseCase @Inject constructor(
    private val repository: CharactersRepository
) {
    suspend operator fun invoke(id: Int): Character {
        return repository.getCharacterDetails(id)
    }
}