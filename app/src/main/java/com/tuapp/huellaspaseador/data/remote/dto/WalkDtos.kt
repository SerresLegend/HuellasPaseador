package com.tuapp.huellaspaseador.data.remote.dto

import com.google.gson.annotations.SerializedName

data class WalkResponseDto(
    @SerializedName("id") val id: Int,
    @SerializedName("scheduled_at") val scheduledAt: String,
    @SerializedName("duration_minutes") val durationMinutes: Int,
    @SerializedName("status") val status: String,
    @SerializedName("total_cost") val totalCost: Double,
    @SerializedName("notes") val notes: String?,
    @SerializedName("pet") val pet: PetDto,
    @SerializedName("walker_id") val walkerId: Int? = null,
    @SerializedName("user_address_id") val userAddressId: Int? = null
)

data class PetDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("type") val type: String,
    @SerializedName("photo_url") val photoUrl: String?,
    @SerializedName("notes") val notes: String?
)