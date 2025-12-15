package com.itinerary.application.usecase.create

import com.itinerary.common.safeApiCall
import com.itinerary.domain.model.ProfileModel
import com.itinerary.domain.repository.ProfileRepository

class CreateProfileUseCase(
    private val repository: ProfileRepository
) {
    suspend operator fun invoke(profile: ProfileModel) = safeApiCall {
        repository.createProfile(profile)
    }
}
