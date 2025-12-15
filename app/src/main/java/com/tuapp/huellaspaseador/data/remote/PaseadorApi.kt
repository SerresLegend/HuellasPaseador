package com.tuapp.huellaspaseador.data.remote

import com.tuapp.huellaspaseador.data.remote.dto.*
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface PaseadorApi {

    @POST("auth/walkerlogin")
    suspend fun login(@Body request: LoginRequestDto): Response<AuthResponseDto>

    @POST("auth/walkerregister")
    suspend fun registerWalker(@Body request: RegisterRequestDto): Response<WalkerResponseDto>

    @GET("me")
    suspend fun getMe(): Response<UserDto>

    @POST("walkers/availability")
    suspend fun setAvailability(@Body request: AvailabilityDto): Response<Unit>

    @POST("walkers/location")
    suspend fun sendLocation(@Body request: LocationRequestDto): Response<Unit>

    @Multipart
    @POST("walkers/photo")
    suspend fun uploadPhoto(@Part photo: MultipartBody.Part): Response<UserDto>

    @GET("walks/pending")
    suspend fun getPendingWalks(): Response<List<WalkResponseDto>>

    @GET("walks/accepted")
    suspend fun getAcceptedWalks(): Response<List<WalkResponseDto>>

    @GET("walks")
    suspend fun getWalkHistory(): Response<List<WalkResponseDto>>

    @GET("walks/{id}")
    suspend fun getWalkById(@Path("id") id: Int): Response<WalkResponseDto>

    @POST("walks/{id}/accept")
    suspend fun acceptWalk(@Path("id") id: Int): Response<Unit>

    @POST("walks/{id}/reject")
    suspend fun rejectWalk(@Path("id") id: Int): Response<Unit>

    @POST("walks/{id}/start")
    suspend fun startWalk(@Path("id") id: Int): Response<Unit>

    @POST("walks/{id}/end")
    suspend fun endWalk(@Path("id") id: Int): Response<Unit>

    @Multipart
    @POST("walks/{id}/photo")
    suspend fun uploadWalkPhoto(
        @Path("id") id: Int,
        @Part photo: MultipartBody.Part
    ): Response<Unit>

    @GET("reviews")
    suspend fun getReviews(): Response<List<ReviewResponseDto>>
}