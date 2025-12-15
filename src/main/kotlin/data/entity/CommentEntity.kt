package com.itinerary.data.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CommentEntity(
    val id: String,
    @SerialName("itinerary_id")
    val itineraryId: String,
    @SerialName("user_id")
    val userId: String,
    val content: String,
    @SerialName("created_at")
    val createdAt: String
)
