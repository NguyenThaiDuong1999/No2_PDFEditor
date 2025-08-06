package com.pdfeditor.readdocument.filereader.ui.feature.main.favorite;

import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepository;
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
public final class FavoriteViewModel_Factory implements Factory<FavoriteViewModel> {
  private final Provider<FilesRepository> allFilesRepositoryProvider;

  private final Provider<CoroutineDispatcher> ioDispatcherProvider;

  public FavoriteViewModel_Factory(Provider<FilesRepository> allFilesRepositoryProvider,
      Provider<CoroutineDispatcher> ioDispatcherProvider) {
    this.allFilesRepositoryProvider = allFilesRepositoryProvider;
    this.ioDispatcherProvider = ioDispatcherProvider;
  }

  @Override
  public FavoriteViewModel get() {
    return newInstance(allFilesRepositoryProvider.get(), ioDispatcherProvider.get());
  }

  public static FavoriteViewModel_Factory create(
      Provider<FilesRepository> allFilesRepositoryProvider,
      Provider<CoroutineDispatcher> ioDispatcherProvider) {
    return new FavoriteViewModel_Factory(allFilesRepositoryProvider, ioDispatcherProvider);
  }

  public static FavoriteViewModel newInstance(FilesRepository allFilesRepository,
      CoroutineDispatcher ioDispatcher) {
    return new FavoriteViewModel(allFilesRepository, ioDispatcher);
  }
}
