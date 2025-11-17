package com.example.duocita.controller.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.example.duocita.model.Profile
import com.example.duocita.model.Photo
import com.example.duocita.network.RetrofitProvider

data class ProfileUiState(
    val isSaving: Boolean = false,
    val error: String? = null,
    val success: Boolean = false,
    val fieldError: String? = null,


    val name: String = "",
    val age: Int? = null,
    val gender: String = "",
    val career: String = "",
    val sede: String = "",
    val bio: String = "",
    val interests: String = "",
    val photos: List<Photo> = emptyList()
)

class ProfileViewModel : ViewModel() {

    private val _state = MutableStateFlow(ProfileUiState())
    val state: StateFlow<ProfileUiState> = _state


    fun setName(v: String)      = _state.update { it.copy(name = v.trim(), fieldError = null) }

    fun setAgeStr(v: String)    = _state.update { it.copy(age = v.toIntOrNull()) }
    fun setGender(v: String)    = _state.update { it.copy(gender = v.trim()) }
    fun setCareer(v: String)    = _state.update { it.copy(career = v.trim()) }
    fun setSede(v: String)      = _state.update { it.copy(sede = v.trim()) }
    fun setBio(v: String)       = _state.update { it.copy(bio = v) }
    fun setInterests(v: String) = _state.update { it.copy(interests = v) }
    fun setPhotos(v: List<Photo>) = _state.update { it.copy(photos = v.take(4)) }

    fun clearStatus() = _state.update { it.copy(error = null, success = false) }


    fun saveProfile(onSuccessNavigate: () -> Unit = {}) {
        val s = _state.value


        if (s.name.isBlank()) {
            _state.update { it.copy(error = "El nombre es obligatorio.") }
            return
        }
        if ((s.age ?: 0) <= 0) {
            _state.update { it.copy(error = "La edad debe ser mayor a 0.") }
            return
        }

        if (s.gender.isBlank()) {
            _state.update { it.copy(error = "El género es obligatorio.") }
            return
        }
        if (s.career.isBlank()) {
            _state.update { it.copy(error = "La carrera es obligatoria.") }
            return
        }
        if (s.sede.isBlank()) {
            _state.update { it.copy(error = "La sede es obligatoria.") }
            return
        }


        val profile = Profile(
            id = 0L,
            name = s.name,
            age = s.age ?: 0,
            gender = s.gender,
            career = s.career,
            sede = s.sede,
            bio = s.bio.ifBlank { null },
            interests = s.interests.ifBlank { null },
            rating = 0.0,
            photos = if (s.photos.isEmpty()) null else s.photos
        )

        viewModelScope.launch {

            //current = estado actual
            _state.update { current ->
                current.copy(
                    isSaving = true,
                    error = null,
                    success = false
                )
            }

            try {

                val savedProfile = RetrofitProvider.profileApi.createProfile(profile)

                _state.update { current ->
                    current.copy(
                        isSaving = false,
                        success = true
                    )
                }

                onSuccessNavigate() //revisar


            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isSaving = false,
                        error = e.message ?: "Error al crear el perfil"
                    )
                }
            }
        }
    }

    fun isNameValid(): Boolean{
        return _state.value.name.isNotBlank()
    }

    fun setFieldError(message: String?){
        _state.update { current ->
            current.copy(fieldError = message)
        }
    }
}
