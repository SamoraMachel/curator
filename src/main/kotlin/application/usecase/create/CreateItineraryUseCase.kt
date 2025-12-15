package com.itinerary.application.usecase.create

import com.itinerary.common.safeApiCall
import com.itinerary.domain.model.ItineraryModel
import com.itinerary.domain.repository.ItineraryRepository

class CreateItineraryUseCase(
    private val repository: ItineraryRepository
) {
    suspend operator fun invoke(itinerary: ItineraryModel) = safeApiCall {
        repository.addItinerary(itinerary)
    }
}
