package com.foodmarket.di;

import com.foodmarket.data.remote.FoodMarketApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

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
public final class NetworkModule_ProvideFoodMarketApiFactory implements Factory<FoodMarketApi> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideFoodMarketApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public FoodMarketApi get() {
    return provideFoodMarketApi(retrofitProvider.get());
  }

  public static NetworkModule_ProvideFoodMarketApiFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideFoodMarketApiFactory(retrofitProvider);
  }

  public static FoodMarketApi provideFoodMarketApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideFoodMarketApi(retrofit));
  }
}
