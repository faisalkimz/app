package com.foodmarket.service

import com.foodmarket.domain.Role
import com.foodmarket.domain.User
import com.foodmarket.dto.AuthenticationRequest
import com.foodmarket.dto.AuthenticationResponse
import com.foodmarket.dto.RegisterRequest
import com.foodmarket.repository.UserRepository
import com.foodmarket.security.JwtService
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val repository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
    private val authenticationManager: AuthenticationManager
) {

    fun register(request: RegisterRequest): AuthenticationResponse {
        var user = User(
            fullName = request.fullName,
            email = request.email,
            passwordHash = passwordEncoder.encode(request.password),
            role = request.role
        )
        user = repository.save(user)
        
        // Create UserDetails for token generation
        val userDetails = org.springframework.security.core.userdetails.User
            .withUsername(user.email)
            .password(user.passwordHash)
            .roles(user.role.name)
            .build()
            
        val jwtToken = jwtService.generateToken(userDetails)
        return AuthenticationResponse(jwtToken, user.role, user.id)
    }

    fun authenticate(request: AuthenticationRequest): AuthenticationResponse {
        authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(
                request.email,
                request.password
            )
        )
        val user = repository.findByEmail(request.email)
            ?: throw Exception("User not found") // Should be handled by global exception handler
            
        val userDetails = org.springframework.security.core.userdetails.User
            .withUsername(user.email)
            .password(user.passwordHash)
            .roles(user.role.name)
            .build()
            
        val jwtToken = jwtService.generateToken(userDetails)
        return AuthenticationResponse(jwtToken, user.role, user.id)
    }
}
