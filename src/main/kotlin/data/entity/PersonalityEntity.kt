package com.itinerary.data.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PersonalityEntity(
    val id: String,
    @SerialName("user_id")
    val userId: String,
    val personality: String,
    @SerialName("created_at")
    val createdAt: String
)
