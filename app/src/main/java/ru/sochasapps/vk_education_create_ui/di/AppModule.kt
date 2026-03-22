package ru.sochasapps.vk_education_create_ui.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.sochasapps.vk_education_create_ui.data.AppDetailsMapper
import ru.sochasapps.vk_education_create_ui.data.AppListApi
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetailsRepository
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetailsRepositoryImpl
import ru.sochasapps.vk_education_create_ui.domain.appdetails.GetAppDetailsUseCase
import ru.sochasapps.vk_education_create_ui.domain.applist.AppListRepository
import ru.sochasapps.vk_education_create_ui.data.AppListRepositoryImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    @Provides
    @Singleton
    fun provideGetAppDetailsUseCase(repository: AppDetailsRepository): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideAppDetailsRepository(): AppDetailsRepository {
        return AppDetailsRepositoryImpl()
    }

    @Binds
    @Singleton
    fun provideAppListRepository(): AppListRepository {
        return AppListRepositoryImpl(
            provideAppDetailsMapper(),
            api = provideAppListApi()
        )
    }

    @Provides
    @Singleton
    fun provideAppDetailsMapper(): AppDetailsMapper {
        return AppDetailsMapper()
    }

    @Provides
    @Singleton
    fun provideAppListApi(): AppListApi {
        return AppListApi()
    }

}