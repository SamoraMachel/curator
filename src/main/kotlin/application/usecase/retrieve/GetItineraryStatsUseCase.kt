package com.itinerary.application.usecase.retrieve

import com.itinerary.common.safeApiCall
import com.itinerary.domain.repository.ItineraryRepository

class GetItineraryStatsUseCase(
    private val repository: ItineraryRepository
) {
    suspend operator fun invoke(itineraryId: String) = safeApiCall {
        repository.getItineraryStats(itineraryId)
    }
}
