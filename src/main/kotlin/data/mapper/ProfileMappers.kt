package com.itinerary.data.mapper

import com.itinerary.common.PROFILE_TABLE
import com.itinerary.data.entity.ProfileEntity
import com.itinerary.domain.model.ProfileModel

fun ProfileEntity.toModel(): ProfileModel = ProfileModel(
    id = id,
    name = name,
    email = email,
    city = city,
    personality = personality,
    createdAt = createdAt
)

fun ProfileModel.toEntity(): ProfileEntity = ProfileEntity(
    id = id,
    name = name,
    email = email,
    city = city,
    personality = personality,
    createdAt = createdAt
)
