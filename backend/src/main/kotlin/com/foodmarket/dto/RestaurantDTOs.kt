package com.foodmarket.dto

import java.math.BigDecimal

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
    val price: BigDecimal,
    val imageUrl: String?,
    val isAvailable: Boolean,
    val categoryId: Long?
)

data class CategoryResponse(
    val id: Long,
    val name: String,
    val imageUrl: String?
)

data class CreateRestaurantRequest(
    val name: String,
    val description: String?,
    val imageUrl: String?,
    val address: String?
)

data class CreateProductRequest(
    val restaurantId: Long,
    val categoryId: Long?,
    val name: String,
    val description: String?,
    val price: BigDecimal,
    val imageUrl: String?
)
