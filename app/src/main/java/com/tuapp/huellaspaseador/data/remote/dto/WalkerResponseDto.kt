package com.tuapp.huellaspaseador.data.remote.dto

import com.google.gson.annotations.SerializedName

data class WalkerResponseDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("email") val email: String,
    @SerializedName("role") val role: String,
    @SerializedName("photoUrl") val photoUrl: String?,
    @SerializedName("extras") val extras: WalkerExtrasDto? // Objeto anidado
)

data class WalkerExtrasDto(
    @SerializedName("price_hour") val priceHour: String,
    @SerializedName("rating_summary") val ratingSummary: Double
)

data class AvailabilityDto(
    @SerializedName("is_available") val isAvailable: Boolean
)

data class LocationRequestDto(
    @SerializedName("latitude") val latitude: String, // Cambiado a String
    @SerializedName("longitude") val longitude: String // Cambiado a String
)

data class ReviewResponseDto(
    @SerializedName("id") val id: Int,
    @SerializedName("rating") val rating: Int,
    @SerializedName("comment") val comment: String,
    @SerializedName("created_at") val createdAt: String
)