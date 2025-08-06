package com.pdfeditor.readdocument.filereader.view_model;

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
public final class CommonVM_Factory implements Factory<CommonVM> {
  @Override
  public CommonVM get() {
    return newInstance();
  }

  public static CommonVM_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CommonVM newInstance() {
    return new CommonVM();
  }

  private static final class InstanceHolder {
    static final CommonVM_Factory INSTANCE = new CommonVM_Factory();
  }
}
