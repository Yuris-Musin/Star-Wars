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

    private val id: Int = checkNotNull(savedStateHandle["characterId"])

    private val _state = MutableStateFlow<CharacterDetailUiState>(CharacterDetailUiState.Loading)
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getCharacterDetailsUseCase(id)
                .onSuccess { _state.value = CharacterDetailUiState.Success(it) }
                .onFailure { _state.value = CharacterDetailUiState.Error(it.message ?: "") }
        }
    }

    private fun loadDetails(id: Int) {
        viewModelScope.launch {
            _state.value = CharacterDetailUiState.Loading
            getCharacterDetailsUseCase(id) // Вызываем use case с именем
                .onSuccess { character ->
                    _state.value = CharacterDetailUiState.Success(character)
                }
                .onFailure { error ->
                    _state.value = CharacterDetailUiState.Error(error.message ?: "Неизвестная ошибка")
                }
        }
    }
}

sealed interface CharacterDetailUiState {
    data object Loading : CharacterDetailUiState
    data class Success(val character: Character) : CharacterDetailUiState
    data class Error(val message: String) : CharacterDetailUiState
}