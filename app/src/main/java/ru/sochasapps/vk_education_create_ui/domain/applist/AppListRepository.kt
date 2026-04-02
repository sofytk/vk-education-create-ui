package ru.sochasapps.vk_education_create_ui.domain.applist

import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.MockData

interface AppListRepository {
    suspend fun getAppList() : List<AppDetails>
}