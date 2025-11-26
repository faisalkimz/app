package com.foodmarket.di;

import com.foodmarket.data.local.AppDatabase;
import com.foodmarket.data.local.RestaurantDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideRestaurantDaoFactory implements Factory<RestaurantDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_ProvideRestaurantDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public RestaurantDao get() {
    return provideRestaurantDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideRestaurantDaoFactory create(
      Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_ProvideRestaurantDaoFactory(dbProvider);
  }

  public static RestaurantDao provideRestaurantDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideRestaurantDao(db));
  }
}
