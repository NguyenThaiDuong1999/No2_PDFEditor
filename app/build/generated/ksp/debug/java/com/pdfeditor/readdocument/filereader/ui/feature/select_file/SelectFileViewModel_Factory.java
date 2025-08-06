package com.pdfeditor.readdocument.filereader.ui.feature.select_file;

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
public final class SelectFileViewModel_Factory implements Factory<SelectFileViewModel> {
  private final Provider<CoroutineDispatcher> ioDispatcherProvider;

  private final Provider<FilesRepository> allFilesRepositoryProvider;

  public SelectFileViewModel_Factory(Provider<CoroutineDispatcher> ioDispatcherProvider,
      Provider<FilesRepository> allFilesRepositoryProvider) {
    this.ioDispatcherProvider = ioDispatcherProvider;
    this.allFilesRepositoryProvider = allFilesRepositoryProvider;
  }

  @Override
  public SelectFileViewModel get() {
    return newInstance(ioDispatcherProvider.get(), allFilesRepositoryProvider.get());
  }

  public static SelectFileViewModel_Factory create(
      Provider<CoroutineDispatcher> ioDispatcherProvider,
      Provider<FilesRepository> allFilesRepositoryProvider) {
    return new SelectFileViewModel_Factory(ioDispatcherProvider, allFilesRepositoryProvider);
  }

  public static SelectFileViewModel newInstance(CoroutineDispatcher ioDispatcher,
      FilesRepository allFilesRepository) {
    return new SelectFileViewModel(ioDispatcher, allFilesRepository);
  }
}
