package com.itinerary.presentation.route

import com.itinerary.application.usecase.create.AddCommentUseCase
import com.itinerary.application.usecase.create.CreateItineraryUseCase
import com.itinerary.application.usecase.delete.DeleteCommentUseCase
import com.itinerary.application.usecase.delete.DeleteItineraryUseCase
import com.itinerary.application.usecase.retrieve.GetCommentsUseCase
import com.itinerary.application.usecase.retrieve.GetItineraryStatsUseCase
import com.itinerary.application.usecase.retrieve.GetItineraryUseCase
import com.itinerary.application.usecase.update.UpdateItineraryUseCase
import com.itinerary.presentation.dto.AddCommentRequest
import com.itinerary.presentation.dto.ApiResponse
import com.itinerary.presentation.dto.CommentResponse
import com.itinerary.presentation.dto.CreateItineraryRequest
import com.itinerary.presentation.dto.ItineraryResponse
import com.itinerary.presentation.dto.ItineraryStatsResponse
import com.itinerary.presentation.dto.UpdateItineraryRequest
import com.itinerary.presentation.resources.ItineraryResource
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

fun Route.itineraryRoute() {
    val createItineraryUseCase by inject<CreateItineraryUseCase>()
    val deleteItineraryUseCase by inject<DeleteItineraryUseCase>()
    val updateItineraryUseCase by inject<UpdateItineraryUseCase>()
    val getItineraryUseCase by inject<GetItineraryUseCase>()
    val getItineraryStatsUseCase by inject<GetItineraryStatsUseCase>()
    val addCommentUseCase by inject<AddCommentUseCase>()
    val getCommentsUseCase by inject<GetCommentsUseCase>()
    val deleteCommentUseCase by inject<DeleteCommentUseCase>()

    // Create Itinerary
    post<ItineraryResource> {
        val request = call.receive<CreateItineraryRequest>()
        val userId = call.request.queryParameters["userId"]?.toIntOrNull() ?: return@post call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "userId parameter is required")
        )

        val itineraryModel = com.itinerary.domain.model.ItineraryModel(
            id = UUID.randomUUID().toString(),
            userId = userId,
            title = request.title,
            tags = request.tags,
            createdAt = System.currentTimeMillis().toString(),
            isPublic = request.isPublic,
            verified = false,
            likesCount = 0,
            savedCount = 0,
            items = request.items.map { item ->
                com.itinerary.domain.model.ItineraryItemModel(
                    id = UUID.randomUUID().toString(),
                    itineraryId = "",
                    time = item.time,
                    activity = item.activity,
                    description = item.description,
                    orderIndex = item.orderIndex,
                    completed = false
                )
            }
        )

        val result = createItineraryUseCase(itineraryModel)

        result.onSuccess { itinerary ->
            call.respond(
                HttpStatusCode.Created,
                ApiResponse(
                    success = true,
                    data = ItineraryResponse(
                        id = itinerary.id,
                        userId = itinerary.userId,
                        title = itinerary.title,
                        tags = itinerary.tags,
                        createdAt = itinerary.createdAt,
                        isPublic = itinerary.isPublic,
                        verified = itinerary.verified,
                        likesCount = itinerary.likesCount,
                        savedCount = itinerary.savedCount
                    ),
                    message = "Itinerary created successfully"
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to create itinerary"
                )
            )
        }
    }

    // Get Itinerary
    get<ItineraryResource> {
        val itineraryId = call.request.queryParameters["id"] ?: return@get call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "id parameter is required")
        )

        val result = getItineraryUseCase(itineraryId)

        result.onSuccess { itinerary ->
            call.respond(
                HttpStatusCode.OK,
                ApiResponse(
                    success = true,
                    data = ItineraryResponse(
                        id = itinerary.id,
                        userId = itinerary.userId,
                        title = itinerary.title,
                        tags = itinerary.tags,
                        createdAt = itinerary.createdAt,
                        isPublic = itinerary.isPublic,
                        verified = itinerary.verified,
                        likesCount = itinerary.likesCount,
                        savedCount = itinerary.savedCount,
                        items = itinerary.items.map { item ->
                            com.itinerary.presentation.dto.ItineraryItemResponse(
                                id = item.id,
                                itineraryId = item.itineraryId,
                                time = item.time,
                                activity = item.activity,
                                description = item.description,
                                orderIndex = item.orderIndex,
                                completed = item.completed
                            )
                        }
                    )
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.NotFound,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Itinerary not found"
                )
            )
        }
    }

    // Update Itinerary
    put<ItineraryResource> {
        val itineraryId = call.request.queryParameters["id"] ?: return@put call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "id parameter is required")
        )

        val request = call.receive<UpdateItineraryRequest>()

        // First get the existing itinerary
        val getResult = getItineraryUseCase(itineraryId)

        getResult.onSuccess { existingItinerary ->
            val updatedItinerary = existingItinerary.copy(
                title = request.title ?: existingItinerary.title,
                tags = request.tags ?: existingItinerary.tags,
                isPublic = request.isPublic ?: existingItinerary.isPublic
            )

            val updateResult = updateItineraryUseCase(updatedItinerary)

            updateResult.onSuccess { itinerary ->
                call.respond(
                    HttpStatusCode.OK,
                    ApiResponse(
                        success = true,
                        data = ItineraryResponse(
                            id = itinerary.id,
                            userId = itinerary.userId,
                            title = itinerary.title,
                            tags = itinerary.tags,
                            createdAt = itinerary.createdAt,
                            isPublic = itinerary.isPublic,
                            verified = itinerary.verified,
                            likesCount = itinerary.likesCount,
                            savedCount = itinerary.savedCount
                        ),
                        message = "Itinerary updated successfully"
                    )
                )
            }.onFailure { error ->
                call.respond(
                    HttpStatusCode.BadRequest,
                    ApiResponse<Unit>(
                        success = false,
                        error = error.message ?: "Failed to update itinerary"
                    )
                )
            }
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.NotFound,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Itinerary not found"
                )
            )
        }
    }

    // Delete Itinerary
    delete<ItineraryResource> {
        val itineraryId = call.request.queryParameters["id"] ?: return@delete call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "id parameter is required")
        )

        val result = deleteItineraryUseCase(itineraryId)

        result.onSuccess {
            call.respond(
                HttpStatusCode.OK,
                ApiResponse<Unit>(
                    success = true,
                    message = "Itinerary deleted successfully"
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to delete itinerary"
                )
            )
        }
    }

    // Get Itinerary Statistics
    get("/itinerary/stats") {
        val itineraryId = call.request.queryParameters["id"] ?: return@get call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "id parameter is required")
        )

        val result = getItineraryStatsUseCase(itineraryId)

        result.onSuccess { stats ->
            call.respond(
                HttpStatusCode.OK,
                ApiResponse(
                    success = true,
                    data = ItineraryStatsResponse(
                        itineraryId = stats.itineraryId,
                        likesCount = stats.likesCount,
                        commentsCount = stats.commentsCount,
                        savesCount = stats.savesCount
                    )
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.NotFound,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to fetch statistics"
                )
            )
        }
    }

    // Add Comment
    post("/itinerary/comments") {
        val itineraryId = call.request.queryParameters["itineraryId"] ?: return@post call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "itineraryId parameter is required")
        )
        val userId = call.request.queryParameters["userId"] ?: return@post call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "userId parameter is required")
        )

        val request = call.receive<AddCommentRequest>()

        val commentModel = com.itinerary.domain.model.ItineraryCommentModel(
            id = UUID.randomUUID().toString(),
            itineraryId = itineraryId,
            userId = userId,
            content = request.content,
            createdAt = System.currentTimeMillis().toString()
        )

        val result = addCommentUseCase(commentModel)

        result.onSuccess { comment ->
            call.respond(
                HttpStatusCode.Created,
                ApiResponse(
                    success = true,
                    data = CommentResponse(
                        id = comment.id,
                        itineraryId = comment.itineraryId,
                        userId = comment.userId,
                        content = comment.content,
                        createdAt = comment.createdAt
                    ),
                    message = "Comment added successfully"
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to add comment"
                )
            )
        }
    }

    // Get Comments
    get("/itinerary/comments") {
        val itineraryId = call.request.queryParameters["itineraryId"] ?: return@get call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "itineraryId parameter is required")
        )

        val result = getCommentsUseCase(itineraryId)

        result.onSuccess { comments ->
            call.respond(
                HttpStatusCode.OK,
                ApiResponse(
                    success = true,
                    data = comments.map { comment ->
                        CommentResponse(
                            id = comment.id,
                            itineraryId = comment.itineraryId,
                            userId = comment.userId,
                            content = comment.content,
                            createdAt = comment.createdAt
                        )
                    }
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.InternalServerError,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to fetch comments"
                )
            )
        }
    }

    // Delete Comment
    delete("/itinerary/comments") {
        val commentId = call.request.queryParameters["commentId"] ?: return@delete call.respond(
            HttpStatusCode.BadRequest,
            ApiResponse<Unit>(success = false, error = "commentId parameter is required")
        )

        val result = deleteCommentUseCase(commentId)

        result.onSuccess {
            call.respond(
                HttpStatusCode.OK,
                ApiResponse<Unit>(
                    success = true,
                    message = "Comment deleted successfully"
                )
            )
        }.onFailure { error ->
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(
                    success = false,
                    error = error.message ?: "Failed to delete comment"
                )
            )
        }
    }
}

