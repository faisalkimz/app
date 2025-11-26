package com.foodmarket.data.remote


import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

// Replicating DTOs for Android since we can't easily share code in this structure without a multiplatform module
// For simplicity, I'll define simple data classes here or assume they exist. 
// Ideally, we'd have a shared module. I will create a separate file for Android DTOs.

interface FoodMarketApi {

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthenticationResponse

    @POST("auth/authenticate")
    suspend fun authenticate(@Body request: AuthenticationRequest): AuthenticationResponse

    @GET("restaurants")
    suspend fun getRestaurants(): List<RestaurantResponse>

    @GET("restaurants/{id}")
    suspend fun getRestaurant(@Path("id") id: Long): RestaurantResponse

    @GET("restaurants/{id}/products")
    suspend fun getRestaurantProducts(@Path("id") id: Long): List<ProductResponse>

    @POST("orders")
    suspend fun createOrder(@Body request: CreateOrderRequest): OrderResponse

    @GET("orders")
    suspend fun getMyOrders(): List<OrderResponse>
}
