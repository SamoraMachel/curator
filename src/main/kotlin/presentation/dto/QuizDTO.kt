package com.itinerary.presentation.dto

import com.itinerary.common.quiz.PersonalityCategory
import com.itinerary.common.quiz.PersonalitySubcategory
import com.itinerary.common.quiz.PersonalityTrait
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * DTOs for Personality Quiz API
 */

@Serializable
data class QuizQuestionResponse(
    val id: Int,
    val question: String,
    val category: String,
    val options: List<QuizOptionResponse>
)

@Serializable
data class QuizOptionResponse(
    val id: Int,
    val text: String
)

@Serializable
data class QuizAnswerRequest(
    @SerialName("question_id")
    val questionId: Int,
    @SerialName("option_id")
    val optionId: Int
)

@Serializable
data class SubmitQuizRequest(
    @SerialName("user_id")
    val userId: String,
    val answers: List<QuizAnswerRequest>
)

@Serializable
data class PersonalityResultResponse(
    @SerialName("personality_category")
    val personalityCategory: String,
    @SerialName("personality_subcategory")
    val personalitySubcategory: String,
    @SerialName("category_description")
    val categoryDescription: String,
    @SerialName("subcategory_description")
    val subcategoryDescription: String,
    val description: String,
    val traits: List<String>,
    val strengths: List<String>,
    @SerialName("travel_style")
    val travelStyle: String,
    @SerialName("recommended_activities")
    val recommendedActivities: List<String>,
    @SerialName("trait_scores")
    val traitScores: Map<String, Int>
)

@Serializable
data class QuizProgressResponse(
    @SerialName("total_questions")
    val totalQuestions: Int,
    @SerialName("answered_questions")
    val answeredQuestions: Int,
    @SerialName("remaining_questions")
    val remainingQuestions: Int,
    @SerialName("completion_percentage")
    val completionPercentage: Int
)
