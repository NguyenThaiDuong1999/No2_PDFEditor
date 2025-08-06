package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash;

import com.pdfeditor.readdocument.filereader.di.IoDispatcher;
import com.pdfeditor.readdocument.filereader.utils.SharePrefUtils;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import kotlinx.coroutines.CoroutineDispatcher;

@QualifierMetadata("com.pdfeditor.readdocument.filereader.di.IoDispatcher")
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
public final class SplashActivity_MembersInjector implements MembersInjector<SplashActivity> {
  private final Provider<SharePrefUtils> sharePrefProvider;

  private final Provider<CoroutineDispatcher> ioDispatcherProvider;

  public SplashActivity_MembersInjector(Provider<SharePrefUtils> sharePrefProvider,
      Provider<CoroutineDispatcher> ioDispatcherProvider) {
    this.sharePrefProvider = sharePrefProvider;
    this.ioDispatcherProvider = ioDispatcherProvider;
  }

  public static MembersInjector<SplashActivity> create(Provider<SharePrefUtils> sharePrefProvider,
      Provider<CoroutineDispatcher> ioDispatcherProvider) {
    return new SplashActivity_MembersInjector(sharePrefProvider, ioDispatcherProvider);
  }

  @Override
  public void injectMembers(SplashActivity instance) {
    injectSharePref(instance, sharePrefProvider.get());
    injectIoDispatcher(instance, ioDispatcherProvider.get());
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity.sharePref")
  public static void injectSharePref(SplashActivity instance, SharePrefUtils sharePref) {
    instance.sharePref = sharePref;
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity.ioDispatcher")
  @IoDispatcher
  public static void injectIoDispatcher(SplashActivity instance, CoroutineDispatcher ioDispatcher) {
    instance.ioDispatcher = ioDispatcher;
  }
}
