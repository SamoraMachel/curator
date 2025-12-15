package com.itinerary.application.usecase.retrieve

import com.itinerary.common.safeApiCall
import com.itinerary.domain.repository.ProfileRepository

class GetBookmarkedItinerariesUseCase(
    private val repository: ProfileRepository
) {
    suspend operator fun invoke(userId: String) = safeApiCall {
        repository.getItinerariesBookMark(userId)
    }
}
