package com.foodmarket.controller

import com.foodmarket.dto.CreateProductRequest
import com.foodmarket.dto.CreateRestaurantRequest
import com.foodmarket.dto.ProductResponse
import com.foodmarket.dto.RestaurantResponse
import com.foodmarket.service.RestaurantService
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/restaurants")
class RestaurantController(
    private val service: RestaurantService
) {

    @GetMapping
    fun getAllRestaurants(): ResponseEntity<List<RestaurantResponse>> {
        return ResponseEntity.ok(service.getAllRestaurants())
    }

    @GetMapping("/{id}")
    fun getRestaurant(@PathVariable id: Long): ResponseEntity<RestaurantResponse> {
        return ResponseEntity.ok(service.getRestaurantById(id))
    }

    @GetMapping("/{id}/products")
    fun getRestaurantProducts(@PathVariable id: Long): ResponseEntity<List<ProductResponse>> {
        return ResponseEntity.ok(service.getProductsByRestaurant(id))
    }

    @PostMapping
    fun createRestaurant(
        @AuthenticationPrincipal userDetails: UserDetails,
        @RequestBody request: CreateRestaurantRequest
    ): ResponseEntity<RestaurantResponse> {
        return ResponseEntity.ok(service.createRestaurant(userDetails.username, request))
    }

    @PostMapping("/products")
    fun createProduct(
        @RequestBody request: CreateProductRequest
    ): ResponseEntity<ProductResponse> {
        return ResponseEntity.ok(service.createProduct(request))
    }
}
