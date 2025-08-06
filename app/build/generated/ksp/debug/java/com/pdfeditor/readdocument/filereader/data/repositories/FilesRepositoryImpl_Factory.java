package com.pdfeditor.readdocument.filereader.data.repositories;

import com.pdfeditor.readdocument.filereader.data.services.FilesLocalService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import kotlinx.coroutines.CoroutineDispatcher;

@ScopeMetadata("javax.inject.Singleton")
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
public final class FilesRepositoryImpl_Factory implements Factory<FilesRepositoryImpl> {
  private final Provider<FilesLocalService> localServiceProvider;

  private final Provider<CoroutineDispatcher> ioDispatcherProvider;

  public FilesRepositoryImpl_Factory(Provider<FilesLocalService> localServiceProvider,
      Provider<CoroutineDispatcher> ioDispatcherProvider) {
    this.localServiceProvider = localServiceProvider;
    this.ioDispatcherProvider = ioDispatcherProvider;
  }

  @Override
  public FilesRepositoryImpl get() {
    return newInstance(localServiceProvider.get(), ioDispatcherProvider.get());
  }

  public static FilesRepositoryImpl_Factory create(Provider<FilesLocalService> localServiceProvider,
      Provider<CoroutineDispatcher> ioDispatcherProvider) {
    return new FilesRepositoryImpl_Factory(localServiceProvider, ioDispatcherProvider);
  }

  public static FilesRepositoryImpl newInstance(FilesLocalService localService,
      CoroutineDispatcher ioDispatcher) {
    return new FilesRepositoryImpl(localService, ioDispatcher);
  }
}
