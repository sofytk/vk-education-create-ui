package ru.sochasapps.vk_education_create_ui.domain.appdetails

import kotlinx.coroutines.flow.Flow


interface AppDetailsRepository {
    suspend fun getAppDetails(id: String): AppDetails?
    suspend fun toggleWishlist(id: String)
    fun observeAppDetails(id: String): Flow<AppDetails>
}