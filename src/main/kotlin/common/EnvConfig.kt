package com.itinerary.common

private val dotenv  = System.getenv()

object SupabaseConfig {
    val PROJECT_URL: String = dotenv["PROJECT_URL"] ?: ""
    val API_KEY: String = dotenv["API_KEY"] ?: ""

}