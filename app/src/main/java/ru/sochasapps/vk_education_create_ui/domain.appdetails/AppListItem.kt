package ru.sochasapps.vk_education_create_ui.domain.appdetails

data class AppListItem (
    val id: String,
    val name: String,
    val description: String,
    val category: Category,
    val iconUrl: String
)