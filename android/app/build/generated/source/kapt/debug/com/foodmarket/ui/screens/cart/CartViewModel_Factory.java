package com.foodmarket.ui.screens.cart;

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
public final class CartViewModel_Factory implements Factory<CartViewModel> {
  private final Provider<CartDao> cartDaoProvider;

  private final Provider<FoodMarketApi> apiProvider;

  public CartViewModel_Factory(Provider<CartDao> cartDaoProvider,
      Provider<FoodMarketApi> apiProvider) {
    this.cartDaoProvider = cartDaoProvider;
    this.apiProvider = apiProvider;
  }

  @Override
  public CartViewModel get() {
    return newInstance(cartDaoProvider.get(), apiProvider.get());
  }

  public static CartViewModel_Factory create(Provider<CartDao> cartDaoProvider,
      Provider<FoodMarketApi> apiProvider) {
    return new CartViewModel_Factory(cartDaoProvider, apiProvider);
  }

  public static CartViewModel newInstance(CartDao cartDao, FoodMarketApi api) {
    return new CartViewModel(cartDao, api);
  }
}
