package com.tuapp.huellaspaseador.domain.repository

import com.tuapp.huellaspaseador.data.remote.dto.UserDto
import com.tuapp.huellaspaseador.data.remote.dto.WalkResponseDto
import java.io.File

interface PaseadorRepository {
    suspend fun login(email: String, password: String): Result<String>
    suspend fun register(name: String, email: String, password: String, priceHour: String): Result<String>
    fun getToken(): String?
    fun logout()
    suspend fun getMe(): Result<UserDto>

    suspend fun uploadWalkerPhoto(file: File): Result<Unit>

    suspend fun setAvailability(isAvailable: Boolean): Result<Unit>
    suspend fun sendLocation(lat: Double, lng: Double): Result<Unit>

    suspend fun getPendingWalks(): Result<List<WalkResponseDto>>
    suspend fun getAcceptedWalks(): Result<List<WalkResponseDto>>
    suspend fun getWalkHistory(): Result<List<WalkResponseDto>>

    suspend fun acceptWalk(id: Int): Result<Unit>
    suspend fun rejectWalk(id: Int): Result<Unit>
    suspend fun startWalk(id: Int): Result<Unit>
    suspend fun endWalk(id: Int): Result<Unit>
    suspend fun uploadWalkPhoto(id: Int, file: File): Result<Unit>
}