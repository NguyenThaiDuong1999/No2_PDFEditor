package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start;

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
public final class LanguageStartActivity_MembersInjector implements MembersInjector<LanguageStartActivity> {
  private final Provider<SharePrefUtils> sharePrefProvider;

  public LanguageStartActivity_MembersInjector(Provider<SharePrefUtils> sharePrefProvider) {
    this.sharePrefProvider = sharePrefProvider;
  }

  public static MembersInjector<LanguageStartActivity> create(
      Provider<SharePrefUtils> sharePrefProvider) {
    return new LanguageStartActivity_MembersInjector(sharePrefProvider);
  }

  @Override
  public void injectMembers(LanguageStartActivity instance) {
    injectSharePref(instance, sharePrefProvider.get());
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartActivity.sharePref")
  public static void injectSharePref(LanguageStartActivity instance, SharePrefUtils sharePref) {
    instance.sharePref = sharePref;
  }
}
