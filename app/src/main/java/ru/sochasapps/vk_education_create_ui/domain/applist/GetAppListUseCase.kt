package ru.sochasapps.vk_education_create_ui.domain.applist

import kotlinx.coroutines.flow.Flow
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetailsRepository

class GetAppListUseCase(private val appListRepository: AppListRepository){
    suspend operator fun invoke(): List<AppDetails>? =
        appListRepository.getAppList()
}