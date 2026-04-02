package ru.sochasapps.vk_education_create_ui.domain.appdetails

import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow


class GetAppDetailsUseCase (
    private val appDetailsRepository: AppDetailsRepository,
) {
    suspend operator fun invoke(id: String): Flow<AppDetails?> =
        appDetailsRepository.getAppDetails(id)
}