package com.itinerary.application.usecase.create

import com.itinerary.common.safeApiCall
import com.itinerary.domain.model.ItineraryCommentModel
import com.itinerary.domain.repository.ItineraryRepository

class AddCommentUseCase(
    private val repository: ItineraryRepository
) {
    suspend operator fun invoke(comment: ItineraryCommentModel) = safeApiCall {
        repository.addComment(comment)
    }
}
