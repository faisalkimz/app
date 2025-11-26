package com.foodmarket.dto

import com.foodmarket.domain.Role

data class RegisterRequest(
    val fullName: String,
    val email: String,
    val password: String,
    val role: Role = Role.CUSTOMER
)

data class AuthenticationRequest(
    val email: String,
    val password: String
)

data class AuthenticationResponse(
    val token: String,
    val role: Role,
    val userId: Long
)
