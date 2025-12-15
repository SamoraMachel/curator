package com.itinerary.application.usecase.delete

import com.itinerary.common.safeApiCall
import com.itinerary.domain.repository.ProfileRepository

class DeleteProfileUseCase(
    private val repository: ProfileRepository
) {
    suspend operator fun invoke(userId: String) = safeApiCall {
        repository.deleteProfile(userId)
        Unit
    }
}
