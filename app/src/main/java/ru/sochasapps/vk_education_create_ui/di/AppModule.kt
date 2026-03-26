package ru.sochasapps.vk_education_create_ui.di

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import ru.sochasapps.vk_education_create_ui.data.AppApi
import ru.sochasapps.vk_education_create_ui.data.AppDetailsMapper
import ru.sochasapps.vk_education_create_ui.data.AppListItemMapper
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetailsRepository
import ru.sochasapps.vk_education_create_ui.data.AppDetailsRepositoryImpl
import ru.sochasapps.vk_education_create_ui.domain.appdetails.GetAppDetailsUseCase
import ru.sochasapps.vk_education_create_ui.domain.applist.AppListRepository
import ru.sochasapps.vk_education_create_ui.data.AppListRepositoryImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://185.103.109.134")
            .addConverterFactory(Json {
                ignoreUnknownKeys = true
            }.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    @Provides
    @Singleton
    fun provideAppApi(retrofit: Retrofit): AppApi {
        return retrofit.create(AppApi::class.java)
    }

    @Provides
    @Singleton
    fun provideGetAppDetailsUseCase(repository: AppDetailsRepository): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideAppDetailsRepository(): AppDetailsRepository {
        return AppDetailsRepositoryImpl(provideAppApi(provideRetrofit()),
            provideAppDetailsMapper())
    }

    @Provides
    @Singleton
    fun provideAppListRepository(): AppListRepository {
        return AppListRepositoryImpl(
            provideAppItemMapper(),
            api = provideAppApi(provideRetrofit())
        )
    }

    @Provides
    @Singleton
    fun provideAppDetailsMapper(): AppDetailsMapper {
        return AppDetailsMapper()
    }

    @Provides
    @Singleton
    fun provideAppItemMapper(): AppListItemMapper {
        return AppListItemMapper()
    }


}