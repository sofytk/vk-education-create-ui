package ru.sochasapps.vk_education_create_ui.data

import io.mockk.coEvery
import io.mockk.coJustRun
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.unmockkAll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import ru.sochasapps.vk_education_create_ui.data.local.AppDetailsDao
import ru.sochasapps.vk_education_create_ui.data.local.AppDetailsEntity
import ru.sochasapps.vk_education_create_ui.data.local.AppDetailsEntityMapper
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails

@OptIn(ExperimentalCoroutinesApi::class)
class AppDetailsRepositoryImplTest {

    private lateinit var repository: AppDetailsRepositoryImpl
    private val api: AppApi = mockk()
    private val apiMapper: AppDetailsMapper = mockk()
    private val entityMapper: AppDetailsEntityMapper = mockk()
    private val dao: AppDetailsDao = mockk()

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = AppDetailsRepositoryImpl(api, apiMapper, entityMapper, dao)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        unmockkAll()
    }

    @Test
    fun `getAppDetails returns from db when entity exists`() = runTest {
        val id = "123"
        val entity = mockk<AppDetailsEntity>()
        val domain = mockk<AppDetails>()

        coEvery { dao.getAppDetails(id) } returns flowOf(entity)
        coEvery { entityMapper.toDomain(entity) } returns domain

        val result = repository.getAppDetails(id)

        Assert.assertEquals(domain, result)
        coVerify(exactly = 0) { api.getAppDetails(any()) }
    }

    @Test
    fun `getAppDetails fetches from api and saves when db empty`() = runTest {
        val id = "123"
        val dto = mockk<AppDetailsDto>()
        val domain = mockk<AppDetails>()
        val entity = mockk<AppDetailsEntity>()

        coEvery { dao.getAppDetails(id) } returns flowOf(null)
        coEvery { api.getAppDetails(id) } returns dto
        coEvery { apiMapper.toDomain(dto) } returns domain
        coEvery { entityMapper.toEntity(domain) } returns entity
        coJustRun { dao.insertAppDetails(entity) }

        val result = repository.getAppDetails(id)

        Assert.assertEquals(domain, result)
        coVerify { dao.insertAppDetails(entity) }
    }

    @Test
    fun `getAppDetails returns null when db and api are empty`() = runTest {
        val id = "123"
        coEvery { dao.getAppDetails(id) } returns flowOf(null)
        coEvery { api.getAppDetails(id) } returns null

        val result = repository.getAppDetails(id)

        Assert.assertNull(result)
        coVerify(exactly = 0) { dao.insertAppDetails(any()) }
    }

    @Test
    fun `observeAppDetails returns flow from dao mapped to domain`() = runTest {
        val id = "123"
        val entity = mockk<AppDetailsEntity>()
        val domain = mockk<AppDetails>()

        coEvery { dao.getAppDetails(id) } returns flowOf(entity)
        coEvery { entityMapper.toDomain(entity) } returns domain

        val result = repository.observeAppDetails(id).first()

        Assert.assertEquals(domain, result)
    }

    @Test
    fun `toggleWishlist changes from true to false`() = runTest {
        val id = "123"
        val entity = mockk<AppDetailsEntity>()
        every { entity.isInWishlist } returns true
        coEvery { dao.getAppDetails(id) } returns flowOf(entity)
        coJustRun { dao.updateWishlistStatus(id, false) }

        repository.toggleWishlist(id)

        coVerify { dao.updateWishlistStatus(id, false) }
    }
}