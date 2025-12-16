package com.itinerary.presentation.plugin

import com.itinerary.common.di.authModule
import com.itinerary.common.di.commentModule
import com.itinerary.common.di.itineraryModule
import com.itinerary.common.di.profileModule
import com.itinerary.common.di.quizModule
import io.ktor.server.application.*
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun Application.configureKoin() {
    install(Koin) {
        slf4jLogger()
        modules(
            authModule,
            profileModule,
            itineraryModule,
            commentModule,
            quizModule
        )
    }
}