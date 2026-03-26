package ru.sochasapps.vk_education_create_ui.domain.appdetails


interface AppDetailsRepository {
    suspend fun getAppDetails(id: String): AppDetails?
}