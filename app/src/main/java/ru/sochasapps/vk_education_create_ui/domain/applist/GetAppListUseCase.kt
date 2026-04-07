package ru.sochasapps.vk_education_create_ui.domain.applist

import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppListItem
import javax.inject.Inject

class GetAppListUseCase @Inject constructor (private val appListRepository: AppListRepository){
    suspend operator fun invoke(): List<AppListItem> =
        appListRepository.getAppList()
}