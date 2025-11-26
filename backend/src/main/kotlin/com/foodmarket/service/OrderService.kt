package com.foodmarket.service

import com.foodmarket.domain.*
import com.foodmarket.dto.*
import com.foodmarket.repository.*
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal

@Service
class OrderService(
    private val orderRepository: OrderRepository,
    private val userRepository: UserRepository,
    private val restaurantRepository: RestaurantRepository,
    private val productRepository: ProductRepository
) {

    @Transactional
    fun createOrder(userEmail: String, request: CreateOrderRequest): OrderResponse {
        val user = userRepository.findByEmail(userEmail) ?: throw Exception("User not found")
        val restaurant = restaurantRepository.findById(request.restaurantId)
            .orElseThrow { Exception("Restaurant not found") }

        var totalAmount = BigDecimal.ZERO
        val orderItems = mutableListOf<OrderItem>()

        // Create Order first (needed for items reference if cascading, but here we build items first)
        // Actually we need to save order first or set it on items.
        
        val order = Order(
            user = user,
            restaurant = restaurant,
            status = OrderStatus.PENDING,
            totalAmount = BigDecimal.ZERO, // Will update
            deliveryAddress = request.deliveryAddress
        )
        
        // Save to get ID? Or rely on cascade. 
        // Let's rely on cascade but we need to set the order reference in items.
        
        request.items.forEach { itemReq ->
            val product = productRepository.findById(itemReq.productId)
                .orElseThrow { Exception("Product not found") }
            
            val itemTotal = product.price.multiply(BigDecimal(itemReq.quantity))
            totalAmount = totalAmount.add(itemTotal)
            
            orderItems.add(OrderItem(
                order = order,
                product = product,
                quantity = itemReq.quantity,
                priceAtTime = product.price
            ))
        }

        val savedOrder = orderRepository.save(order.copy(totalAmount = totalAmount, items = orderItems))
        return savedOrder.toResponse()
    }

    fun getUserOrders(userEmail: String): List<OrderResponse> {
        val user = userRepository.findByEmail(userEmail) ?: throw Exception("User not found")
        return orderRepository.findByUserId(user.id).map { it.toResponse() }
    }

    private fun Order.toResponse() = OrderResponse(
        id = id,
        restaurantName = restaurant.name,
        status = status,
        totalAmount = totalAmount,
        deliveryAddress = deliveryAddress,
        items = items.map { 
            OrderItemResponse(
                productName = it.product.name,
                quantity = it.quantity,
                price = it.priceAtTime
            )
        },
        createdAt = createdAt
    )
}
