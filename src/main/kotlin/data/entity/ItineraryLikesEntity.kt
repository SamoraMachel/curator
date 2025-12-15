package com.itinerary.data.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItineraryLikesEntity(
    @SerialName("user_id") val userId: String,
    @SerialName("itinerary_id") val itineraryId: String,
)
