package ru.sochasapps.vk_education_create_ui.domain.applist

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import io.mockk.coEvery
import io.mockk.mockk
import org.junit.Assert.*
import org.junit.Test
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppListItem

@OptIn(ExperimentalCoroutinesApi::class)
class GetAppListUseCaseTest {
    private val repository: AppListRepository = mockk()
    private val useCase = GetAppListUseCase(repository)

    @Test
    fun `invoke returns list from repository`() = runTest {
        val expected = listOf(
            mockk<AppListItem>(),
            mockk<AppListItem>(),
            mockk<AppListItem>()
        )
        coEvery { repository.getAppList() } returns expected

        val result = useCase()

        assertEquals(expected, result)
        assertEquals(3, result.size)
    }

    @Test
    fun `invoke returns empty list when repository returns empty list`() = runTest {
        val expected = emptyList<AppListItem>()
        coEvery { repository.getAppList() } returns expected

        val result = useCase()

        assertNotNull(result)
        assertTrue(result.isEmpty())
        assertEquals(0, result.size)
    }

    @Test
    fun `invoke returns list with single item`() = runTest {
        val expected = listOf(mockk<AppListItem>())
        coEvery { repository.getAppList() } returns expected

        val result = useCase()

        assertEquals(1, result.size)
        assertEquals(expected[0], result[0])
    }

    @Test
    fun `invoke propagates exception from repository`() = runTest {
        coEvery { repository.getAppList() } throws RuntimeException("API error")

        val exception = runCatching { useCase() }.exceptionOrNull()

        assertNotNull(exception)
        assertTrue(exception is RuntimeException)
        assertEquals("API error", exception?.message)
    }


}