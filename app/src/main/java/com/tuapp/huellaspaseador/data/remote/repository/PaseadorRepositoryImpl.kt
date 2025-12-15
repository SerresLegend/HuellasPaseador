package com.tuapp.huellaspaseador.data.remote.repository

import com.tuapp.huellaspaseador.data.local.TokenManager
import com.tuapp.huellaspaseador.data.remote.PaseadorApi
import com.tuapp.huellaspaseador.data.remote.dto.*
import com.tuapp.huellaspaseador.domain.repository.PaseadorRepository
import java.io.File
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import javax.inject.Inject

class PaseadorRepositoryImpl @Inject constructor(
    private val api: PaseadorApi,
    private val tokenManager: TokenManager
) : PaseadorRepository {

    override suspend fun login(email: String, password: String): Result<String> {
        return try {
            val response = api.login(LoginRequestDto(email, password))
            if (response.isSuccessful && response.body() != null) {
                val token = response.body()!!.token
                tokenManager.saveToken(token)
                Result.success(token)
            } else {
                Result.failure(Exception("Login fallido: ${response.code()}"))
            }
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun register(name: String, email: String, password: String, priceHour: String): Result<String> {
        return try {
            val request = RegisterRequestDto(name, email, password, priceHour)
            val response = api.registerWalker(request)
            if (response.isSuccessful) Result.success("Registro exitoso")
            else Result.failure(Exception("Error en registro: ${response.code()}"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override fun getToken(): String? = tokenManager.getToken()

    override fun logout() {
        tokenManager.clearToken()
    }

    override suspend fun getMe(): Result<UserDto> {
        return try {
            val response = api.getMe()
            if (response.isSuccessful && response.body() != null) Result.success(response.body()!!)
            else Result.failure(Exception("Error al obtener perfil"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun setAvailability(isAvailable: Boolean): Result<Unit> {
        return try {
            val response = api.setAvailability(AvailabilityDto(isAvailable))
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error al cambiar disponibilidad"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun sendLocation(lat: Double, lng: Double): Result<Unit> {
        return try {
            val response = api.sendLocation(LocationRequestDto(lat.toString(), lng.toString()))
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error al enviar ubicación"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun getPendingWalks(): Result<List<WalkResponseDto>> {
        return try {
            val response = api.getPendingWalks()
            if (response.isSuccessful) Result.success(response.body() ?: emptyList())
            else Result.failure(Exception("Error al obtener pendientes"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun getAcceptedWalks(): Result<List<WalkResponseDto>> {
        return try {
            val response = api.getAcceptedWalks()
            if (response.isSuccessful) Result.success(response.body() ?: emptyList())
            else Result.failure(Exception("Error al obtener agenda"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun getWalkHistory(): Result<List<WalkResponseDto>> {
        return try {
            val response = api.getWalkHistory()
            if (response.isSuccessful) Result.success(response.body() ?: emptyList())
            else Result.failure(Exception("Error al obtener historial"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun acceptWalk(id: Int): Result<Unit> {
        return try {
            val response = api.acceptWalk(id)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error al aceptar paseo"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun rejectWalk(id: Int): Result<Unit> {
        return try {
            val response = api.rejectWalk(id)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error al rechazar paseo"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun startWalk(id: Int): Result<Unit> {
        return try {
            val response = api.startWalk(id)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error al iniciar paseo"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun endWalk(id: Int): Result<Unit> {
        return try {
            val response = api.endWalk(id)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error al finalizar paseo"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun uploadWalkPhoto(id: Int, file: File): Result<Unit> {
        return try {
            val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
            val body = MultipartBody.Part.createFormData("photo", file.name, requestFile)
            val response = api.uploadWalkPhoto(id, body)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error subiendo foto"))
        } catch (e: Exception) { Result.failure(e) }
    }

    override suspend fun uploadWalkerPhoto(file: File): Result<Unit> {
        return try {
            val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
            val body = MultipartBody.Part.createFormData("photo", file.name, requestFile)
            val response = api.uploadPhoto(body)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error subiendo foto perfil"))
        } catch (e: Exception) { Result.failure(e) }
    }


}