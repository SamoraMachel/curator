package com.itinerary.data.mapper

import com.itinerary.data.entity.CommentEntity
import com.itinerary.data.entity.ItineraryEntity
import com.itinerary.data.entity.ItineraryItems
import com.itinerary.domain.model.ItineraryCommentModel
import com.itinerary.domain.model.ItineraryItemModel
import com.itinerary.domain.model.ItineraryModel

fun ItineraryEntity.toModel(items: List<ItineraryItemModel> = emptyList()): ItineraryModel = ItineraryModel(
    id = id,
    userId = userId,
    title = title,
    tags = tags,
    createdAt = createdAt,
    isPublic = isPublic,
    verified = verified,
    likesCount = likesCount,
    savedCount = savedCount,
    items = items
)

fun ItineraryItems.toItemModel(): ItineraryItemModel = ItineraryItemModel(
    id = id,
    itineraryId = itineraryId,
    time = time,
    activity = activity,
    description = description,
    orderIndex = orderIndex,
    completed = completed
)

fun ItineraryItemModel.toEntity(): ItineraryItems = ItineraryItems(
    id = id,
    itineraryId = itineraryId,
    time = time,
    activity = activity,
    description = description,
    orderIndex = orderIndex,
    completed = completed
)

fun CommentEntity.toModel(): ItineraryCommentModel = ItineraryCommentModel(
    id = id,
    itineraryId = itineraryId,
    userId = userId,
    content = content,
    createdAt = createdAt
)

fun ItineraryCommentModel.toEntity(): CommentEntity = CommentEntity(
    id = id,
    itineraryId = itineraryId,
    userId = userId,
    content = content,
    createdAt = createdAt
)
