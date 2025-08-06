package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.intro;

import com.pdfeditor.readdocument.filereader.di.MainDispatcher;
import com.pdfeditor.readdocument.filereader.utils.SharePrefUtils;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import kotlinx.coroutines.CoroutineDispatcher;

@QualifierMetadata("com.pdfeditor.readdocument.filereader.di.MainDispatcher")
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
public final class IntroActivity_MembersInjector implements MembersInjector<IntroActivity> {
  private final Provider<SharePrefUtils> sharePrefProvider;

  private final Provider<CoroutineDispatcher> mainDispatcherProvider;

  public IntroActivity_MembersInjector(Provider<SharePrefUtils> sharePrefProvider,
      Provider<CoroutineDispatcher> mainDispatcherProvider) {
    this.sharePrefProvider = sharePrefProvider;
    this.mainDispatcherProvider = mainDispatcherProvider;
  }

  public static MembersInjector<IntroActivity> create(Provider<SharePrefUtils> sharePrefProvider,
      Provider<CoroutineDispatcher> mainDispatcherProvider) {
    return new IntroActivity_MembersInjector(sharePrefProvider, mainDispatcherProvider);
  }

  @Override
  public void injectMembers(IntroActivity instance) {
    injectSharePref(instance, sharePrefProvider.get());
    injectMainDispatcher(instance, mainDispatcherProvider.get());
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.ui.feature.screen_base.intro.IntroActivity.sharePref")
  public static void injectSharePref(IntroActivity instance, SharePrefUtils sharePref) {
    instance.sharePref = sharePref;
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.ui.feature.screen_base.intro.IntroActivity.mainDispatcher")
  @MainDispatcher
  public static void injectMainDispatcher(IntroActivity instance,
      CoroutineDispatcher mainDispatcher) {
    instance.mainDispatcher = mainDispatcher;
  }
}
