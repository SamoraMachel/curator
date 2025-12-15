package com.itinerary.presentation.mapper

import com.itinerary.domain.model.ItineraryCommentModel
import com.itinerary.domain.model.ItineraryItemModel
import com.itinerary.domain.model.ItineraryModel
import com.itinerary.presentation.dto.*

fun ItineraryModel.toResponse(): ItineraryResponse = ItineraryResponse(
    id = id,
    userId = userId,
    title = title,
    tags = tags,
    createdAt = createdAt,
    isPublic = isPublic,
    verified = verified,
    likesCount = likesCount,
    savedCount = savedCount,
    items = items.map { it.toResponse() }
)

fun ItineraryItemModel.toResponse(): ItineraryItemResponse = ItineraryItemResponse(
    id = id,
    itineraryId = itineraryId,
    time = time,
    activity = activity,
    description = description,
    orderIndex = orderIndex,
    completed = completed
)

fun ItineraryCommentModel.toResponse(): CommentResponse = CommentResponse(
    id = id,
    itineraryId = itineraryId,
    userId = userId,
    content = content,
    createdAt = createdAt
)
