package com.musin.starwars.presentation.screen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.musin.starwars.domain.entity.Character
import com.musin.starwars.domain.repository.CharactersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import javax.inject.Inject
import kotlin.time.measureTime

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val repository: CharactersRepository
) : ViewModel() {

    private val _state = MutableStateFlow<CharactersListUiState>(CharactersListUiState.Loading)
    val state: StateFlow<CharactersListUiState> = _state.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _state.value = CharactersListUiState.Loading

            try {
                val dbCharacters = repository.getCharacters().first()

                if (dbCharacters.isNotEmpty()) {
                    _state.value = CharactersListUiState.Success(dbCharacters)
                    return@launch
                }

                val networkSuccess = try {
                    withTimeout(15000) {
                        repository.refreshCharacters()
                    }
                    true
                } catch (e: TimeoutCancellationException) {
                    false
                } catch (e: Exception) {
                    false
                }

                val freshCharacters = repository.getCharacters().first()
                _state.value = when {
                    freshCharacters.isNotEmpty() -> {
                        CharactersListUiState.Success(freshCharacters)
                    }
                    !networkSuccess -> {
                        CharactersListUiState.Error("Network timeout. Pull to retry.")
                    }
                    else -> {
                        CharactersListUiState.Empty
                    }
                }

            } catch (e: Exception) {
                _state.value = CharactersListUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _state.value = CharactersListUiState.Loading
            try {
                withTimeout(15000) {
                    repository.refreshCharacters()
                }
                val characters = repository.getCharacters().first()
                _state.value = if (characters.isEmpty()) {
                    CharactersListUiState.Empty
                } else {
                    CharactersListUiState.Success(characters)
                }
            } catch (e: Exception) {
                _state.value = CharactersListUiState.Error(e.message ?: "Refresh failed")
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        searchJob?.cancel()

        if (query.isBlank()) {
            val time = measureTime {
                loadData()
            }
            println("Time: $time")
            return
        }

        searchJob = viewModelScope.launch {
            _state.value = CharactersListUiState.Loading
            try {
                val characters = repository.searchCharacters(query).first()
                _state.value = if (characters.isEmpty()) {
                    CharactersListUiState.Empty
                } else {
                    CharactersListUiState.Success(characters)
                }
            } catch (e: Exception) {
                _state.value = CharactersListUiState.Error(e.message ?: "Search error")
            }
        }
    }
}

sealed interface CharactersListUiState {
    data object Loading : CharactersListUiState
    data object Empty : CharactersListUiState
    data class Success(val characters: List<Character>) : CharactersListUiState
    data class Error(val message: String) : CharactersListUiState
}