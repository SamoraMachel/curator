package com.itinerary.data.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItineraryItems(
    val id: String,
    @SerialName("itinerary_id") val itineraryId: String,
    val time: String,
    val activity: String,
    val description: String,
    @SerialName("order_index") val orderIndex: Int,
    val completed: Boolean,
)
