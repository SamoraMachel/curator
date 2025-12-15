package com.itinerary.data.source

import com.itinerary.common.SupabaseConfig
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.serializer.KotlinXSerializer
import io.github.jan.supabase.storage.Storage
import kotlinx.serialization.json.Json

object SupabaseFactory {

    val supabase = createSupabaseClient(SupabaseConfig.PROJECT_URL, SupabaseConfig.API_KEY) {
        defaultSerializer = KotlinXSerializer(Json {
            prettyPrint = true
            ignoreUnknownKeys = true
        })
        install(Auth)
        install(Postgrest)
        install(Storage)
    }

}