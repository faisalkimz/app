package com.foodmarket.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "restaurants")
data class RestaurantEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val description: String?,
    val imageUrl: String?,
    val rating: Double,
    val address: String?
)

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productId: Long,
    val restaurantId: Long,
    val productName: String,
    val price: Double,
    val quantity: Int,
    val imageUrl: String?
)
