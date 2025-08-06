package com.pdfeditor.readdocument.filereader.ui.feature.search;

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
public final class SearchViewModel_Factory implements Factory<SearchViewModel> {
  private final Provider<CoroutineDispatcher> ioDispatcherProvider;

  private final Provider<FilesRepository> allFilesRepositoryProvider;

  public SearchViewModel_Factory(Provider<CoroutineDispatcher> ioDispatcherProvider,
      Provider<FilesRepository> allFilesRepositoryProvider) {
    this.ioDispatcherProvider = ioDispatcherProvider;
    this.allFilesRepositoryProvider = allFilesRepositoryProvider;
  }

  @Override
  public SearchViewModel get() {
    return newInstance(ioDispatcherProvider.get(), allFilesRepositoryProvider.get());
  }

  public static SearchViewModel_Factory create(Provider<CoroutineDispatcher> ioDispatcherProvider,
      Provider<FilesRepository> allFilesRepositoryProvider) {
    return new SearchViewModel_Factory(ioDispatcherProvider, allFilesRepositoryProvider);
  }

  public static SearchViewModel newInstance(CoroutineDispatcher ioDispatcher,
      FilesRepository allFilesRepository) {
    return new SearchViewModel(ioDispatcher, allFilesRepository);
  }
}
