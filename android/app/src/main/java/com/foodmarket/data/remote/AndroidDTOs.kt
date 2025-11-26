package com.foodmarket.data.remote

// Auth DTOs
data class RegisterRequest(
    val fullName: String,
    val email: String,
    val password: String,
    val role: String = "CUSTOMER"
)

data class AuthenticationRequest(
    val email: String,
    val password: String
)

data class AuthenticationResponse(
    val token: String,
    val role: String,
    val userId: Long
)

// Restaurant DTOs
data class RestaurantResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val imageUrl: String?,
    val rating: Double,
    val address: String?,
    val isActive: Boolean
)

data class ProductResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val price: java.math.BigDecimal,
    val imageUrl: String?,
    val isAvailable: Boolean,
    val categoryId: Long?
)

// Order DTOs
data class CreateOrderRequest(
    val restaurantId: Long,
    val items: List<OrderItemRequest>,
    val deliveryAddress: String
)

data class OrderItemRequest(
    val productId: Long,
    val quantity: Int
)

data class OrderResponse(
    val id: Long,
    val restaurantName: String,
    val status: String,
    val totalAmount: java.math.BigDecimal,
    val deliveryAddress: String,
    val items: List<OrderItemResponse>,
    val createdAt: String
)

data class OrderItemResponse(
    val productName: String,
    val quantity: Int,
    val price: java.math.BigDecimal
)
