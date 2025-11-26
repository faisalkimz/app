package com.foodmarket.dto

import com.foodmarket.domain.OrderStatus
import java.math.BigDecimal
import java.time.Instant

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
    val status: OrderStatus,
    val totalAmount: BigDecimal,
    val deliveryAddress: String,
    val items: List<OrderItemResponse>,
    val createdAt: Instant
)

data class OrderItemResponse(
    val productName: String,
    val quantity: Int,
    val price: BigDecimal
)
