package com.pdfeditor.readdocument.filereader.base;

import androidx.viewbinding.ViewBinding;
import com.pdfeditor.readdocument.filereader.utils.PermissionUtils;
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
public final class BaseBottomSheetDialog_MembersInjector<VB extends ViewBinding> implements MembersInjector<BaseBottomSheetDialog<VB>> {
  private final Provider<PermissionUtils> permissionUtilsProvider;

  private final Provider<SharePrefUtils> sharePrefProvider;

  public BaseBottomSheetDialog_MembersInjector(Provider<PermissionUtils> permissionUtilsProvider,
      Provider<SharePrefUtils> sharePrefProvider) {
    this.permissionUtilsProvider = permissionUtilsProvider;
    this.sharePrefProvider = sharePrefProvider;
  }

  public static <VB extends ViewBinding> MembersInjector<BaseBottomSheetDialog<VB>> create(
      Provider<PermissionUtils> permissionUtilsProvider,
      Provider<SharePrefUtils> sharePrefProvider) {
    return new BaseBottomSheetDialog_MembersInjector<VB>(permissionUtilsProvider, sharePrefProvider);
  }

  @Override
  public void injectMembers(BaseBottomSheetDialog<VB> instance) {
    injectPermissionUtils(instance, permissionUtilsProvider.get());
    injectSharePref(instance, sharePrefProvider.get());
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.base.BaseBottomSheetDialog.permissionUtils")
  public static <VB extends ViewBinding> void injectPermissionUtils(
      BaseBottomSheetDialog<VB> instance, PermissionUtils permissionUtils) {
    instance.permissionUtils = permissionUtils;
  }

  @InjectedFieldSignature("com.pdfeditor.readdocument.filereader.base.BaseBottomSheetDialog.sharePref")
  public static <VB extends ViewBinding> void injectSharePref(BaseBottomSheetDialog<VB> instance,
      SharePrefUtils sharePref) {
    instance.sharePref = sharePref;
  }
}
