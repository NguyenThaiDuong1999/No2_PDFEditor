package com.pdfeditor.readdocument.filereader.ui.feature.container;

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
public final class ContainerViewModel_Factory implements Factory<ContainerViewModel> {
  @Override
  public ContainerViewModel get() {
    return newInstance();
  }

  public static ContainerViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ContainerViewModel newInstance() {
    return new ContainerViewModel();
  }

  private static final class InstanceHolder {
    static final ContainerViewModel_Factory INSTANCE = new ContainerViewModel_Factory();
  }
}
