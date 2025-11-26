package com.foodmarket.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\u0004\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u0016\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0017H\u00a7@\u00a2\u0006\u0002\u0010\u0018\u00a8\u0006\u0019"}, d2 = {"Lcom/foodmarket/data/remote/FoodMarketApi;", "", "authenticate", "Lcom/foodmarket/data/remote/AuthenticationResponse;", "request", "Lcom/foodmarket/data/remote/AuthenticationRequest;", "(Lcom/foodmarket/data/remote/AuthenticationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrder", "Lcom/foodmarket/data/remote/OrderResponse;", "Lcom/foodmarket/data/remote/CreateOrderRequest;", "(Lcom/foodmarket/data/remote/CreateOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyOrders", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRestaurant", "Lcom/foodmarket/data/remote/RestaurantResponse;", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRestaurantProducts", "Lcom/foodmarket/data/remote/ProductResponse;", "getRestaurants", "register", "Lcom/foodmarket/data/remote/RegisterRequest;", "(Lcom/foodmarket/data/remote/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface FoodMarketApi {
    
    @retrofit2.http.POST(value = "auth/register")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object register(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.foodmarket.data.remote.RegisterRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.foodmarket.data.remote.AuthenticationResponse> $completion);
    
    @retrofit2.http.POST(value = "auth/authenticate")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object authenticate(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.foodmarket.data.remote.AuthenticationRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.foodmarket.data.remote.AuthenticationResponse> $completion);
    
    @retrofit2.http.GET(value = "restaurants")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRestaurants(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.foodmarket.data.remote.RestaurantResponse>> $completion);
    
    @retrofit2.http.GET(value = "restaurants/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRestaurant(@retrofit2.http.Path(value = "id")
    long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.foodmarket.data.remote.RestaurantResponse> $completion);
    
    @retrofit2.http.GET(value = "restaurants/{id}/products")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRestaurantProducts(@retrofit2.http.Path(value = "id")
    long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.foodmarket.data.remote.ProductResponse>> $completion);
    
    @retrofit2.http.POST(value = "orders")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createOrder(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.foodmarket.data.remote.CreateOrderRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.foodmarket.data.remote.OrderResponse> $completion);
    
    @retrofit2.http.GET(value = "orders")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMyOrders(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.foodmarket.data.remote.OrderResponse>> $completion);
}