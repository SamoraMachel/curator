package com.itinerary.data.repository

import com.itinerary.common.*
import com.itinerary.data.entity.CommentEntity
import com.itinerary.data.entity.ItineraryEntity
import com.itinerary.data.entity.ItineraryItems
import com.itinerary.data.mapper.toItemModel
import com.itinerary.data.mapper.toModel
import com.itinerary.data.mapper.toEntity
import com.itinerary.data.source.SupabaseFactory
import com.itinerary.domain.model.ItineraryCommentModel
import com.itinerary.domain.model.ItineraryItemModel
import com.itinerary.domain.model.ItineraryModel
import com.itinerary.domain.model.ItineraryStatsModel
import com.itinerary.domain.repository.ItineraryRepository
import io.github.jan.supabase.postgrest.postgrest

class ItineraryRepositoryImpl : ItineraryRepository {

    private val db = SupabaseFactory.supabase.postgrest

    override suspend fun addItinerary(itinerary: ItineraryModel): ItineraryModel {
        try {
            val entity = ItineraryEntity(
                id = itinerary.id,
                userId = itinerary.userId,
                title = itinerary.title,
                tags = itinerary.tags,
                createdAt = itinerary.createdAt,
                isPublic = itinerary.isPublic,
                verified = itinerary.verified,
                likesCount = itinerary.likesCount,
                savedCount = itinerary.savedCount
            )

            db.from(ITINERARIES_TABLE).insert(entity)

            // Insert items if present
            itinerary.items.forEach { item ->
                insertItem(item)
            }

            return itinerary
        } catch (e: Exception) {
            throw RuntimeException("Failed to add itinerary: ${e.message}", e)
        }
    }

    override suspend fun deleteItinerary(itineraryId: String) {
        try {
            db.from(ITINERARIES_TABLE).delete {
                filter {
                    eq("id", itineraryId)
                }
            }
        } catch (e: Exception) {
            throw RuntimeException("Failed to delete itinerary: ${e.message}", e)
        }
    }

    override suspend fun getItinerary(id: String): ItineraryModel {
        try {
            val entity = db.from(ITINERARIES_TABLE)
                .select {
                    filter {
                        eq("id", id)
                    }
                }
                .decodeSingle<ItineraryEntity>()

            val items = getItineraryItems(id)

            return entity.toModel(items)
        } catch (e: Exception) {
            throw RuntimeException("Failed to fetch itinerary: ${e.message}", e)
        }
    }

    override suspend fun updateItinerary(itinerary: ItineraryModel): ItineraryModel {
        try {
            db.from(ITINERARIES_TABLE)
                .update(
                    mapOf(
                        "title" to itinerary.title,
                        "tags" to itinerary.tags,
                        "is_public" to itinerary.isPublic
                    )
                ) {
                    filter {
                        eq("id", itinerary.id)
                    }
                }

            return itinerary
        } catch (e: Exception) {
            throw RuntimeException("Failed to update itinerary: ${e.message}", e)
        }
    }

    override suspend fun listItineraries(userId: String?): List<ItineraryModel> {
        try {
            val query = if (userId != null) {
                db.from(ITINERARIES_TABLE)
                    .select {
                        filter {
                            eq("user_id", userId)
                        }
                    }
            } else {
                db.from(ITINERARIES_TABLE).select()
            }

            val items = query.decodeList<ItineraryEntity>()

            return items.map { entity ->
                entity.toModel()
            }
        } catch (e: Exception) {
            throw RuntimeException("Failed to list itineraries: ${e.message}", e)
        }
    }

    override suspend fun getItineraryStats(id: String): ItineraryStatsModel {
        try {
            val itinerary = db.from(ITINERARIES_TABLE)
                .select {
                    filter {
                        eq("id", id)
                    }
                }
                .decodeSingle<ItineraryEntity>()

            val commentsResult = try {
                db.from(COMMENTS_TABLE)
                    .select {
                        filter {
                            eq("itinerary_id", id)
                        }
                    }
                    .decodeList<CommentEntity>()
            } catch (e: Exception) {
                emptyList()
            }

            return ItineraryStatsModel(
                itineraryId = id,
                likesCount = itinerary.likesCount,
                commentsCount = commentsResult.size,
                savesCount = itinerary.savedCount
            )
        } catch (e: Exception) {
            throw RuntimeException("Failed to fetch itinerary stats: ${e.message}", e)
        }
    }

    override suspend fun likeItinerary(userId: String, itineraryId: String) {
        try {
            db.from(ITINERARIES_LIKES_TABLE).insert(
                mapOf(
                    "user_id" to userId,
                    "itinerary_id" to itineraryId
                )
            )

            // Update likes count
            val itinerary = db.from(ITINERARIES_TABLE)
                .select {
                    filter {
                        eq("id", itineraryId)
                    }
                }
                .decodeSingle<ItineraryEntity>()

            db.from(ITINERARIES_TABLE)
                .update(
                    mapOf("likes_count" to (itinerary.likesCount + 1))
                ) {
                    filter {
                        eq("id", itineraryId)
                    }
                }
        } catch (e: Exception) {
            throw RuntimeException("Failed to like itinerary: ${e.message}", e)
        }
    }

    override suspend fun unlikeItinerary(userId: String, itineraryId: String) {
        try {
            db.from(ITINERARIES_LIKES_TABLE).delete {
                filter {
                    eq("user_id", userId)
                    eq("itinerary_id", itineraryId)
                }
            }

            // Update likes count
            val itinerary = db.from(ITINERARIES_TABLE)
                .select {
                    filter {
                        eq("id", itineraryId)
                    }
                }
                .decodeSingle<ItineraryEntity>()

            db.from(ITINERARIES_TABLE)
                .update(
                    mapOf("likes_count" to maxOf(0, itinerary.likesCount - 1))
                ) {
                    filter {
                        eq("id", itineraryId)
                    }
                }
        } catch (e: Exception) {
            throw RuntimeException("Failed to unlike itinerary: ${e.message}", e)
        }
    }

    override suspend fun addItineraryItem(item: ItineraryItemModel): ItineraryItemModel {
        try {
            return insertItem(item)
        } catch (e: Exception) {
            throw RuntimeException("Failed to add itinerary item: ${e.message}", e)
        }
    }

    override suspend fun updateItineraryItem(item: ItineraryItemModel): ItineraryItemModel {
        try {
            db.from(ITINERARY_ITEMS_TABLE)
                .update(
                    mapOf(
                        "time" to item.time,
                        "activity" to item.activity,
                        "description" to item.description,
                        "order_index" to item.orderIndex,
                        "completed" to item.completed
                    )
                ) {
                    filter {
                        eq("id", item.id)
                    }
                }

            return item
        } catch (e: Exception) {
            throw RuntimeException("Failed to update itinerary item: ${e.message}", e)
        }
    }

    override suspend fun deleteItineraryItem(itemId: String) {
        try {
            db.from(ITINERARY_ITEMS_TABLE).delete {
                filter {
                    eq("id", itemId)
                }
            }
        } catch (e: Exception) {
            throw RuntimeException("Failed to delete itinerary item: ${e.message}", e)
        }
    }

    override suspend fun addComment(comment: ItineraryCommentModel): ItineraryCommentModel {
        try {
            val entity = comment.toEntity()

            db.from(COMMENTS_TABLE).insert(entity)

            return comment
        } catch (e: Exception) {
            throw RuntimeException("Failed to add comment: ${e.message}", e)
        }
    }

    override suspend fun getComments(itineraryId: String): List<ItineraryCommentModel> {
        try {
            val entities = db.from(COMMENTS_TABLE)
                .select {
                    filter {
                        eq("itinerary_id", itineraryId)
                    }
                }
                .decodeList<CommentEntity>()

            return entities.map { it.toModel() }
        } catch (e: Exception) {
            throw RuntimeException("Failed to fetch comments: ${e.message}", e)
        }
    }

    override suspend fun deleteComment(commentId: String) {
        try {
            db.from(COMMENTS_TABLE).delete {
                filter {
                    eq("id", commentId)
                }
            }
        } catch (e: Exception) {
            throw RuntimeException("Failed to delete comment: ${e.message}", e)
        }
    }

    // Helper methods
    private suspend fun insertItem(item: ItineraryItemModel): ItineraryItemModel {
        val entity = ItineraryItems(
            id = item.id,
            itineraryId = item.itineraryId,
            time = item.time,
            activity = item.activity,
            description = item.description,
            orderIndex = item.orderIndex,
            completed = item.completed
        )

        db.from("itinerary_items").insert(entity)
        return item
    }

    private suspend fun getItineraryItems(itineraryId: String): List<ItineraryItemModel> {
        return try {
            val entities = db.from(ITINERARY_ITEMS_TABLE)
                .select {
                    filter {
                        eq("itinerary_id", itineraryId)
                    }
                }
                .decodeList<ItineraryItems>()

            entities.map { it.toItemModel() }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
