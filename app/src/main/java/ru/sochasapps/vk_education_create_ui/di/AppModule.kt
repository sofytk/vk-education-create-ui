package ru.sochasapps.vk_education_create_ui.di

import android.app.Application
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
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
import ru.sochasapps.vk_education_create_ui.data.local.AppDatabase
import ru.sochasapps.vk_education_create_ui.data.local.AppDetailsDao
import ru.sochasapps.vk_education_create_ui.data.local.AppDetailsEntityMapper
import ru.sochasapps.vk_education_create_ui.domain.appdetails.ToggleWishlistUseCase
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

    private val migration_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            database.execSQL("ALTER TABLE app_details ADD COLUMN isInWishlist INTEGER NOT NULL DEFAULT 0")
        }
    }

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).addMigrations(migration_1_2).build()
    }

    @Provides
    @Singleton
    fun provideAppDetailsDao(database: AppDatabase): AppDetailsDao {
        return database.appDetailsDao()
    }

    @Provides
    @Singleton
    fun provideAppDetailsEntityMapper(): AppDetailsEntityMapper {
        return AppDetailsEntityMapper()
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
    fun provideToggleUseCase(repository: AppDetailsRepository): ToggleWishlistUseCase {
        return ToggleWishlistUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideAppDetailsRepository(api: AppApi,
                                     dao: AppDetailsDao,
                                     mapper: AppDetailsMapper,
                                     entityMapper: AppDetailsEntityMapper): AppDetailsRepository {
        return AppDetailsRepositoryImpl(api, mapper, entityMapper, dao)
    }

    @Provides
    @Singleton
    fun provideAppListRepository(api: AppApi, mapper: AppListItemMapper): AppListRepository {
        return AppListRepositoryImpl(
            mapper,
            api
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