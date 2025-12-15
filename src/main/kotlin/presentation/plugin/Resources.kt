package com.itinerary.presentation.plugin

import io.ktor.server.resources.*
import io.ktor.server.application.Application
import io.ktor.server.application.install

fun Application.configureResource() {
    install(Resources)
}