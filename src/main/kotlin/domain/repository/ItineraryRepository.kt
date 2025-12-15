package com.itinerary.domain.repository

import com.itinerary.domain.model.ItineraryCommentModel
import com.itinerary.domain.model.ItineraryItemModel
import com.itinerary.domain.model.ItineraryModel
import com.itinerary.domain.model.ItineraryStatsModel

interface ItineraryRepository {
    suspend fun addItinerary(itinerary: ItineraryModel): ItineraryModel
    suspend fun deleteItinerary(itineraryId: String)
    suspend fun getItinerary(id: String): ItineraryModel
    suspend fun updateItinerary(itinerary: ItineraryModel): ItineraryModel
    suspend fun listItineraries(userId: String? = null): List<ItineraryModel>

    suspend fun getItineraryStats(id: String): ItineraryStatsModel
    suspend fun likeItinerary(userId: String, itineraryId: String)
    suspend fun unlikeItinerary(userId: String, itineraryId: String)

    suspend fun addItineraryItem(item: ItineraryItemModel): ItineraryItemModel
    suspend fun updateItineraryItem(item: ItineraryItemModel): ItineraryItemModel
    suspend fun deleteItineraryItem(itemId: String)

    suspend fun addComment(comment: ItineraryCommentModel): ItineraryCommentModel
    suspend fun getComments(itineraryId: String): List<ItineraryCommentModel>
    suspend fun deleteComment(commentId: String)
}
