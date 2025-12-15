package com.tuapp.huellaspaseador.presentation.screens.profile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuapp.huellaspaseador.data.remote.dto.UserDto
import com.tuapp.huellaspaseador.domain.repository.PaseadorRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: PaseadorRepository
) : ViewModel() {
    var user by mutableStateOf<UserDto?>(null)
    var isLoading by mutableStateOf(false)
    var message by mutableStateOf<String?>(null)

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            isLoading = true
            val result = repository.getMe()
            if (result.isSuccess) user = result.getOrNull()
            isLoading = false
        }
    }

    fun uploadPhoto(file: File) {
        viewModelScope.launch {
            isLoading = true
            val result = repository.uploadWalkerPhoto(file)
            if (result.isSuccess) {
                loadProfile()
            }
            isLoading = false
        }
    }
}