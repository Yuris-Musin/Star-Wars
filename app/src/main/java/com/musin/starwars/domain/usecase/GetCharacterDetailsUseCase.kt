package com.musin.starwars.domain.usecase

import com.musin.starwars.domain.repository.CharactersRepository
import com.musin.starwars.domain.entity.Character
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharacterDetailsUseCase @Inject constructor(
    private val repository: CharactersRepository
) {
    // ✅ Стала suspend-функцией
    // ✅ Принимает name: String
    // ✅ Возвращает Result<Character>, а не Flow
    suspend operator fun invoke(name: String): Result<Character> {
        return repository.getCharacterDetails(name)
    }
}