package ru.sochasapps.vk_education_create_ui.data


import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppListItem
import ru.sochasapps.vk_education_create_ui.domain.applist.AppListRepository
import javax.inject.Inject

class AppListRepositoryImpl @Inject constructor(private val mapper: AppListItemMapper, private val api: AppApi) : AppListRepository {
    override suspend fun getAppList(): List<AppListItem> {
        return api.getAppList()?.map { entity ->
            mapper.toDomain(entity)
        } ?: listOf()
    }
}
