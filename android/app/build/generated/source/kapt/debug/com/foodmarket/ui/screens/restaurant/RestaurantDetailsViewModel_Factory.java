package com.foodmarket.ui.screens.restaurant;

import androidx.lifecycle.SavedStateHandle;
import com.foodmarket.data.local.CartDao;
import com.foodmarket.data.remote.FoodMarketApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class RestaurantDetailsViewModel_Factory implements Factory<RestaurantDetailsViewModel> {
  private final Provider<FoodMarketApi> apiProvider;

  private final Provider<CartDao> cartDaoProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public RestaurantDetailsViewModel_Factory(Provider<FoodMarketApi> apiProvider,
      Provider<CartDao> cartDaoProvider, Provider<SavedStateHandle> savedStateHandleProvider) {
    this.apiProvider = apiProvider;
    this.cartDaoProvider = cartDaoProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public RestaurantDetailsViewModel get() {
    return newInstance(apiProvider.get(), cartDaoProvider.get(), savedStateHandleProvider.get());
  }

  public static RestaurantDetailsViewModel_Factory create(Provider<FoodMarketApi> apiProvider,
      Provider<CartDao> cartDaoProvider, Provider<SavedStateHandle> savedStateHandleProvider) {
    return new RestaurantDetailsViewModel_Factory(apiProvider, cartDaoProvider, savedStateHandleProvider);
  }

  public static RestaurantDetailsViewModel newInstance(FoodMarketApi api, CartDao cartDao,
      SavedStateHandle savedStateHandle) {
    return new RestaurantDetailsViewModel(api, cartDao, savedStateHandle);
  }
}
