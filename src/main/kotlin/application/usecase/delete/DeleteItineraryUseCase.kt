package com.itinerary.application.usecase.delete

import com.itinerary.common.safeApiCall
import com.itinerary.domain.repository.ItineraryRepository

class DeleteItineraryUseCase(
    private val repository: ItineraryRepository
) {
    suspend operator fun invoke(itineraryId: String) = safeApiCall {
        repository.deleteItinerary(itineraryId)
        Unit
    }
}
