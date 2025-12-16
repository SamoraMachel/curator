package com.itinerary.common.di

import com.itinerary.application.usecase.create.AddCommentUseCase
import com.itinerary.application.usecase.create.CreateItineraryUseCase
import com.itinerary.application.usecase.create.CreateProfileUseCase
import com.itinerary.application.usecase.delete.DeleteCommentUseCase
import com.itinerary.application.usecase.delete.DeleteItineraryUseCase
import com.itinerary.application.usecase.delete.DeleteProfileUseCase
import com.itinerary.application.usecase.quiz.GetQuizProgressUseCase
import com.itinerary.application.usecase.quiz.GetQuizQuestionsUseCase
import com.itinerary.application.usecase.quiz.SavePersonalityToProfileUseCase
import com.itinerary.application.usecase.quiz.SubmitQuizAndCalculatePersonalityUseCase
import com.itinerary.application.usecase.retrieve.GetBookmarkedItinerariesUseCase
import com.itinerary.application.usecase.retrieve.GetCommentsUseCase
import com.itinerary.application.usecase.retrieve.GetItineraryStatsUseCase
import com.itinerary.application.usecase.retrieve.GetItineraryUseCase
import com.itinerary.application.usecase.retrieve.GetLikedItinerariesUseCase
import com.itinerary.application.usecase.retrieve.GetProfileItinerariesUseCase
import com.itinerary.application.usecase.retrieve.GetProfileUseCase
import com.itinerary.application.usecase.update.UpdateItineraryUseCase
import com.itinerary.application.usecase.update.UpdateProfileUseCase
import com.itinerary.data.repository.ItineraryRepositoryImpl
import com.itinerary.data.repository.ProfileRepositoryImpl
import com.itinerary.domain.repository.ItineraryRepository
import com.itinerary.domain.repository.ProfileRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val authModule = module {

}

val profileModule = module {
    singleOf(::ProfileRepositoryImpl).bind<ProfileRepository>()
    singleOf(::CreateProfileUseCase)
    singleOf(::DeleteProfileUseCase)
    singleOf(::UpdateProfileUseCase)
    singleOf(::GetProfileUseCase)
    singleOf(::GetProfileItinerariesUseCase)
    singleOf(::GetBookmarkedItinerariesUseCase)
    singleOf(::GetLikedItinerariesUseCase)
}

val itineraryModule = module {
    singleOf(::ItineraryRepositoryImpl).bind<ItineraryRepository>()
    singleOf(::CreateItineraryUseCase)
    singleOf(::DeleteItineraryUseCase)
    singleOf(::UpdateItineraryUseCase)
    singleOf(::GetItineraryUseCase)
    singleOf(::GetItineraryStatsUseCase)
    singleOf(::AddCommentUseCase)
    singleOf(::GetCommentsUseCase)
    singleOf(::DeleteCommentUseCase)
}

val commentModule = module {

}

val quizModule = module {
    singleOf(::GetQuizQuestionsUseCase)
    singleOf(::SubmitQuizAndCalculatePersonalityUseCase)
    singleOf(::SavePersonalityToProfileUseCase)
    singleOf(::GetQuizProgressUseCase)
}
