package com.itinerary.presentation.plugin

import com.itinerary.presentation.route.authRoute
import com.itinerary.presentation.route.itineraryRoute
import com.itinerary.presentation.route.profileRoute
import com.itinerary.presentation.route.quizRoutes
import io.ktor.server.application.*
import io.ktor.server.plugins.swagger.swaggerUI
import io.ktor.server.routing.*

fun Application.configureRouting() {
     routing {
        authRoute()
        profileRoute()
        itineraryRoute()
        quizRoutes()

        swaggerUI(path = "swagger", swaggerFile = "openapi/documentation.yaml") {
            version = "4.15.5"
        }
    }

}
