package com.itinerary.presentation.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateProfileRequest(
    val name: String,
    val email: String,
    val city: String,
    val personality: String
)

@Serializable
data class UpdateProfileRequest(
    val name: String? = null,
    val email: String? = null,
    val city: String? = null,
    val personality: String? = null
)

@Serializable
data class ProfileResponse(
    val id: String,
    val name: String,
    val email: String,
    val city: String,
    val personality: String,
    @SerialName("created_at")
    val createdAt: String
)

@Serializable
data class PersonalityResponse(
    val personality: String
)
