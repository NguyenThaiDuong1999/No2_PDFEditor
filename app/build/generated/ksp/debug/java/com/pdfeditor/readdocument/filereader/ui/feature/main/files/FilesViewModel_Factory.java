package com.pdfeditor.readdocument.filereader.ui.feature.main.files;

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
public final class FilesViewModel_Factory implements Factory<FilesViewModel> {
  private final Provider<CoroutineDispatcher> ioDispatcherProvider;

  private final Provider<FilesRepository> allFilesRepositoryProvider;

  public FilesViewModel_Factory(Provider<CoroutineDispatcher> ioDispatcherProvider,
      Provider<FilesRepository> allFilesRepositoryProvider) {
    this.ioDispatcherProvider = ioDispatcherProvider;
    this.allFilesRepositoryProvider = allFilesRepositoryProvider;
  }

  @Override
  public FilesViewModel get() {
    return newInstance(ioDispatcherProvider.get(), allFilesRepositoryProvider.get());
  }

  public static FilesViewModel_Factory create(Provider<CoroutineDispatcher> ioDispatcherProvider,
      Provider<FilesRepository> allFilesRepositoryProvider) {
    return new FilesViewModel_Factory(ioDispatcherProvider, allFilesRepositoryProvider);
  }

  public static FilesViewModel newInstance(CoroutineDispatcher ioDispatcher,
      FilesRepository allFilesRepository) {
    return new FilesViewModel(ioDispatcher, allFilesRepository);
  }
}
