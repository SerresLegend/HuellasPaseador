package com.tuapp.huellaspaseador.presentation.screens.home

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
class HomeViewModel @Inject constructor(
    private val repository: PaseadorRepository
) : ViewModel() {

    var isAvailable by mutableStateOf(false)
    var isLoading by mutableStateOf(false)

    fun toggleAvailability(enabled: Boolean) {
        viewModelScope.launch {
            isAvailable = enabled
            val result = repository.setAvailability(enabled)
            if (result.isFailure) {
                isAvailable = !enabled
                println("Error: ${result.exceptionOrNull()?.message}")
            }
        }
    }
}