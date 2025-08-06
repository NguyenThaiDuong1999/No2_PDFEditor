package com.pdfeditor.readdocument.filereader.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import retrofit2.converter.moshi.MoshiConverterFactory;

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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class NetworkModule_ProvideMoshiConverterFactoryFactory implements Factory<MoshiConverterFactory> {
  @Override
  public MoshiConverterFactory get() {
    return provideMoshiConverterFactory();
  }

  public static NetworkModule_ProvideMoshiConverterFactoryFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MoshiConverterFactory provideMoshiConverterFactory() {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideMoshiConverterFactory());
  }

  private static final class InstanceHolder {
    static final NetworkModule_ProvideMoshiConverterFactoryFactory INSTANCE = new NetworkModule_ProvideMoshiConverterFactoryFactory();
  }
}
