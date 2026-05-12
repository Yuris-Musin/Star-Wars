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

    private val id: Int = savedStateHandle.get<String>("characterId")?.toIntOrNull()
        ?: throw IllegalArgumentException("Invalid characterId")

    private val _state = MutableStateFlow<CharacterDetailUiState>(CharacterDetailUiState.Loading)
    val state = _state.asStateFlow()

    init {
        loadDetails()
    }

    fun loadDetails() {
        viewModelScope.launch {
            _state.value = CharacterDetailUiState.Loading
            try {
                val character = getCharacterDetailsUseCase(id)
                _state.value = CharacterDetailUiState.Success(character)
            } catch (error: Exception) {
                _state.value = CharacterDetailUiState.Error(
                    error.message ?: "Unknown error"
                )
            }
        }
    }
}

sealed interface CharacterDetailUiState {
    data object Loading : CharacterDetailUiState
    data class Success(val character: Character) : CharacterDetailUiState
    data class Error(val message: String) : CharacterDetailUiState
}