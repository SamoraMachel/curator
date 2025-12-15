package com.itinerary.domain.repository

import com.itinerary.domain.model.ItineraryModel
import com.itinerary.domain.model.ProfileModel

interface ProfileRepository {
    suspend fun createProfile(profile: ProfileModel): ProfileModel
    suspend fun getProfile(userId: String): ProfileModel
    suspend fun editProfile(profileModel: ProfileModel): ProfileModel
    suspend fun deleteProfile(userId: String)

    suspend fun getItineraries(userId: String): List<ItineraryModel>
    suspend fun getItinerariesBookMark(userId: String): List<ItineraryModel>
    suspend fun likeItinerary(userId: String, itineraryId: String)

    suspend fun createPersonality(userId: String, personality: String): String
    suspend fun getPersonality(userId: String): String
}
