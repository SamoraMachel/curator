package com.itinerary.presentation.route

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*
import io.ktor.server.request.*
import org.koin.ktor.ext.inject
import com.itinerary.application.usecase.quiz.GetQuizQuestionsUseCase
import com.itinerary.application.usecase.quiz.SubmitQuizAndCalculatePersonalityUseCase
import com.itinerary.application.usecase.quiz.SavePersonalityToProfileUseCase
import com.itinerary.application.usecase.quiz.GetQuizProgressUseCase
import com.itinerary.common.quiz.PersonalityQuizBank
import com.itinerary.presentation.dto.*
import com.itinerary.domain.repository.ProfileRepository
import com.itinerary.common.Result

/**
 * Quiz routes for personality test
 */
fun Route.quizRoutes() {
    val getQuizQuestionsUseCase: GetQuizQuestionsUseCase by inject()
    val submitQuizUseCase: SubmitQuizAndCalculatePersonalityUseCase by inject()
    val savePersonalityUseCase: SavePersonalityToProfileUseCase by inject()
    val getQuizProgressUseCase: GetQuizProgressUseCase by inject()

    // Get all quiz questions
    get("/quiz") {
        when (val result = getQuizQuestionsUseCase()) {
            is Result.Success -> {
                val questionsResponse = result.data.map { question ->
                    QuizQuestionResponse(
                        id = question.id,
                        question = question.question,
                        category = question.category.name,
                        options = question.options.map { option ->
                            QuizOptionResponse(
                                id = option.id,
                                text = option.text
                            )
                        }
                    )
                }
                call.respond(
                    HttpStatusCode.OK,
                    ApiResponse(
                        success = true,
                        data = questionsResponse,
                        message = "Quiz questions retrieved successfully"
                    )
                )
            }
            is Result.Error -> {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ApiResponse<Unit>(
                        success = false,
                        error = result.exception
                    )
                )
            }
        }
    }

    // Get specific quiz question by id
    get("/quiz/{id}") {
        val questionId = call.parameters["id"]?.toIntOrNull()
        if (questionId == null) {
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(
                    success = false,
                    error = "Invalid question ID"
                )
            )
            return@get
        }

        val question = PersonalityQuizBank.questions.find { it.id == questionId }
        if (question == null) {
            call.respond(
                HttpStatusCode.NotFound,
                ApiResponse<Unit>(
                    success = false,
                    error = "Question not found"
                )
            )
            return@get
        }

        val questionResponse = QuizQuestionResponse(
            id = question.id,
            question = question.question,
            category = question.category.name,
            options = question.options.map { option ->
                QuizOptionResponse(
                    id = option.id,
                    text = option.text
                )
            }
        )

        call.respond(
            HttpStatusCode.OK,
            ApiResponse(
                success = true,
                data = questionResponse,
                message = "Question retrieved successfully"
            )
        )
    }

    // Submit quiz and get personality result
    post("/quiz/submit") {
        try {
            val request = call.receive<SubmitQuizRequest>()
            
            // Convert list of answers to map
            val answersMap = request.answers.associate { 
                it.questionId to it.optionId 
            }

            when (val result = submitQuizUseCase(answersMap)) {
                is Result.Success -> {
                    val personalityResult = result.data
                    val response = PersonalityResultResponse(
                        personalityCategory = personalityResult.category.name,
                        personalitySubcategory = personalityResult.subcategory.name,
                        categoryDescription = personalityResult.description,
                        subcategoryDescription = personalityResult.subdescription,
                        description = "You are ${personalityResult.subdescription} - " +
                            "${personalityResult.travelStyle}",
                        traits = personalityResult.traits.map { it.name },
                        strengths = personalityResult.strengths,
                        travelStyle = personalityResult.travelStyle,
                        recommendedActivities = personalityResult.recommendedActivities,
                        traitScores = personalityResult.traitScores.mapKeys { it.key.name }
                    )

                    // Optionally save to profile
                    val personalityType = "${personalityResult.category.name}_${personalityResult.subcategory.name}"
                    savePersonalityUseCase(
                        request.userId,
                        personalityType
                    )

                    call.respond(
                        HttpStatusCode.OK,
                        ApiResponse(
                            success = true,
                            data = response,
                            message = "Personality calculated successfully"
                        )
                    )
                }
                is Result.Error -> {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        ApiResponse<Unit>(
                            success = false,
                            error = result.exception
                        )
                    )
                }
            }
        } catch (e: Exception) {
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(
                    success = false,
                    error = "Invalid request: ${e.message}"
                )
            )
        }
    }

    // Get quiz progress
    get("/quiz/progress") {
        try {
            val answeredCount = call.request.queryParameters["answered"]?.toIntOrNull() ?: 0
            
            when (val result = getQuizProgressUseCase(answeredCount)) {
                is Result.Success -> {
                    call.respond(
                        HttpStatusCode.OK,
                        ApiResponse(
                            success = true,
                            data = result.data,
                            message = "Quiz progress retrieved"
                        )
                    )
                }
                is Result.Error -> {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        ApiResponse<Unit>(
                            success = false,
                            error = result.exception
                        )
                    )
                }
            }
        } catch (e: Exception) {
            call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(
                    success = false,
                    error = "Invalid request: ${e.message}"
                )
            )
        }
    }
}
