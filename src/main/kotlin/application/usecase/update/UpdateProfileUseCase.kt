package com.itinerary.application.usecase.update

import com.itinerary.common.safeApiCall
import com.itinerary.domain.model.ProfileModel
import com.itinerary.domain.repository.ProfileRepository

class UpdateProfileUseCase(
    private val repository: ProfileRepository
) {
    suspend operator fun invoke(profile: ProfileModel) = safeApiCall {
        repository.editProfile(profile)
    }
}
