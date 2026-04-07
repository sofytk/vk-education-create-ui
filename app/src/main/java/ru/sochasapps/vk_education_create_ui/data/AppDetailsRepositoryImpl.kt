package ru.sochasapps.vk_education_create_ui.data


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import ru.sochasapps.vk_education_create_ui.data.local.AppDetailsDao
import ru.sochasapps.vk_education_create_ui.data.local.AppDetailsEntityMapper
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetailsRepository
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(private val api: AppApi, private val apiMapper: AppDetailsMapper, private val entityMapper: AppDetailsEntityMapper, private val dao: AppDetailsDao) : AppDetailsRepository {

    override suspend fun getAppDetails(id: String): AppDetails? {
        val entity = dao.getAppDetails(id).firstOrNull()
        if (entity != null) {
            return entityMapper.toDomain(entity)
        }

        val dto = api.getAppDetails(id)
        val domain = dto?.let { apiMapper.toDomain(it) }
        val newEntity = domain?.let { entityMapper.toEntity(it) }

        newEntity?.let {
            withContext(Dispatchers.IO) {
                dao.insertAppDetails(it)
            }
        }

        return domain
    }

    override fun observeAppDetails(id: String): Flow<AppDetails> {
        return dao.getAppDetails(id)
            .filterNotNull()
            .map { entityMapper.toDomain(it) }
    }

    override suspend fun toggleWishlist(id: String) {
        val currentEntity = dao.getAppDetails(id).firstOrNull()
        currentEntity?.let {
            val newWishlistStatus = !it.isInWishlist
            withContext(Dispatchers.IO) {
                dao.updateWishlistStatus(id, newWishlistStatus)
            }
        }
    }
}