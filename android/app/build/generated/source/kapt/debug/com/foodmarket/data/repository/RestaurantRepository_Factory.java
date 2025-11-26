package com.foodmarket.data.repository;

import com.foodmarket.data.local.RestaurantDao;
import com.foodmarket.data.remote.FoodMarketApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RestaurantRepository_Factory implements Factory<RestaurantRepository> {
  private final Provider<FoodMarketApi> apiProvider;

  private final Provider<RestaurantDao> daoProvider;

  public RestaurantRepository_Factory(Provider<FoodMarketApi> apiProvider,
      Provider<RestaurantDao> daoProvider) {
    this.apiProvider = apiProvider;
    this.daoProvider = daoProvider;
  }

  @Override
  public RestaurantRepository get() {
    return newInstance(apiProvider.get(), daoProvider.get());
  }

  public static RestaurantRepository_Factory create(Provider<FoodMarketApi> apiProvider,
      Provider<RestaurantDao> daoProvider) {
    return new RestaurantRepository_Factory(apiProvider, daoProvider);
  }

  public static RestaurantRepository newInstance(FoodMarketApi api, RestaurantDao dao) {
    return new RestaurantRepository(api, dao);
  }
}
