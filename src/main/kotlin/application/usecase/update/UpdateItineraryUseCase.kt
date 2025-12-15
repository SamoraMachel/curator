package com.itinerary.application.usecase.update

import com.itinerary.common.safeApiCall
import com.itinerary.domain.model.ItineraryModel
import com.itinerary.domain.repository.ItineraryRepository

class UpdateItineraryUseCase(
    private val repository: ItineraryRepository
) {
    suspend operator fun invoke(itinerary: ItineraryModel) = safeApiCall {
        repository.updateItinerary(itinerary)
    }
}
