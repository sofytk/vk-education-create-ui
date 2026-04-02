package ru.sochasapps.vk_education_create_ui.domain.applist

import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.MockData
import javax.inject.Inject

class AppListRepositoryImpl @Inject constructor() : AppListRepository {
    override suspend fun getAppList(): List<AppDetails> {
        return MockData.getAppsList()
    }
}