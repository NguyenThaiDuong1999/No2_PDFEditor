package com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class EditViewModel_Factory implements Factory<EditViewModel> {
  @Override
  public EditViewModel get() {
    return newInstance();
  }

  public static EditViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static EditViewModel newInstance() {
    return new EditViewModel();
  }

  private static final class InstanceHolder {
    static final EditViewModel_Factory INSTANCE = new EditViewModel_Factory();
  }
}
