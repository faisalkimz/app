package com.foodmarket.ui.screens.restaurant;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fJ\b\u0010\u001a\u001a\u00020\u0018H\u0002R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/foodmarket/ui/screens/restaurant/RestaurantDetailsViewModel;", "Landroidx/lifecycle/ViewModel;", "api", "Lcom/foodmarket/data/remote/FoodMarketApi;", "cartDao", "Lcom/foodmarket/data/local/CartDao;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/foodmarket/data/remote/FoodMarketApi;Lcom/foodmarket/data/local/CartDao;Landroidx/lifecycle/SavedStateHandle;)V", "_products", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/foodmarket/data/remote/ProductResponse;", "_restaurant", "Lcom/foodmarket/data/remote/RestaurantResponse;", "products", "Lkotlinx/coroutines/flow/StateFlow;", "getProducts", "()Lkotlinx/coroutines/flow/StateFlow;", "restaurant", "getRestaurant", "restaurantId", "", "addToCart", "", "product", "loadRestaurantDetails", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class RestaurantDetailsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.foodmarket.data.remote.FoodMarketApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.foodmarket.data.local.CartDao cartDao = null;
    private final long restaurantId = 0L;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.foodmarket.data.remote.RestaurantResponse> _restaurant = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.foodmarket.data.remote.RestaurantResponse> restaurant = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.foodmarket.data.remote.ProductResponse>> _products = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.foodmarket.data.remote.ProductResponse>> products = null;
    
    @javax.inject.Inject()
    public RestaurantDetailsViewModel(@org.jetbrains.annotations.NotNull()
    com.foodmarket.data.remote.FoodMarketApi api, @org.jetbrains.annotations.NotNull()
    com.foodmarket.data.local.CartDao cartDao, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.foodmarket.data.remote.RestaurantResponse> getRestaurant() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.foodmarket.data.remote.ProductResponse>> getProducts() {
        return null;
    }
    
    private final void loadRestaurantDetails() {
    }
    
    public final void addToCart(@org.jetbrains.annotations.NotNull()
    com.foodmarket.data.remote.ProductResponse product) {
    }
}