package com.tuapp.huellaspaseador.presentation.screens.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuapp.huellaspaseador.domain.repository.PaseadorRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: PaseadorRepository
) : ViewModel() {

    var registerName by mutableStateOf("")
    var registerEmail by mutableStateOf("")
    var registerPassword by mutableStateOf("")
    var registerPriceHour by mutableStateOf("")

    var state by mutableStateOf(AuthState())
        private set

    fun register(onSuccess: () -> Unit) {
        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)
            try {
                val result = repository.register(registerName, registerEmail, registerPassword, registerPriceHour)
                if (result.isSuccess) {
                    onSuccess()
                } else {
                    state = state.copy(error = "Error: ${result.exceptionOrNull()?.message}")
                }
            } catch (e: Exception) {
                state = state.copy(error = e.message)
            } finally {
                state = state.copy(isLoading = false)
            }
        }
    }

    fun onLogin(email: String, pass: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)
            val result = repository.login(email, pass)
            if (result.isSuccess) {
                state = state.copy(isLoading = false)
                onSuccess()
            } else {
                state = state.copy(isLoading = false, error = result.exceptionOrNull()?.message)
            }
        }
    }
}

data class AuthState(
    val isLoading: Boolean = false,
    val error: String? = null
)