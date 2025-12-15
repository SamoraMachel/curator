package com.itinerary.common

suspend fun <T> safeApiCall (
    block: suspend () -> T?
): Result<T> {
    return try {
        val response = block()
        if (response != null) {
            Result.success(response)
        } else {
            Result.failure(Exception("Item not found"))
        }
    } catch (error: Exception) {
        Result.failure(error)
    }
}