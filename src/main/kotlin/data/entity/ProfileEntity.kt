package com.itinerary.data.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class
ProfileEntity(
    val id: String,
    val name: String,
    val email: String,
    val city: String,
    val personality: String,
    @SerialName("created_at") val createdAt: String,
)
