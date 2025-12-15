package com.itinerary.data.repository

import com.itinerary.data.source.SupabaseFactory
import com.itinerary.domain.model.AuthModel
import com.itinerary.domain.repository.AuthRepository
import io.github.jan.supabase.auth.OtpType
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.ktor.client.HttpClient
import io.ktor.client.statement.HttpResponse

class AuthRepositoryImpl: AuthRepository {
    private val auth = SupabaseFactory.supabase.auth
    override suspend fun registerUser(
        _email: String,
        _password: String
    ): Result<AuthModel> {
        TODO("Not yet implemented")
    }

    override suspend fun login(
        email: String,
        password: String
    ): Result<AuthModel> {
        TODO("Not yet implemented")
    }

    override suspend fun logout(): Result<Unit> {
        TODO("Not yet implemented")
    }
}