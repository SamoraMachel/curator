package com.itinerary.data.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItineraryEntity(
    val id: String,
    @SerialName("user_id") val userId: Int,
    val title: String,
    val tags: List<String>,
    @SerialName("created_at") val createdAt: String,
    @SerialName("is_public") val isPublic: Boolean,
    val verified: Boolean,
    @SerialName("likes_count") val likesCount: Int,
    @SerialName("saved_count") val savedCount: Int,

    )
