package com.itinerary.presentation.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateItineraryRequest(
    val title: String,
    val tags: List<String>,
    @SerialName("is_public")
    val isPublic: Boolean,
    val items: List<CreateItineraryItemRequest> = emptyList()
)

@Serializable
data class CreateItineraryItemRequest(
    val time: String,
    val activity: String,
    val description: String,
    @SerialName("order_index")
    val orderIndex: Int
)

@Serializable
data class UpdateItineraryRequest(
    val title: String? = null,
    val tags: List<String>? = null,
    @SerialName("is_public")
    val isPublic: Boolean? = null
)

@Serializable
data class ItineraryResponse(
    val id: String,
    @SerialName("user_id")
    val userId: Int,
    val title: String,
    val tags: List<String>,
    @SerialName("created_at")
    val createdAt: String,
    @SerialName("is_public")
    val isPublic: Boolean,
    val verified: Boolean,
    @SerialName("likes_count")
    val likesCount: Int,
    @SerialName("saved_count")
    val savedCount: Int,
    val items: List<ItineraryItemResponse> = emptyList()
)

@Serializable
data class ItineraryItemResponse(
    val id: String,
    @SerialName("itinerary_id")
    val itineraryId: String,
    val time: String,
    val activity: String,
    val description: String,
    @SerialName("order_index")
    val orderIndex: Int,
    val completed: Boolean
)

@Serializable
data class ItineraryStatsResponse(
    @SerialName("itinerary_id")
    val itineraryId: String,
    @SerialName("likes_count")
    val likesCount: Int,
    @SerialName("comments_count")
    val commentsCount: Int,
    @SerialName("saves_count")
    val savesCount: Int
)

@Serializable
data class AddCommentRequest(
    val content: String
)

@Serializable
data class CommentResponse(
    val id: String,
    @SerialName("itinerary_id")
    val itineraryId: String,
    @SerialName("user_id")
    val userId: String,
    val content: String,
    @SerialName("created_at")
    val createdAt: String
)

@Serializable
data class ApiResponse<T>(
    val success: Boolean,
    val data: T? = null,
    val message: String? = null,
    val error: String? = null
)
