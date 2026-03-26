package ru.sochasapps.vk_education_create_ui.data


import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetailsRepository
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(private val api: AppApi, private val mapper: AppDetailsMapper) : AppDetailsRepository {

    override suspend fun getAppDetails(id: String): AppDetails? {
        return api.getAppDetails(id)?.let { mapper.toDomain(it) }
    }
}