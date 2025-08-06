package com.pdfeditor.readdocument.filereader.application;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.pdfeditor.readdocument.filereader.data.database.AppDatabase;
import com.pdfeditor.readdocument.filereader.data.database.dao.FilesDao;
import com.pdfeditor.readdocument.filereader.data.repositories.FilesRepositoryImpl;
import com.pdfeditor.readdocument.filereader.data.services.FilesLocalService;
import com.pdfeditor.readdocument.filereader.di.AppModule_ProvideSharePrefUtilsFactory;
import com.pdfeditor.readdocument.filereader.di.CoroutinesDispatchersModule_ProvidesIoDispatcherFactory;
import com.pdfeditor.readdocument.filereader.di.CoroutinesDispatchersModule_ProvidesMainDispatcherFactory;
import com.pdfeditor.readdocument.filereader.di.DatabaseModule_ProvideAppDatabaseFactory;
import com.pdfeditor.readdocument.filereader.di.DatabaseModule_ProvideFilesDaoFactory;
import com.pdfeditor.readdocument.filereader.receivers.UpdateAppReceiver;
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity_MembersInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf.EditPdfFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf.EditViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf.EditViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf.EditViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf.EditViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.image_selected.ImageSelectedFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.main.favorite.FavoriteFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.main.favorite.FavoriteViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.main.favorite.FavoriteViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.main.favorite.FavoriteViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.main.favorite.FavoriteViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.main.settings.SettingsFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.main.settings.SettingsFragment_MembersInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.main.tools.ToolsFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.merging.MergingFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.office_view.OfficeViewActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.intro.IntroActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.intro.IntroActivity_MembersInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language.LanguageFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartActivity_MembersInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.no_internet.NoInternetActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.permission.PermissionActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity_MembersInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.ProblemActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallActivity_MembersInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.welcome_back.WelcomeBackActivity;
import com.pdfeditor.readdocument.filereader.ui.feature.search.SearchFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.search.SearchViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.search.SearchViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.search.SearchViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.search.SearchViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.select_file.SelectFileFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.select_file.SelectFileViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.select_file.SelectFileViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.select_file.SelectFileViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.select_file.SelectFileViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.SelectImageFragment;
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.SelectImageViewModel;
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.SelectImageViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.SelectImageViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.SelectImageViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pdfeditor.readdocument.filereader.utils.SharePrefUtils;
import com.pdfeditor.readdocument.filereader.view_model.CommonVM;
import com.pdfeditor.readdocument.filereader.view_model.CommonVM_HiltModules;
import com.pdfeditor.readdocument.filereader.view_model.CommonVM_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pdfeditor.readdocument.filereader.view_model.CommonVM_HiltModules_KeyModule_Provide_LazyMapKey;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerApp_HiltComponents_SingletonC {
  private DaggerApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public App_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements App_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public App_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements App_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public App_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements App_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public App_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements App_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public App_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements App_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public App_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements App_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public App_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements App_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public App_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends App_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends App_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public void injectEditPdfFragment(EditPdfFragment editPdfFragment) {
    }

    @Override
    public void injectImageSelectedFragment(ImageSelectedFragment imageSelectedFragment) {
    }

    @Override
    public void injectMainFragment(MainFragment mainFragment) {
    }

    @Override
    public void injectFavoriteFragment(FavoriteFragment favoriteFragment) {
    }

    @Override
    public void injectFilesFragment(FilesFragment filesFragment) {
    }

    @Override
    public void injectSettingsFragment(SettingsFragment settingsFragment) {
      injectSettingsFragment2(settingsFragment);
    }

    @Override
    public void injectToolsFragment(ToolsFragment toolsFragment) {
    }

    @Override
    public void injectMergingFragment(MergingFragment mergingFragment) {
    }

    @Override
    public void injectLanguageFragment(LanguageFragment languageFragment) {
    }

    @Override
    public void injectSearchFragment(SearchFragment searchFragment) {
    }

    @Override
    public void injectSelectFileFragment(SelectFileFragment selectFileFragment) {
    }

    @Override
    public void injectSelectImageFragment(SelectImageFragment selectImageFragment) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }

    @CanIgnoreReturnValue
    private SettingsFragment injectSettingsFragment2(SettingsFragment instance) {
      SettingsFragment_MembersInjector.injectSharePref(instance, singletonCImpl.provideSharePrefUtilsProvider.get());
      return instance;
    }
  }

  private static final class ViewCImpl extends App_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends App_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectContainerActivity(ContainerActivity containerActivity) {
      injectContainerActivity2(containerActivity);
    }

    @Override
    public void injectOfficeViewActivity(OfficeViewActivity officeViewActivity) {
    }

    @Override
    public void injectIntroActivity(IntroActivity introActivity) {
      injectIntroActivity2(introActivity);
    }

    @Override
    public void injectLanguageStartActivity(LanguageStartActivity languageStartActivity) {
      injectLanguageStartActivity2(languageStartActivity);
    }

    @Override
    public void injectNoInternetActivity(NoInternetActivity noInternetActivity) {
    }

    @Override
    public void injectPermissionActivity(PermissionActivity permissionActivity) {
    }

    @Override
    public void injectSplashActivity(SplashActivity splashActivity) {
      injectSplashActivity2(splashActivity);
    }

    @Override
    public void injectProblemActivity(ProblemActivity problemActivity) {
    }

    @Override
    public void injectUninstallActivity(UninstallActivity uninstallActivity) {
      injectUninstallActivity2(uninstallActivity);
    }

    @Override
    public void injectWelcomeBackActivity(WelcomeBackActivity welcomeBackActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(11).put(CommonVM_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CommonVM_HiltModules.KeyModule.provide()).put(ContainerViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ContainerViewModel_HiltModules.KeyModule.provide()).put(EditViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, EditViewModel_HiltModules.KeyModule.provide()).put(FavoriteViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, FavoriteViewModel_HiltModules.KeyModule.provide()).put(FilesViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, FilesViewModel_HiltModules.KeyModule.provide()).put(LanguageStartViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, LanguageStartViewModel_HiltModules.KeyModule.provide()).put(MainViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, MainViewModel_HiltModules.KeyModule.provide()).put(SearchViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, SearchViewModel_HiltModules.KeyModule.provide()).put(SelectFileViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, SelectFileViewModel_HiltModules.KeyModule.provide()).put(SelectImageViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, SelectImageViewModel_HiltModules.KeyModule.provide()).put(UninstallViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, UninstallViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @CanIgnoreReturnValue
    private ContainerActivity injectContainerActivity2(ContainerActivity instance) {
      ContainerActivity_MembersInjector.injectSharePref(instance, singletonCImpl.provideSharePrefUtilsProvider.get());
      return instance;
    }

    @CanIgnoreReturnValue
    private IntroActivity injectIntroActivity2(IntroActivity instance2) {
      IntroActivity_MembersInjector.injectSharePref(instance2, singletonCImpl.provideSharePrefUtilsProvider.get());
      IntroActivity_MembersInjector.injectMainDispatcher(instance2, CoroutinesDispatchersModule_ProvidesMainDispatcherFactory.providesMainDispatcher());
      return instance2;
    }

    @CanIgnoreReturnValue
    private LanguageStartActivity injectLanguageStartActivity2(LanguageStartActivity instance3) {
      LanguageStartActivity_MembersInjector.injectSharePref(instance3, singletonCImpl.provideSharePrefUtilsProvider.get());
      return instance3;
    }

    @CanIgnoreReturnValue
    private SplashActivity injectSplashActivity2(SplashActivity instance4) {
      SplashActivity_MembersInjector.injectSharePref(instance4, singletonCImpl.provideSharePrefUtilsProvider.get());
      SplashActivity_MembersInjector.injectIoDispatcher(instance4, CoroutinesDispatchersModule_ProvidesIoDispatcherFactory.providesIoDispatcher());
      return instance4;
    }

    @CanIgnoreReturnValue
    private UninstallActivity injectUninstallActivity2(UninstallActivity instance5) {
      UninstallActivity_MembersInjector.injectIoDispatcher(instance5, CoroutinesDispatchersModule_ProvidesIoDispatcherFactory.providesIoDispatcher());
      return instance5;
    }
  }

  private static final class ViewModelCImpl extends App_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    Provider<CommonVM> commonVMProvider;

    Provider<ContainerViewModel> containerViewModelProvider;

    Provider<EditViewModel> editViewModelProvider;

    Provider<FavoriteViewModel> favoriteViewModelProvider;

    Provider<FilesViewModel> filesViewModelProvider;

    Provider<LanguageStartViewModel> languageStartViewModelProvider;

    Provider<MainViewModel> mainViewModelProvider;

    Provider<SearchViewModel> searchViewModelProvider;

    Provider<SelectFileViewModel> selectFileViewModelProvider;

    Provider<SelectImageViewModel> selectImageViewModelProvider;

    Provider<UninstallViewModel> uninstallViewModelProvider;

    ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        SavedStateHandle savedStateHandleParam, ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.commonVMProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.containerViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.editViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.favoriteViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.filesViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.languageStartViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.mainViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.searchViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.selectFileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.selectImageViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.uninstallViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(11).put(CommonVM_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (commonVMProvider))).put(ContainerViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (containerViewModelProvider))).put(EditViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (editViewModelProvider))).put(FavoriteViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (favoriteViewModelProvider))).put(FilesViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (filesViewModelProvider))).put(LanguageStartViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (languageStartViewModelProvider))).put(MainViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (mainViewModelProvider))).put(SearchViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (searchViewModelProvider))).put(SelectFileViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (selectFileViewModelProvider))).put(SelectImageViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (selectImageViewModelProvider))).put(UninstallViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (uninstallViewModelProvider))).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.pdfeditor.readdocument.filereader.view_model.CommonVM
          return (T) new CommonVM();

          case 1: // com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel
          return (T) new ContainerViewModel();

          case 2: // com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf.EditViewModel
          return (T) new EditViewModel();

          case 3: // com.pdfeditor.readdocument.filereader.ui.feature.main.favorite.FavoriteViewModel
          return (T) new FavoriteViewModel(singletonCImpl.filesRepositoryImplProvider.get(), CoroutinesDispatchersModule_ProvidesIoDispatcherFactory.providesIoDispatcher());

          case 4: // com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesViewModel
          return (T) new FilesViewModel(CoroutinesDispatchersModule_ProvidesIoDispatcherFactory.providesIoDispatcher(), singletonCImpl.filesRepositoryImplProvider.get());

          case 5: // com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartViewModel
          return (T) new LanguageStartViewModel(CoroutinesDispatchersModule_ProvidesIoDispatcherFactory.providesIoDispatcher());

          case 6: // com.pdfeditor.readdocument.filereader.ui.feature.main.MainViewModel
          return (T) new MainViewModel();

          case 7: // com.pdfeditor.readdocument.filereader.ui.feature.search.SearchViewModel
          return (T) new SearchViewModel(CoroutinesDispatchersModule_ProvidesIoDispatcherFactory.providesIoDispatcher(), singletonCImpl.filesRepositoryImplProvider.get());

          case 8: // com.pdfeditor.readdocument.filereader.ui.feature.select_file.SelectFileViewModel
          return (T) new SelectFileViewModel(CoroutinesDispatchersModule_ProvidesIoDispatcherFactory.providesIoDispatcher(), singletonCImpl.filesRepositoryImplProvider.get());

          case 9: // com.pdfeditor.readdocument.filereader.ui.feature.select_image.SelectImageViewModel
          return (T) new SelectImageViewModel(singletonCImpl.filesRepositoryImplProvider.get());

          case 10: // com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallViewModel
          return (T) new UninstallViewModel(CoroutinesDispatchersModule_ProvidesIoDispatcherFactory.providesIoDispatcher());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends App_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends App_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends App_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    Provider<SharePrefUtils> provideSharePrefUtilsProvider;

    Provider<AppDatabase> provideAppDatabaseProvider;

    Provider<FilesRepositoryImpl> filesRepositoryImplProvider;

    SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    FilesDao filesDao() {
      return DatabaseModule_ProvideFilesDaoFactory.provideFilesDao(provideAppDatabaseProvider.get());
    }

    FilesLocalService filesLocalService() {
      return new FilesLocalService(filesDao());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideSharePrefUtilsProvider = DoubleCheck.provider(new SwitchingProvider<SharePrefUtils>(singletonCImpl, 0));
      this.provideAppDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 2));
      this.filesRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<FilesRepositoryImpl>(singletonCImpl, 1));
    }

    @Override
    public void injectApp(App app) {
    }

    @Override
    public void injectUpdateAppReceiver(UpdateAppReceiver updateAppReceiver) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.pdfeditor.readdocument.filereader.utils.SharePrefUtils
          return (T) AppModule_ProvideSharePrefUtilsFactory.provideSharePrefUtils(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 1: // com.pdfeditor.readdocument.filereader.data.repositories.FilesRepositoryImpl
          return (T) new FilesRepositoryImpl(singletonCImpl.filesLocalService(), CoroutinesDispatchersModule_ProvidesIoDispatcherFactory.providesIoDispatcher());

          case 2: // com.pdfeditor.readdocument.filereader.data.database.AppDatabase
          return (T) DatabaseModule_ProvideAppDatabaseFactory.provideAppDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
