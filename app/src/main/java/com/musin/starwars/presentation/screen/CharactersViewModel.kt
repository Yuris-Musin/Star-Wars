package com.musin.starwars.presentation.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.musin.starwars.domain.entity.Character
import com.musin.starwars.domain.usecase.GetCharactersUseCase
import com.musin.starwars.domain.usecase.RefreshCharactersUseCase
import com.musin.starwars.domain.usecase.SearchCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase,
    private val refreshCharactersUseCase: RefreshCharactersUseCase,
    private val searchCharactersUseCase: SearchCharactersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<CharactersListUiState>(CharactersListUiState.Loading)
    val uiState: StateFlow<CharactersListUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        observeCharacters()
        refresh()
    }

    private fun observeCharacters() {
        getCharactersUseCase()
            .onEach { result ->
                result.fold(
                    onSuccess = { characters ->
                        if (characters.isNotEmpty()) {
                            _uiState.value = CharactersListUiState.Success(characters)
                        }
                    },
                    onFailure = { error ->
                        // Ошибки от БД тоже стоит обрабатывать
                        if (_uiState.value is CharactersListUiState.Loading) {
                            _uiState.value = CharactersListUiState.Error(
                                error.message ?: "Ошибка чтения из базы"
                            )
                        }
                    }
                )
            }.launchIn(viewModelScope)
    }

    fun refresh() {
        viewModelScope.launch {
            if (_uiState.value !is CharactersListUiState.Success) {
                _uiState.value = CharactersListUiState.Loading
            }

            refreshCharactersUseCase()
                .onFailure { error ->
                    _uiState.value = CharactersListUiState.Error(
                        error.message ?: "Ошибка загрузки"
                    )
                }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        searchCharactersUseCase(query)
            .onEach { result ->
                result.fold(
                    onSuccess = { characters ->
                        _uiState.value = CharactersListUiState.Success(characters)
                    },
                    onFailure = { error ->
                        _uiState.value = CharactersListUiState.Error(
                            error.message ?: "Ошибка поиска"
                        )
                    }
                )
            }.launchIn(viewModelScope)
    }
}

sealed interface CharactersListUiState {
    data object Loading : CharactersListUiState
    data class Success(val characters: List<Character>) : CharactersListUiState
    data class Error(val message: String) : CharactersListUiState
}