package com.itinerary.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class AuthModel(
    val accessToken: String,
    val refreshToken: String,
    val userId: String?,
)
