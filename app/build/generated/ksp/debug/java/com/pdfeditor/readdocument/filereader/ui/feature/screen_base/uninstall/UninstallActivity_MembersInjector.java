package com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall;

import com.pdfeditor.readdocument.filereader.di.IoDispatcher;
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
public final class UninstallActivity_MembersInjector implements MembersInjector<UninstallActivity> {
  private final Provider<CoroutineDispatcher> ioDispatcherProvider;

  public UninstallActivity_MembersInjector(Provider<CoroutineDispatcher> ioDispatcherProvider) {
    this.ioDispatcherProvider = ioDispatcherProvider;
  }

  public static MembersInjector<UninstallActivity> create(
      Provider<CoroutineDispatcher> ioDispatcherProvider) {
    return new UninstallActivity_MembersInjector(ioDispatcherProvider);
  }

  @Override
  public void injectMembers(UninstallActivity instance) {
    injectIoDispatcher(instance, ioDispatcherProvider.get());
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallActivity.ioDispatcher")
  @IoDispatcher
  public static void injectIoDispatcher(UninstallActivity instance,
      CoroutineDispatcher ioDispatcher) {
    instance.ioDispatcher = ioDispatcher;
  }
}
