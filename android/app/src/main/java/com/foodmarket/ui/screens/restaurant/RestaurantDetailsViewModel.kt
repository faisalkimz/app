package com.foodmarket.ui.screens.restaurant

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.foodmarket.data.local.CartDao
import com.foodmarket.data.local.CartItemEntity
import com.foodmarket.data.remote.FoodMarketApi
import com.foodmarket.data.remote.ProductResponse
import com.foodmarket.data.remote.RestaurantResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RestaurantDetailsViewModel @Inject constructor(
    private val api: FoodMarketApi,
    private val cartDao: CartDao,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val restaurantId: Long = checkNotNull(savedStateHandle["restaurantId"]).toString().toLong()

    private val _restaurant = MutableStateFlow<RestaurantResponse?>(null)
    val restaurant: StateFlow<RestaurantResponse?> = _restaurant.asStateFlow()

    private val _products = MutableStateFlow<List<ProductResponse>>(emptyList())
    val products: StateFlow<List<ProductResponse>> = _products.asStateFlow()

    init {
        loadRestaurantDetails()
    }

    private fun loadRestaurantDetails() {
        viewModelScope.launch {
            try {
                _restaurant.value = api.getRestaurant(restaurantId)
                _products.value = api.getRestaurantProducts(restaurantId)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun addToCart(product: ProductResponse) {
        viewModelScope.launch {
            val restaurant = _restaurant.value ?: return@launch
            cartDao.addToCart(
                CartItemEntity(
                    productId = product.id,
                    restaurantId = restaurant.id,
                    productName = product.name,
                    price = product.price.toDouble(),
                    quantity = 1,
                    imageUrl = product.imageUrl
                )
            )
        }
    }
}
