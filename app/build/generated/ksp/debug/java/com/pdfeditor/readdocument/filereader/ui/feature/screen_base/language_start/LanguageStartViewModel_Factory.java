package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import kotlinx.coroutines.CoroutineDispatcher;

@ScopeMetadata
@QualifierMetadata("com.pdfeditor.readdocument.filereader.di.IoDispatcher")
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
public final class LanguageStartViewModel_Factory implements Factory<LanguageStartViewModel> {
  private final Provider<CoroutineDispatcher> ioDispatcherProvider;

  public LanguageStartViewModel_Factory(Provider<CoroutineDispatcher> ioDispatcherProvider) {
    this.ioDispatcherProvider = ioDispatcherProvider;
  }

  @Override
  public LanguageStartViewModel get() {
    return newInstance(ioDispatcherProvider.get());
  }

  public static LanguageStartViewModel_Factory create(
      Provider<CoroutineDispatcher> ioDispatcherProvider) {
    return new LanguageStartViewModel_Factory(ioDispatcherProvider);
  }

  public static LanguageStartViewModel newInstance(CoroutineDispatcher ioDispatcher) {
    return new LanguageStartViewModel(ioDispatcher);
  }
}
