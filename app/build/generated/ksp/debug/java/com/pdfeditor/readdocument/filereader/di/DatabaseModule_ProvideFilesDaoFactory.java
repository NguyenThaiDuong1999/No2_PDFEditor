package com.pdfeditor.readdocument.filereader.di;

import com.pdfeditor.readdocument.filereader.data.database.AppDatabase;
import com.pdfeditor.readdocument.filereader.data.database.dao.FilesDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideFilesDaoFactory implements Factory<FilesDao> {
  private final Provider<AppDatabase> appDatabaseProvider;

  public DatabaseModule_ProvideFilesDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
    this.appDatabaseProvider = appDatabaseProvider;
  }

  @Override
  public FilesDao get() {
    return provideFilesDao(appDatabaseProvider.get());
  }

  public static DatabaseModule_ProvideFilesDaoFactory create(
      Provider<AppDatabase> appDatabaseProvider) {
    return new DatabaseModule_ProvideFilesDaoFactory(appDatabaseProvider);
  }

  public static FilesDao provideFilesDao(AppDatabase appDatabase) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideFilesDao(appDatabase));
  }
}
