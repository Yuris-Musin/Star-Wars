package com.musin.starwars.domain.usecase

import com.musin.starwars.domain.repository.CharactersRepository
import javax.inject.Inject

class RefreshCharactersUseCase @Inject constructor(
    private val charactersRepository: CharactersRepository
) {

    suspend operator fun invoke(): Result<Unit> = runCatching {
        charactersRepository.refreshCharacters()
    }
}