package com.itinerary.data.entity

import com.itinerary.domain.model.AuthModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AuthEntity(
    @SerialName("access_token") val accessToken: String,
    @SerialName("refresh_token") val refreshToken: String,
    @SerialName("expires_in") val expiresIn: Long,
    val user: SuperbaseUserEntity?
)


@Serializable
data class SuperbaseUserEntity(
    val id: String,
    val email: String,
    val phone: String,
)

fun AuthEntity.toDomain(): AuthModel = AuthModel(accessToken, refreshToken, user?.id)