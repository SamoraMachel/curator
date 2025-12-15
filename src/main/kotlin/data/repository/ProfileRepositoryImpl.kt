package com.itinerary.data.repository

import com.itinerary.common.*
import com.itinerary.data.entity.PersonalityEntity
import com.itinerary.data.entity.ProfileEntity
import com.itinerary.data.mapper.*
import com.itinerary.data.source.SupabaseFactory
import com.itinerary.domain.model.ItineraryModel
import com.itinerary.domain.model.ProfileModel
import com.itinerary.domain.repository.ProfileRepository
import io.github.jan.supabase.postgrest.postgrest

class ProfileRepositoryImpl : ProfileRepository {

    private val db = SupabaseFactory.supabase.postgrest

    override suspend fun createProfile(profile: ProfileModel): ProfileModel {
        try {
            val profileEntity = profile.toEntity()
            db.from(PROFILE_TABLE).insert(profileEntity)
            return profile
        } catch (e: Exception) {
            throw RuntimeException("Failed to create profile: ${e.message}", e)
        }
    }

    override suspend fun getProfile(userId: String): ProfileModel {
        try {
            val profileEntity = db.from(PROFILE_TABLE)
                .select {
                    filter {
                        eq("id", userId)
                    }
                }
                .decodeSingle<ProfileEntity>()

            return profileEntity.toModel()
        } catch (e: Exception) {
            throw RuntimeException("Failed to fetch profile: ${e.message}", e)
        }
    }

    override suspend fun editProfile(profileModel: ProfileModel): ProfileModel {
        try {
            db.from(PROFILE_TABLE)
                .update(
                    mapOf(
                        "name" to profileModel.name,
                        "email" to profileModel.email,
                        "city" to profileModel.city,
                        "personality" to profileModel.personality
                    )
                ) {
                    filter {
                        eq("id", profileModel.id)
                    }
                }

            return profileModel
        } catch (e: Exception) {
            throw RuntimeException("Failed to edit profile: ${e.message}", e)
        }
    }

    override suspend fun deleteProfile(userId: String) {
        try {
            db.from(PROFILE_TABLE).delete {
                filter {
                    eq("id", userId)
                }
            }
        } catch (e: Exception) {
            throw RuntimeException("Failed to delete profile: ${e.message}", e)
        }
    }

    override suspend fun getItineraries(userId: String): List<ItineraryModel> {
        try {
            val items = db.from(ITINERARIES_TABLE)
                .select {
                    filter {
                        eq("user_id", userId)
                    }
                }
                .decodeList<com.itinerary.data.entity.ItineraryEntity>()

            return items.map { it.toModel() }
        } catch (e: Exception) {
            throw RuntimeException("Failed to fetch itineraries: ${e.message}", e)
        }
    }

    override suspend fun getItinerariesBookMark(userId: String): List<ItineraryModel> {
        try {
            val items = db.from(ITINERARIES_SAVED_TABLE)
                .select {
                    filter {
                        eq("user_id", userId)
                    }
                }
                .decodeList<Map<String, Any>>()

            return items.mapNotNull { item ->
                try {
                    val itineraryData = (item["itineraries"] as? Map<String, Any>) ?: return@mapNotNull null
                    ItineraryModel(
                        id = itineraryData["id"] as String,
                        userId = (itineraryData["user_id"] as? Number)?.toInt() ?: 0,
                        title = itineraryData["title"] as String,
                        tags = (itineraryData["tags"] as? List<*>)?.filterIsInstance<String>() ?: emptyList(),
                        createdAt = itineraryData["created_at"] as String,
                        isPublic = itineraryData["is_public"] as? Boolean ?: false,
                        verified = itineraryData["verified"] as? Boolean ?: false,
                        likesCount = (itineraryData["likes_count"] as? Number)?.toInt() ?: 0,
                        savedCount = (itineraryData["saved_count"] as? Number)?.toInt() ?: 0
                    )
                } catch (e: Exception) {
                    null
                }
            }
        } catch (e: Exception) {
            throw RuntimeException("Failed to fetch bookmarked itineraries: ${e.message}", e)
        }
    }

    override suspend fun likeItinerary(userId: String, itineraryId: String) {
        try {
            db.from(ITINERARIES_LIKES_TABLE).insert(
                mapOf(
                    "user_id" to userId,
                    "itinerary_id" to itineraryId
                )
            )
        } catch (e: Exception) {
            throw RuntimeException("Failed to like itinerary: ${e.message}", e)
        }
    }

    override suspend fun createPersonality(userId: String, personality: String): String {
        try {
            val entity = PersonalityEntity(
                id = java.util.UUID.randomUUID().toString(),
                userId = userId,
                personality = personality,
                createdAt = System.currentTimeMillis().toString()
            )

            db.from(PERSONALITIES_TABLE).insert(entity)

            return personality
        } catch (e: Exception) {
            throw RuntimeException("Failed to create personality: ${e.message}", e)
        }
    }

    override suspend fun getPersonality(userId: String): String {
        try {
            val entity = db.from(PERSONALITIES_TABLE)
                .select {
                    filter {
                        eq("user_id", userId)
                    }
                    limit(1)
                }
                .decodeSingle<PersonalityEntity>()

            return entity.personality
        } catch (e: Exception) {
            throw RuntimeException("Failed to fetch personality: ${e.message}", e)
        }
    }
}
