package ru.sochasapps.vk_education_create_ui.domain.appdetails

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import org.junit.Assert.*
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetAppDetailsUseCaseTest {
    private val repository: AppDetailsRepository = mockk()
    private val useCase = GetAppDetailsUseCase(repository)

    @Test
    fun `invoke returns data from repository`() = runTest {
        val id = "123"
        val expected = mockk<AppDetails>()
        coEvery { repository.getAppDetails(id) } returns expected

        val result = useCase(id)

        assertEquals(expected, result)
    }

    @Test
    fun `invoke returns null when repository returns null`() = runTest {
        coEvery { repository.getAppDetails(any()) } returns null

        val result = useCase("any")

        assertNull(result)
    }

    @Test
    fun `invoke propagates exception from repository`() = runTest {
        coEvery { repository.getAppDetails(any()) } throws RuntimeException("DB error")

        val exception = runCatching { useCase("id") }.exceptionOrNull()

        assertNotNull(exception)
        assertTrue(exception is RuntimeException)
        assertEquals("DB error", exception?.message)
    }

    @Test
    fun `invoke calls repository with correct id`() = runTest {
        coEvery { repository.getAppDetails("correct") } returns null

        useCase("correct")

        coVerify { repository.getAppDetails("correct") }
    }

}