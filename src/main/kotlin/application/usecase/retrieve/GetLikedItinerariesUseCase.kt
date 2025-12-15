package com.itinerary.application.usecase.retrieve

import com.itinerary.common.safeApiCall
import com.itinerary.domain.repository.ProfileRepository

class GetLikedItinerariesUseCase(
    private val repository: ProfileRepository
) {
    suspend operator fun invoke(userId: String) = safeApiCall {
        repository.getItineraries(userId)
    }
}
