package com.itinerary.application.usecase.quiz

import com.itinerary.common.quiz.PersonalityCalculationEngine
import com.itinerary.common.quiz.PersonalityQuizBank
import com.itinerary.common.Result

/**
 * Use case to get all quiz questions
 */
class GetQuizQuestionsUseCase {
    operator fun invoke(): Result<List<com.itinerary.common.quiz.QuizQuestion>> = try {
        Result.Success(PersonalityQuizBank.questions)
    } catch (e: Exception) {
        Result.Error(e.message ?: "Failed to fetch quiz questions")
    }
}

/**
 * Use case to submit quiz answers and calculate personality
 */
class SubmitQuizAndCalculatePersonalityUseCase {
    operator fun invoke(answersMap: Map<Int, Int>): Result<com.itinerary.common.quiz.PersonalityResult> = try {
        val result = PersonalityCalculationEngine.calculatePersonality(answersMap)
        Result.Success(result)
    } catch (e: Exception) {
        Result.Error(e.message ?: "Failed to calculate personality")
    }
}

/**
 * Use case to save personality to profile
 */
class SavePersonalityToProfileUseCase(
    private val profileRepository: com.itinerary.domain.repository.ProfileRepository
) {
    suspend operator fun invoke(
        userId: String,
        personalityType: String
    ): Result<com.itinerary.domain.model.ProfileModel> = try {
        // Get existing profile
        val existingProfile = profileRepository.getProfile(userId)
        
        // Update personality
        val updatedProfile = existingProfile.copy(
            personality = personalityType
        )
        
        // Save updated profile
        profileRepository.editProfile(updatedProfile)
        
        Result.Success(updatedProfile)
    } catch (e: Exception) {
        Result.Error(e.message ?: "Failed to save personality to profile")
    }
}

/**
 * Use case to get quiz progress for a user
 */
class GetQuizProgressUseCase {
    operator fun invoke(answeredCount: Int): Result<com.itinerary.presentation.dto.QuizProgressResponse> = try {
        val totalQuestions = PersonalityQuizBank.questions.size
        val remainingQuestions = totalQuestions - answeredCount
        val completionPercentage = if (totalQuestions > 0) {
            (answeredCount * 100) / totalQuestions
        } else {
            0
        }
        
        val progress = com.itinerary.presentation.dto.QuizProgressResponse(
            totalQuestions = totalQuestions,
            answeredQuestions = answeredCount,
            remainingQuestions = remainingQuestions,
            completionPercentage = completionPercentage
        )
        
        Result.Success(progress)
    } catch (e: Exception) {
        Result.Error(e.message ?: "Failed to calculate quiz progress")
    }
}
