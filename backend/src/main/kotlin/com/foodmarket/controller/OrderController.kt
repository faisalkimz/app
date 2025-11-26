package com.foodmarket.controller

import com.foodmarket.dto.CreateOrderRequest
import com.foodmarket.dto.OrderResponse
import com.foodmarket.service.OrderService
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/orders")
class OrderController(
    private val service: OrderService
) {

    @PostMapping
    fun createOrder(
        @AuthenticationPrincipal userDetails: UserDetails,
        @RequestBody request: CreateOrderRequest
    ): ResponseEntity<OrderResponse> {
        return ResponseEntity.ok(service.createOrder(userDetails.username, request))
    }

    @GetMapping
    fun getMyOrders(
        @AuthenticationPrincipal userDetails: UserDetails
    ): ResponseEntity<List<OrderResponse>> {
        return ResponseEntity.ok(service.getUserOrders(userDetails.username))
    }
}
