package ru.sochasapps.vk_education_create_ui.domain.appdetails

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor() : AppDetailsRepository {

    override suspend fun getAppDetails(id: String): Flow<AppDetails?> {
        return flow {
            val app = MockData.getAppsList().find { it.id == id }
            emit(app)
        }
    }
}