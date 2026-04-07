package ru.sochasapps.vk_education_create_ui.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.sochasapps.vk_education_create_ui.domain.appdetails.Category

@Serializable
data class AppListItemDto(
    val id: String,
    val name: String,
    val description: String,
    val category: Category,
    val iconUrl: String
)
