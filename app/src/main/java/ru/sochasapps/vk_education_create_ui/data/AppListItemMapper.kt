package ru.sochasapps.vk_education_create_ui.data

import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppListItem

class AppListItemMapper {
    fun toDomain(dto: AppListItemDto): AppListItem =  AppListItem(
        id = dto.id,
        name = dto.name,
        category = dto.category,
        iconUrl = dto.iconUrl,
        description = dto.description,
    )
}