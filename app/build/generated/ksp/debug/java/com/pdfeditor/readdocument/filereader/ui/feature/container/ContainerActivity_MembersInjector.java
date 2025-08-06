package com.pdfeditor.readdocument.filereader.ui.feature.container;

import com.pdfeditor.readdocument.filereader.utils.SharePrefUtils;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;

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
public final class ContainerActivity_MembersInjector implements MembersInjector<ContainerActivity> {
  private final Provider<SharePrefUtils> sharePrefProvider;

  public ContainerActivity_MembersInjector(Provider<SharePrefUtils> sharePrefProvider) {
    this.sharePrefProvider = sharePrefProvider;
  }

  public static MembersInjector<ContainerActivity> create(
      Provider<SharePrefUtils> sharePrefProvider) {
    return new ContainerActivity_MembersInjector(sharePrefProvider);
  }

  @Override
  public void injectMembers(ContainerActivity instance) {
    injectSharePref(instance, sharePrefProvider.get());
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity.sharePref")
  public static void injectSharePref(ContainerActivity instance, SharePrefUtils sharePref) {
    instance.sharePref = sharePref;
  }
}
