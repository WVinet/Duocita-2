package com.example.duocita.controller.chatMatch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.duocita.model.Match
import com.example.duocita.model.Profile
import com.example.duocita.repository.MatchRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class MatchUiState(
    val profilesToSwipe: List<Profile> = emptyList(),
    val matchesList: List<Match> = emptyList(),
    val isLoadingProfiles: Boolean = false,
    val isLoadingMatches: Boolean = false,
    val swipeError: String? = null,
    val matchFoundMessage: String? = null
)


class MatchViewModel: ViewModel(){

    private val _state = MutableStateFlow(MatchUiState())
    val state: StateFlow<MatchUiState> = _state.asStateFlow()


    private val currentUserId: Long = 1

    init {
        loadProfilesToSwipe()
        loadMatches()
    }

    private fun loadProfilesToSwipe() {
        viewModelScope.launch {
            _state.update { it.copy(isLoadingProfiles = true, swipeError = null) }

            MatchRepository.getProfilesToSwipe(currentUserId).fold(
                onSuccess = { profiles ->
                    _state.update { it.copy(isLoadingProfiles = false, profilesToSwipe = profiles) }
                },
                onFailure = { error ->
                    _state.update { it.copy(isLoadingProfiles = false, swipeError = "Error al cargar perfiles: ${error.message}") }
                }
            )
        }
    }

    fun loadMatches() {
        viewModelScope.launch {
            _state.update { it.copy(isLoadingMatches = true, swipeError = null) }
            MatchRepository.getMyMatches(currentUserId).fold(
                onSuccess = { matches ->
                    _state.update { it.copy(isLoadingMatches = false, matchesList = matches) }
                },
                onFailure = { error ->
                    _state.update { it.copy(isLoadingMatches = false, swipeError = "Error al cargar matches: ${error.message}") }
                }
            )
        }
    }


    fun performLike(targetUserId: Long) {
        viewModelScope.launch {
            MatchRepository.likeProfile(currentUserId, targetUserId).fold(
                onSuccess = { message ->
                    if (message == "Match!") {
                        _state.update { it.copy(matchFoundMessage = "¡MATCH ENCONTRADO!") }
                        loadMatches()
                    }

                    _state.update { st ->
                        st.copy(profilesToSwipe = st.profilesToSwipe.filterNot { it.id == targetUserId })
                    }
                },
                onFailure = { error ->
                    _state.update { it.copy(swipeError = "Error al dar Like: ${error.message}") }
                }
            )
        }
    }


    fun performDislike(targetUserId: Long) {
        viewModelScope.launch {

            _state.update { st ->
                st.copy(profilesToSwipe = st.profilesToSwipe.filterNot { it.id == targetUserId })
            }
        }
    }


    fun clearMessages() {
        _state.update { it.copy(swipeError = null, matchFoundMessage = null) }
    }


}