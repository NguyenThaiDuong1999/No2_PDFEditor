package com.pdfeditor.readdocument.filereader.ui.feature.select_image;

import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class SelectImageViewModel_Factory implements Factory<SelectImageViewModel> {
  private final Provider<FilesRepository> filesRepositoryProvider;

  public SelectImageViewModel_Factory(Provider<FilesRepository> filesRepositoryProvider) {
    this.filesRepositoryProvider = filesRepositoryProvider;
  }

  @Override
  public SelectImageViewModel get() {
    return newInstance(filesRepositoryProvider.get());
  }

  public static SelectImageViewModel_Factory create(
      Provider<FilesRepository> filesRepositoryProvider) {
    return new SelectImageViewModel_Factory(filesRepositoryProvider);
  }

  public static SelectImageViewModel newInstance(FilesRepository filesRepository) {
    return new SelectImageViewModel(filesRepository);
  }
}
