package com.itinerary.application.usecase.delete

import com.itinerary.common.safeApiCall
import com.itinerary.domain.repository.ItineraryRepository

class DeleteCommentUseCase(
    private val repository: ItineraryRepository
) {
    suspend operator fun invoke(commentId: String) = safeApiCall {
        repository.deleteComment(commentId)
        Unit
    }
}
