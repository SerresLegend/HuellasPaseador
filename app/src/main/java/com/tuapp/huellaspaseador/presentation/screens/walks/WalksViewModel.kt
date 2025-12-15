package com.tuapp.huellaspaseador.presentation.screens.walks

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuapp.huellaspaseador.data.remote.dto.WalkResponseDto
import com.tuapp.huellaspaseador.domain.repository.PaseadorRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WalksViewModel @Inject constructor(
    private val repository: PaseadorRepository
) : ViewModel() {

    var state by mutableStateOf(WalksState())
        private set

    init {
        loadPendingWalks()
        loadAcceptedWalks()
    }

    fun loadPendingWalks() {
        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)
            val result = repository.getPendingWalks()
            state = if (result.isSuccess) {
                state.copy(isLoading = false, pendingWalks = result.getOrDefault(emptyList()))
            } else {
                state.copy(isLoading = false, error = result.exceptionOrNull()?.message)
            }
        }
    }

    fun loadAcceptedWalks() {
        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)

            // 1. Traer aceptados (Futuros)
            val resultAccepted = repository.getAcceptedWalks()
            val acceptedList = resultAccepted.getOrDefault(emptyList())

            // 2. Traer historial para rescatar los "En curso"
            val resultHistory = repository.getWalkHistory()
            val historyList = resultHistory.getOrDefault(emptyList())

            // Filtramos los que siguen activos
            val activeList = historyList.filter {
                val s = it.status.lowercase()
                s == "in_progress" || s == "active" || s == "walking" || s == "en curso"
            }

            // 3. Unimos todo
            val combined = (acceptedList + activeList).distinctBy { it.id }

            state = if (resultAccepted.isSuccess) {
                state.copy(isLoading = false, acceptedWalks = combined)
            } else {
                state.copy(isLoading = false, error = resultAccepted.exceptionOrNull()?.message)
            }
        }
    }

    fun acceptWalk(walkId: Int) {
        viewModelScope.launch {
            state = state.copy(isLoading = true)
            val result = repository.acceptWalk(walkId)
            if (result.isSuccess) {
                loadPendingWalks()
                loadAcceptedWalks()
            } else {
                state = state.copy(isLoading = false, error = "Error al aceptar: ${result.exceptionOrNull()?.message}")
            }
        }
    }

    fun rejectWalk(walkId: Int) {
        viewModelScope.launch {
            state = state.copy(isLoading = true)
            val result = repository.rejectWalk(walkId)
            if (result.isSuccess) loadPendingWalks()
            else state = state.copy(isLoading = false, error = "Error al rechazar: ${result.exceptionOrNull()?.message}")
        }
    }

    fun startWalk(walkId: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            state = state.copy(isLoading = true)
            val result = repository.startWalk(walkId)
            if (result.isSuccess) {
                state = state.copy(isLoading = false)
                onSuccess()
            } else {
                state = state.copy(isLoading = false, error = "Error al iniciar: ${result.exceptionOrNull()?.message}")
            }
        }
    }
}

data class WalksState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val pendingWalks: List<WalkResponseDto> = emptyList(),
    val acceptedWalks: List<WalkResponseDto> = emptyList()
)