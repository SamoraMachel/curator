package com.itinerary.presentation.mapper

import com.itinerary.domain.model.ProfileModel
import com.itinerary.presentation.dto.CreateProfileRequest
import com.itinerary.presentation.dto.ProfileResponse
import com.itinerary.presentation.dto.UpdateProfileRequest

fun ProfileModel.toResponse(): ProfileResponse = ProfileResponse(
    id = id,
    name = name,
    email = email,
    city = city,
    personality = personality,
    createdAt = createdAt
)

fun CreateProfileRequest.toModel(id: String, createdAt: String): ProfileModel = ProfileModel(
    id = id,
    name = name,
    email = email,
    city = city,
    personality = personality,
    createdAt = createdAt
)

fun UpdateProfileRequest.applyTo(model: ProfileModel): ProfileModel = model.copy(
    name = this.name ?: model.name,
    email = this.email ?: model.email,
    city = this.city ?: model.city,
    personality = this.personality ?: model.personality
)
