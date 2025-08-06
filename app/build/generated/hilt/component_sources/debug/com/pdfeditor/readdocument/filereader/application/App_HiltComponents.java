package com.pdfeditor.readdocument.filereader.application;

import com.pdfeditor.readdocument.filereader.di.AppModule;
import com.pdfeditor.readdocument.filereader.di.CoroutinesDispatchersModule;
import com.pdfeditor.readdocument.filereader.di.DatabaseModule;
import com.pdfeditor.readdocument.filereader.di.NetworkModule;
import com.pdfeditor.readdocument.filereader.di.ReceiverModule;
import com.pdfeditor.readdocument.filereader.di.RepositoryModule;
import com.pdfeditor.readdocument.filereader.receivers.UpdateAppReceiver_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.container.ContainerViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf.EditPdfFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.edit_pdf.EditViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.image_selected.ImageSelectedFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.main.MainViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.main.favorite.FavoriteFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.main.favorite.FavoriteViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.main.files.FilesViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.main.settings.SettingsFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.main.tools.ToolsFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.merging.MergingFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.office_view.OfficeViewActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.intro.IntroActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language.LanguageFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.language_start.LanguageStartViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.no_internet.NoInternetActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.permission.PermissionActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.splash.SplashActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.ProblemActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.uninstall.UninstallViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.screen_base.welcome_back.WelcomeBackActivity_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.search.SearchFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.search.SearchViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.select_file.SelectFileFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.select_file.SelectFileViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.SelectImageFragment_GeneratedInjector;
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.SelectImageViewModel_HiltModules;
import com.pdfeditor.readdocument.filereader.view_model.CommonVM_HiltModules;
import dagger.Binds;
import dagger.Component;
import dagger.Module;
import dagger.Subcomponent;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.components.ViewComponent;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.components.ViewWithFragmentComponent;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_DefaultViewModelFactories_ActivityModule;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ViewModelModule;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_LifecycleModule;
import dagger.hilt.android.internal.managers.HiltWrapper_SavedStateHandleModule;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.HiltWrapper_ActivityModule;
import dagger.hilt.android.scopes.ActivityRetainedScoped;
import dagger.hilt.android.scopes.ActivityScoped;
import dagger.hilt.android.scopes.FragmentScoped;
import dagger.hilt.android.scopes.ServiceScoped;
import dagger.hilt.android.scopes.ViewModelScoped;
import dagger.hilt.android.scopes.ViewScoped;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedComponent;
import dagger.hilt.migration.DisableInstallInCheck;
import javax.inject.Singleton;

public final class App_HiltComponents {
  private App_HiltComponents() {
  }

  @Module(
      subcomponents = ServiceC.class
  )
  @DisableInstallInCheck
  abstract interface ServiceCBuilderModule {
    @Binds
    ServiceComponentBuilder bind(ServiceC.Builder builder);
  }

  @Module(
      subcomponents = ActivityRetainedC.class
  )
  @DisableInstallInCheck
  abstract interface ActivityRetainedCBuilderModule {
    @Binds
    ActivityRetainedComponentBuilder bind(ActivityRetainedC.Builder builder);
  }

  @Module(
      subcomponents = ActivityC.class
  )
  @DisableInstallInCheck
  abstract interface ActivityCBuilderModule {
    @Binds
    ActivityComponentBuilder bind(ActivityC.Builder builder);
  }

  @Module(
      subcomponents = ViewModelC.class
  )
  @DisableInstallInCheck
  abstract interface ViewModelCBuilderModule {
    @Binds
    ViewModelComponentBuilder bind(ViewModelC.Builder builder);
  }

  @Module(
      subcomponents = ViewC.class
  )
  @DisableInstallInCheck
  abstract interface ViewCBuilderModule {
    @Binds
    ViewComponentBuilder bind(ViewC.Builder builder);
  }

  @Module(
      subcomponents = FragmentC.class
  )
  @DisableInstallInCheck
  abstract interface FragmentCBuilderModule {
    @Binds
    FragmentComponentBuilder bind(FragmentC.Builder builder);
  }

  @Module(
      subcomponents = ViewWithFragmentC.class
  )
  @DisableInstallInCheck
  abstract interface ViewWithFragmentCBuilderModule {
    @Binds
    ViewWithFragmentComponentBuilder bind(ViewWithFragmentC.Builder builder);
  }

  @Component(
      modules = {
          AppModule.class,
          ActivityRetainedCBuilderModule.class,
          ServiceCBuilderModule.class,
          ApplicationContextModule.class,
          CoroutinesDispatchersModule.class,
          DatabaseModule.class,
          HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule.class,
          NetworkModule.class,
          ReceiverModule.class,
          RepositoryModule.class
      }
  )
  @Singleton
  public abstract static class SingletonC implements App_GeneratedInjector,
      UpdateAppReceiver_GeneratedInjector,
      FragmentGetContextFix.FragmentGetContextFixEntryPoint,
      HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint,
      ServiceComponentManager.ServiceComponentBuilderEntryPoint,
      SingletonComponent,
      GeneratedComponent {
  }

  @Subcomponent
  @ServiceScoped
  public abstract static class ServiceC implements ServiceComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ServiceComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          ActivityCBuilderModule.class,
          ViewModelCBuilderModule.class,
          CommonVM_HiltModules.KeyModule.class,
          ContainerViewModel_HiltModules.KeyModule.class,
          EditViewModel_HiltModules.KeyModule.class,
          FavoriteViewModel_HiltModules.KeyModule.class,
          FilesViewModel_HiltModules.KeyModule.class,
          HiltWrapper_ActivityRetainedComponentManager_LifecycleModule.class,
          HiltWrapper_SavedStateHandleModule.class,
          LanguageStartViewModel_HiltModules.KeyModule.class,
          MainViewModel_HiltModules.KeyModule.class,
          SearchViewModel_HiltModules.KeyModule.class,
          SelectFileViewModel_HiltModules.KeyModule.class,
          SelectImageViewModel_HiltModules.KeyModule.class,
          UninstallViewModel_HiltModules.KeyModule.class
      }
  )
  @ActivityRetainedScoped
  public abstract static class ActivityRetainedC implements ActivityRetainedComponent,
      ActivityComponentManager.ActivityComponentBuilderEntryPoint,
      HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ActivityRetainedComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          FragmentCBuilderModule.class,
          ViewCBuilderModule.class,
          HiltWrapper_ActivityModule.class,
          HiltWrapper_DefaultViewModelFactories_ActivityModule.class
      }
  )
  @ActivityScoped
  public abstract static class ActivityC implements ContainerActivity_GeneratedInjector,
      OfficeViewActivity_GeneratedInjector,
      IntroActivity_GeneratedInjector,
      LanguageStartActivity_GeneratedInjector,
      NoInternetActivity_GeneratedInjector,
      PermissionActivity_GeneratedInjector,
      SplashActivity_GeneratedInjector,
      ProblemActivity_GeneratedInjector,
      UninstallActivity_GeneratedInjector,
      WelcomeBackActivity_GeneratedInjector,
      ActivityComponent,
      DefaultViewModelFactories.ActivityEntryPoint,
      HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint,
      FragmentComponentManager.FragmentComponentBuilderEntryPoint,
      ViewComponentManager.ViewComponentBuilderEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ActivityComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          CommonVM_HiltModules.BindsModule.class,
          ContainerViewModel_HiltModules.BindsModule.class,
          EditViewModel_HiltModules.BindsModule.class,
          FavoriteViewModel_HiltModules.BindsModule.class,
          FilesViewModel_HiltModules.BindsModule.class,
          HiltWrapper_HiltViewModelFactory_ViewModelModule.class,
          LanguageStartViewModel_HiltModules.BindsModule.class,
          MainViewModel_HiltModules.BindsModule.class,
          SearchViewModel_HiltModules.BindsModule.class,
          SelectFileViewModel_HiltModules.BindsModule.class,
          SelectImageViewModel_HiltModules.BindsModule.class,
          UninstallViewModel_HiltModules.BindsModule.class
      }
  )
  @ViewModelScoped
  public abstract static class ViewModelC implements ViewModelComponent,
      HiltViewModelFactory.ViewModelFactoriesEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewModelComponentBuilder {
    }
  }

  @Subcomponent
  @ViewScoped
  public abstract static class ViewC implements ViewComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewComponentBuilder {
    }
  }

  @Subcomponent(
      modules = ViewWithFragmentCBuilderModule.class
  )
  @FragmentScoped
  public abstract static class FragmentC implements EditPdfFragment_GeneratedInjector,
      ImageSelectedFragment_GeneratedInjector,
      MainFragment_GeneratedInjector,
      FavoriteFragment_GeneratedInjector,
      FilesFragment_GeneratedInjector,
      SettingsFragment_GeneratedInjector,
      ToolsFragment_GeneratedInjector,
      MergingFragment_GeneratedInjector,
      LanguageFragment_GeneratedInjector,
      SearchFragment_GeneratedInjector,
      SelectFileFragment_GeneratedInjector,
      SelectImageFragment_GeneratedInjector,
      FragmentComponent,
      DefaultViewModelFactories.FragmentEntryPoint,
      ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends FragmentComponentBuilder {
    }
  }

  @Subcomponent
  @ViewScoped
  public abstract static class ViewWithFragmentC implements ViewWithFragmentComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewWithFragmentComponentBuilder {
    }
  }
}
