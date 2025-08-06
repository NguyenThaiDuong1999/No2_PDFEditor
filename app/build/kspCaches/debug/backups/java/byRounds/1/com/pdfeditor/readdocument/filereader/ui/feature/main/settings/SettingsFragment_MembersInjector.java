package com.pdfeditor.readdocument.filereader.ui.feature.main.settings;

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
public final class SettingsFragment_MembersInjector implements MembersInjector<SettingsFragment> {
  private final Provider<SharePrefUtils> sharePrefProvider;

  public SettingsFragment_MembersInjector(Provider<SharePrefUtils> sharePrefProvider) {
    this.sharePrefProvider = sharePrefProvider;
  }

  public static MembersInjector<SettingsFragment> create(
      Provider<SharePrefUtils> sharePrefProvider) {
    return new SettingsFragment_MembersInjector(sharePrefProvider);
  }

  @Override
  public void injectMembers(SettingsFragment instance) {
    injectSharePref(instance, sharePrefProvider.get());
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.ui.feature.main.settings.SettingsFragment.sharePref")
  public static void injectSharePref(SettingsFragment instance, SharePrefUtils sharePref) {
    instance.sharePref = sharePref;
  }
}
