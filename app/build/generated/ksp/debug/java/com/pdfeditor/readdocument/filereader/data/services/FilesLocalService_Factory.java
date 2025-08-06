package com.pdfeditor.readdocument.filereader.data.services;

import com.pdfeditor.readdocument.filereader.data.database.dao.FilesDao;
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
public final class FilesLocalService_Factory implements Factory<FilesLocalService> {
  private final Provider<FilesDao> filesDaoProvider;

  public FilesLocalService_Factory(Provider<FilesDao> filesDaoProvider) {
    this.filesDaoProvider = filesDaoProvider;
  }

  @Override
  public FilesLocalService get() {
    return newInstance(filesDaoProvider.get());
  }

  public static FilesLocalService_Factory create(Provider<FilesDao> filesDaoProvider) {
    return new FilesLocalService_Factory(filesDaoProvider);
  }

  public static FilesLocalService newInstance(FilesDao filesDao) {
    return new FilesLocalService(filesDao);
  }
}
