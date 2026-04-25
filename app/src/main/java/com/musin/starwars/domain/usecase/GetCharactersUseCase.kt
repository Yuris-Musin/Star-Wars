package com.musin.starwars.domain.usecase

import com.musin.starwars.domain.repository.CharactersRepository
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val charactersRepository: CharactersRepository
) {

    operator fun invoke() = charactersRepository.getCharacters()
}