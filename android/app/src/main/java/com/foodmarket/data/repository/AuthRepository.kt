package com.foodmarket.data.repository

import com.foodmarket.data.remote.AuthenticationRequest
import com.foodmarket.data.remote.AuthenticationResponse
import com.foodmarket.data.remote.FoodMarketApi
import com.foodmarket.data.remote.RegisterRequest
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val api: FoodMarketApi
) {
    suspend fun login(email: String, password: String): Result<AuthenticationResponse> {
        return try {
            val response = api.authenticate(AuthenticationRequest(email, password))
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(name: String, email: String, password: String): Result<AuthenticationResponse> {
        return try {
            val response = api.register(RegisterRequest(name, email, password))
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
