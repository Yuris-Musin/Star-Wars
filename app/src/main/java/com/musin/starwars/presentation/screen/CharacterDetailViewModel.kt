package com.musin.starwars.presentation.screen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.musin.starwars.domain.entity.Character
import com.musin.starwars.domain.usecase.GetCharacterDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getCharacterDetailsUseCase: GetCharacterDetailsUseCase
) : ViewModel() {

    private val characterName: String? = savedStateHandle["characterName"]

    private val _uiState = MutableStateFlow<CharacterDetailUiState>(CharacterDetailUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        if (characterName != null) {
            loadDetails(characterName)
        } else {
            _uiState.value = CharacterDetailUiState.Error("Имя персонажа не было передано")
        }
    }

    private fun loadDetails(name: String) {
        viewModelScope.launch {
            _uiState.value = CharacterDetailUiState.Loading
            getCharacterDetailsUseCase(name) // Вызываем use case с именем
                .onSuccess { character ->
                    _uiState.value = CharacterDetailUiState.Success(character)
                }
                .onFailure { error ->
                    _uiState.value = CharacterDetailUiState.Error(error.message ?: "Неизвестная ошибка")
                }
        }
    }
}

sealed interface CharacterDetailUiState {
    data object Loading : CharacterDetailUiState
    data class Success(val character: Character) : CharacterDetailUiState
    data class Error(val message: String) : CharacterDetailUiState
}