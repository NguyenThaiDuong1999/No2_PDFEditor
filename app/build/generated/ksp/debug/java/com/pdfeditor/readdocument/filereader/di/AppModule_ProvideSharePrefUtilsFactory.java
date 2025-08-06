package com.pdfeditor.readdocument.filereader.di;

import android.content.Context;
import com.pdfeditor.readdocument.filereader.utils.SharePrefUtils;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideSharePrefUtilsFactory implements Factory<SharePrefUtils> {
  private final Provider<Context> contextProvider;

  public AppModule_ProvideSharePrefUtilsFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SharePrefUtils get() {
    return provideSharePrefUtils(contextProvider.get());
  }

  public static AppModule_ProvideSharePrefUtilsFactory create(Provider<Context> contextProvider) {
    return new AppModule_ProvideSharePrefUtilsFactory(contextProvider);
  }

  public static SharePrefUtils provideSharePrefUtils(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSharePrefUtils(context));
  }
}
