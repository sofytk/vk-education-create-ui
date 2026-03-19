package ru.sochasapps.vk_education_create_ui.data

import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.MockData
import ru.sochasapps.vk_education_create_ui.domain.applist.AppListRepository
import javax.inject.Inject

class AppListRepositoryImpl @Inject constructor(private val mapper: AppDetailsMapper, private val api: AppListApi) : AppListRepository {
    override suspend fun getAppList(): List<AppDetails> {
        return api.getListFromServer().map { entity ->
            mapper.toDomain(entity)
        }
    }
}
