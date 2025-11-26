package com.foodmarket.ui.screens.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.foodmarket.data.local.CartDao
import com.foodmarket.data.local.CartItemEntity
import com.foodmarket.data.remote.CreateOrderRequest
import com.foodmarket.data.remote.FoodMarketApi
import com.foodmarket.data.remote.OrderItemRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartDao: CartDao,
    private val api: FoodMarketApi
) : ViewModel() {

    val cartItems: StateFlow<List<CartItemEntity>> = cartDao.getCartItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalAmount: StateFlow<Double> = cartItems.map { items ->
        items.sumOf { it.price * it.quantity }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    fun removeFromCart(itemId: Int) {
        viewModelScope.launch {
            cartDao.removeFromCart(itemId)
        }
    }

    fun checkout(deliveryAddress: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            val items = cartItems.value
            if (items.isEmpty()) return@launch

            // Assuming all items are from the same restaurant for simplicity
            // In a real app, we'd group by restaurant or block mixed carts
            val restaurantId = items.first().restaurantId
            
            val orderRequest = CreateOrderRequest(
                restaurantId = restaurantId,
                items = items.map { OrderItemRequest(it.productId, it.quantity) },
                deliveryAddress = deliveryAddress
            )

            try {
                api.createOrder(orderRequest)
                cartDao.clearCart()
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Checkout failed")
            }
        }
    }
}
