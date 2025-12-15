package com.itinerary.domain.model

data class ItineraryModel(
    val id: String,
    val userId: Int,
    val title: String,
    val tags: List<String>,
    val createdAt: String,
    val isPublic: Boolean,
    val verified: Boolean,
    val likesCount: Int,
    val savedCount: Int,
    val items: List<ItineraryItemModel> = emptyList()
)

data class ItineraryItemModel(
    val id: String,
    val itineraryId: String,
    val time: String,
    val activity: String,
    val description: String,
    val orderIndex: Int,
    val completed: Boolean
)

data class ItineraryCommentModel(
    val id: String,
    val itineraryId: String,
    val userId: String,
    val content: String,
    val createdAt: String
)

data class ItineraryStatsModel(
    val itineraryId: String,
    val likesCount: Int,
    val commentsCount: Int,
    val savesCount: Int
)

