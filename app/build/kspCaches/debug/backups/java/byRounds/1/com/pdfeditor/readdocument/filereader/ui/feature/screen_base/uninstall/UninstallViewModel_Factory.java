package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall;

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
public final class UninstallViewModel_Factory implements Factory<UninstallViewModel> {
  private final Provider<CoroutineDispatcher> ioDispatcherProvider;

  public UninstallViewModel_Factory(Provider<CoroutineDispatcher> ioDispatcherProvider) {
    this.ioDispatcherProvider = ioDispatcherProvider;
  }

  @Override
  public UninstallViewModel get() {
    return newInstance(ioDispatcherProvider.get());
  }

  public static UninstallViewModel_Factory create(
      Provider<CoroutineDispatcher> ioDispatcherProvider) {
    return new UninstallViewModel_Factory(ioDispatcherProvider);
  }

  public static UninstallViewModel newInstance(CoroutineDispatcher ioDispatcher) {
    return new UninstallViewModel(ioDispatcher);
  }
}
