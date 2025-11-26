package com.foodmarket.service

import com.foodmarket.domain.Product
import com.foodmarket.domain.Restaurant
import com.foodmarket.dto.*
import com.foodmarket.repository.CategoryRepository
import com.foodmarket.repository.ProductRepository
import com.foodmarket.repository.RestaurantRepository
import com.foodmarket.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class RestaurantService(
    private val restaurantRepository: RestaurantRepository,
    private val productRepository: ProductRepository,
    private val categoryRepository: CategoryRepository,
    private val userRepository: UserRepository
) {

    fun getAllRestaurants(): List<RestaurantResponse> {
        return restaurantRepository.findAllByIsActiveTrue().map { it.toResponse() }
    }

    fun getRestaurantById(id: Long): RestaurantResponse {
        val restaurant = restaurantRepository.findById(id).orElseThrow { Exception("Restaurant not found") }
        return restaurant.toResponse()
    }

    fun getProductsByRestaurant(restaurantId: Long): List<ProductResponse> {
        return productRepository.findByRestaurantId(restaurantId).map { it.toResponse() }
    }

    fun createRestaurant(ownerEmail: String, request: CreateRestaurantRequest): RestaurantResponse {
        val owner = userRepository.findByEmail(ownerEmail) ?: throw Exception("User not found")
        val restaurant = Restaurant(
            owner = owner,
            name = request.name,
            description = request.description,
            imageUrl = request.imageUrl,
            address = request.address
        )
        return restaurantRepository.save(restaurant).toResponse()
    }

    fun createProduct(request: CreateProductRequest): ProductResponse {
        val restaurant = restaurantRepository.findById(request.restaurantId)
            .orElseThrow { Exception("Restaurant not found") }
        
        val category = request.categoryId?.let { 
            categoryRepository.findById(it).orElse(null) 
        }

        val product = Product(
            restaurant = restaurant,
            category = category,
            name = request.name,
            description = request.description,
            price = request.price,
            imageUrl = request.imageUrl
        )
        return productRepository.save(product).toResponse()
    }

    private fun Restaurant.toResponse() = RestaurantResponse(
        id = id,
        name = name,
        description = description,
        imageUrl = imageUrl,
        rating = rating,
        address = address,
        isActive = isActive
    )

    private fun Product.toResponse() = ProductResponse(
        id = id,
        name = name,
        description = description,
        price = price,
        imageUrl = imageUrl,
        isAvailable = isAvailable,
        categoryId = category?.id
    )
}
