package com.itinerary.presentation.route

import com.itinerary.application.usecase.create.CreateProfileUseCase
import com.itinerary.application.usecase.delete.DeleteProfileUseCase
import com.itinerary.application.usecase.retrieve.GetBookmarkedItinerariesUseCase
import com.itinerary.application.usecase.retrieve.GetLikedItinerariesUseCase
import com.itinerary.application.usecase.retrieve.GetProfileItinerariesUseCase
import com.itinerary.application.usecase.retrieve.GetProfileUseCase
import com.itinerary.application.usecase.update.UpdateProfileUseCase
import com.itinerary.presentation.dto.ApiResponse
import com.itinerary.presentation.dto.CreateProfileRequest
import com.itinerary.presentation.dto.ProfileResponse
import com.itinerary.presentation.dto.UpdateProfileRequest
import com.itinerary.presentation.resources.ProfileResource
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.resources.delete
import io.ktor.server.resources.get
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import org.koin.ktor.ext.inject
import java.util.UUID

fun Route.profileRoute() {
    val createProfileUseCase by inject<CreateProfileUseCase>()
    val deleteProfileUseCase by inject<DeleteProfileUseCase>()
    val updateProfileUseCase by inject<UpdateProfileUseCase>()
    val getProfileUseCase by inject<GetProfileUseCase>()
    val getProfileItinerariesUseCase by inject<GetProfileItinerariesUseCase>()
    val getBookmarkedItinerariesUseCase by inject<GetBookmarkedItinerariesUseCase>()
    val getLikedItinerariesUseCase by inject<GetLikedItinerariesUseCase>()

    // Create Profile
    post<ProfileResource> {
        val request = call.receive<CreateProfileRequest>()
        val profileModel = com.itinerary.domain.model.ProfileModel(
            id = UUID.randomUUID().toString(),
            name = request.name,
            email = request.email,
            city = request.city,
            personality = request.personality,
            createdAt = System.currentTimeMillis().toString()
        )

        val result = createProfileUseCase(profileModel)
        
        result.onSuccess { profile ->
            call.respond(
                HttpStatusCode.Created,
                ApiResponse(
                    success = true,
                    data = ProfileResponse(
                        id = profile.id,
                        name = profile.name,
                        email = profile.email,
                        city = profile.city,
                        personality = profile.personality,
                        createdAt = profile.createdAt
                    ),
                    message = "Profile created successfully"
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to create profile"
                )
            )
        }
    }

    // Get Profile
    get<ProfileResource> {
        val userId = call.request.queryParameters["userId"] ?: return@get call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "userId parameter is required")
        )

        val result = getProfileUseCase(userId)
        
        result.onSuccess { profile ->
            call.respond(
                HttpStatusCode.OK,
                ApiResponse(
                    success = true,
                    data = ProfileResponse(
                        id = profile.id,
                        name = profile.name,
                        email = profile.email,
                        city = profile.city,
                        personality = profile.personality,
                        createdAt = profile.createdAt
                    )
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.NotFound,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Profile not found"
                )
            )
        }
    }

    // Update Profile
    put<ProfileResource> {
        val userId = call.request.queryParameters["userId"] ?: return@put call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "userId parameter is required")
        )

        val request = call.receive<UpdateProfileRequest>()
        
        // First get the existing profile
        val getResult = getProfileUseCase(userId)
        
        getResult.onSuccess { existingProfile ->
            val updatedProfile = existingProfile.copy(
                name = request.name ?: existingProfile.name,
                email = request.email ?: existingProfile.email,
                city = request.city ?: existingProfile.city,
                personality = request.personality ?: existingProfile.personality
            )

            val updateResult = updateProfileUseCase(updatedProfile)
            
            updateResult.onSuccess { profile ->
                call.respond(
                    HttpStatusCode.OK,
                    ApiResponse(
                        success = true,
                        data = ProfileResponse(
                            id = profile.id,
                            name = profile.name,
                            email = profile.email,
                            city = profile.city,
                            personality = profile.personality,
                            createdAt = profile.createdAt
                        ),
                        message = "Profile updated successfully"
                    )
                )
            }.onFailure { error ->
                call.respond(
                    HttpStatusCode.BadRequest,
                    ApiResponse<Unit>(
                        success = false,
                        error = error.message ?: "Failed to update profile"
                    )
                )
            }
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.NotFound,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Profile not found"
                )
            )
        }
    }

    // Delete Profile
    delete<ProfileResource> {
        val userId = call.request.queryParameters["userId"] ?: return@delete call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "userId parameter is required")
        )

        val result = deleteProfileUseCase(userId)
        
        result.onSuccess {
            call.respond(
                HttpStatusCode.OK,
                ApiResponse<Unit>(
                    success = true,
                    message = "Profile deleted successfully"
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to delete profile"
                )
            )
        }
    }

    // Get Profile's Itineraries
    get("/profile/itineraries") {
        val userId = call.request.queryParameters["userId"] ?: return@get call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "userId parameter is required")
        )

        val result = getProfileItinerariesUseCase(userId)
        
        result.onSuccess { itineraries ->
            call.respond(
                HttpStatusCode.OK,
                ApiResponse(
                    success = true,
                    data = itineraries.map { itinerary ->
                        com.itinerary.presentation.dto.ItineraryResponse(
                            id = itinerary.id,
                            userId = itinerary.userId,
                            title = itinerary.title,
                            tags = itinerary.tags,
                            createdAt = itinerary.createdAt,
                            isPublic = itinerary.isPublic,
                            verified = itinerary.verified,
                            likesCount = itinerary.likesCount,
                            savedCount = itinerary.savedCount
                        )
                    }
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.InternalServerError,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to fetch itineraries"
                )
            )
        }
    }

    // Get Bookmarked Itineraries
    get("/profile/bookmarked") {
        val userId = call.request.queryParameters["userId"] ?: return@get call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "userId parameter is required")
        )

        val result = getBookmarkedItinerariesUseCase(userId)
        
        result.onSuccess { itineraries ->
            call.respond(
                HttpStatusCode.OK,
                ApiResponse(
                    success = true,
                    data = itineraries.map { itinerary ->
                        com.itinerary.presentation.dto.ItineraryResponse(
                            id = itinerary.id,
                            userId = itinerary.userId,
                            title = itinerary.title,
                            tags = itinerary.tags,
                            createdAt = itinerary.createdAt,
                            isPublic = itinerary.isPublic,
                            verified = itinerary.verified,
                            likesCount = itinerary.likesCount,
                            savedCount = itinerary.savedCount
                        )
                    }
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.InternalServerError,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to fetch bookmarked itineraries"
                )
            )
        }
    }

    // Get Liked Itineraries
    get("/profile/liked") {
        val userId = call.request.queryParameters["userId"] ?: return@get call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "userId parameter is required")
        )

        val result = getLikedItinerariesUseCase(userId)
        
        result.onSuccess { itineraries ->
            call.respond(
                HttpStatusCode.OK,
                ApiResponse(
                    success = true,
                    data = itineraries.map { itinerary ->
                        com.itinerary.presentation.dto.ItineraryResponse(
                            id = itinerary.id,
                            userId = itinerary.userId,
                            title = itinerary.title,
                            tags = itinerary.tags,
                            createdAt = itinerary.createdAt,
                            isPublic = itinerary.isPublic,
                            verified = itinerary.verified,
                            likesCount = itinerary.likesCount,
                            savedCount = itinerary.savedCount
                        )
                    }
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.InternalServerError,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to fetch liked itineraries"
                )
            )
        }
    }
}
