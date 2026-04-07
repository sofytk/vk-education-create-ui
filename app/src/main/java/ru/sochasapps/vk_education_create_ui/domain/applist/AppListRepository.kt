package ru.sochasapps.vk_education_create_ui.domain.applist

import kotlinx.coroutines.flow.Flow
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppListItem
import ru.sochasapps.vk_education_create_ui.domain.appdetails.MockData

interface AppListRepository {
    suspend fun getAppList() : List<AppListItem>
}