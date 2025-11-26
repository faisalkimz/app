package com.foodmarket.di

import android.content.Context
import androidx.room.Room
import com.foodmarket.data.local.AppDatabase
import com.foodmarket.data.local.CartDao
import com.foodmarket.data.local.RestaurantDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "foodmarket.db"
        ).build()
    }

    @Provides
    fun provideRestaurantDao(db: AppDatabase): RestaurantDao = db.restaurantDao()

    @Provides
    fun provideCartDao(db: AppDatabase): CartDao = db.cartDao()
}
