package com.itinerary.domain.repository

import com.itinerary.domain.model.AuthModel

interface AuthRepository {
    suspend fun registerUser(_email: String, _password: String): Result<AuthModel>

    suspend fun login(email: String, password: String): Result<AuthModel>

    suspend fun logout(): Result<Unit>
}