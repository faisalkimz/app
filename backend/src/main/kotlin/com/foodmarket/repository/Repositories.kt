package com.foodmarket.repository

import com.foodmarket.domain.*
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, Long> {
    fun findByEmail(email: String): User?
}

@Repository
interface RestaurantRepository : JpaRepository<Restaurant, Long> {
    fun findAllByIsActiveTrue(): List<Restaurant>
    fun findByOwnerId(ownerId: Long): List<Restaurant>
}

@Repository
interface CategoryRepository : JpaRepository<Category, Long>

@Repository
interface ProductRepository : JpaRepository<Product, Long> {
    fun findByRestaurantId(restaurantId: Long): List<Product>
    fun findByCategoryId(categoryId: Long): List<Product>
}

@Repository
interface OrderRepository : JpaRepository<Order, Long> {
    fun findByUserId(userId: Long): List<Order>
    fun findByRestaurantId(restaurantId: Long): List<Order>
}

@Repository
interface PaymentRepository : JpaRepository<Payment, Long> {
    fun findByOrderId(orderId: Long): Payment?
}

@Repository
interface ReviewRepository : JpaRepository<Review, Long> {
    fun findByRestaurantId(restaurantId: Long): List<Review>
}
