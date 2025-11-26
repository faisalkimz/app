package com.foodmarket.data.repository

import com.foodmarket.data.local.RestaurantDao
import com.foodmarket.data.local.RestaurantEntity
import com.foodmarket.data.remote.FoodMarketApi
import com.foodmarket.data.remote.RestaurantResponse
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RestaurantRepository @Inject constructor(
    private val api: FoodMarketApi,
    private val dao: RestaurantDao
) {
    val restaurants: Flow<List<RestaurantEntity>> = dao.getAllRestaurants()

    suspend fun refreshRestaurants(): Result<Unit> {
        return try {
            val remoteRestaurants = api.getRestaurants()
            dao.insertAll(remoteRestaurants.map { it.toEntity() })
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun RestaurantResponse.toEntity() = RestaurantEntity(
        id = id,
        name = name,
        description = description,
        imageUrl = imageUrl,
        rating = rating,
        address = address
    )
}
