package com.tuapp.huellaspaseador.presentation.screens.active

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuapp.huellaspaseador.domain.repository.PaseadorRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class ActiveWalkViewModel @Inject constructor(
    private val repository: PaseadorRepository
) : ViewModel() {

    var state by mutableStateOf(ActiveWalkState())
        private set

    init {
        startLocationUpdates()
    }

    private fun startLocationUpdates() {
        viewModelScope.launch {
            while (isActive) {
                val lat = -17.7690539 + (Math.random() * 0.001)
                val lng = -63.1860299 + (Math.random() * 0.001)
                try {
                    repository.sendLocation(lat, lng)
                } catch (e: Exception) { e.printStackTrace() }
                delay(3 * 60 * 1000L)
            }
        }
    }

    fun forceLocationUpdate() {
        viewModelScope.launch {
            val lat = -17.7690539
            val lng = -63.1860299
            try {
                repository.sendLocation(lat, lng)
                state = state.copy(message = "📍 Ubicación enviada manualmente")
            } catch (e: Exception) {
                state = state.copy(error = "Error enviando ubicación")
            }
        }
    }

    fun uploadPhoto(walkId: Int, file: File) {
        viewModelScope.launch {
            state = state.copy(isUploading = true)
            val result = repository.uploadWalkPhoto(walkId, file)
            state = if (result.isSuccess) {
                state.copy(isUploading = false, message = "¡Foto subida con éxito!")
            } else {
                state.copy(isUploading = false, error = "Error al subir foto: ${result.exceptionOrNull()?.message}")
            }
        }
    }

    fun endWalk(walkId: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            state = state.copy(isLoading = true)
            val result = repository.endWalk(walkId)
            if (result.isSuccess) {
                onSuccess()
            } else {
                state = state.copy(isLoading = false, error = "Error al finalizar: ${result.exceptionOrNull()?.message}")
            }
        }
    }

    fun clearMessage() {
        state = state.copy(message = null, error = null)
    }
}

data class ActiveWalkState(
    val isLoading: Boolean = false,
    val isUploading: Boolean = false,
    val error: String? = null,
    val message: String? = null
)