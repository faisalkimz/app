package com.foodmarket.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007"}, d2 = {"Lcom/foodmarket/data/local/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "cartDao", "Lcom/foodmarket/data/local/CartDao;", "restaurantDao", "Lcom/foodmarket/data/local/RestaurantDao;", "app_debug"})
@androidx.room.Database(entities = {com.foodmarket.data.local.RestaurantEntity.class, com.foodmarket.data.local.CartItemEntity.class}, version = 1)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.foodmarket.data.local.RestaurantDao restaurantDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.foodmarket.data.local.CartDao cartDao();
}