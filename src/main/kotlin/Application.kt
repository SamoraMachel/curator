package com.itinerary

import com.itinerary.presentation.plugin.configureHTTP
import com.itinerary.presentation.plugin.configureKoin
import com.itinerary.presentation.plugin.configureMonitoring
import com.itinerary.presentation.plugin.configureResource
import com.itinerary.presentation.plugin.configureRouting
import com.itinerary.presentation.plugin.configureSecurity
import com.itinerary.presentation.plugin.configureSerialization
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureHTTP()
    configureSecurity()
    configureSerialization()
    configureMonitoring()
    configureResource()
    configureRouting()
    configureKoin()
}
