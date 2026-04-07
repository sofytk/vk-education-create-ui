package ru.sochasapps.vk_education_create_ui.domain.appdetails

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.just
import io.mockk.Runs
import org.junit.Assert.*
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ToggleWishlistUseCaseTest {
    private val repository: AppDetailsRepository = mockk()
    private val useCase = ToggleWishlistUseCase(repository)

    @Test
    fun `invoke calls repository with correct id`() = runTest {
        val id = "123"
        coEvery { repository.toggleWishlist(id) } just Runs
        useCase(id)
        coVerify { repository.toggleWishlist(id) }
    }

    @Test
    fun `invoke handles multiple calls correctly`() = runTest {
        val id1 = "123"
        val id2 = "456"
        coEvery { repository.toggleWishlist(any()) } just Runs
        useCase(id1)
        useCase(id2)
        coVerify { repository.toggleWishlist(id1) }
        coVerify { repository.toggleWishlist(id2) }
    }

    @Test
    fun `invoke propagates exception from repository`() = runTest {
        val id = "123"
        coEvery { repository.toggleWishlist(id) } throws RuntimeException("Network error")
        val exception = runCatching { useCase(id) }.exceptionOrNull()
        assertNotNull(exception)
        assertTrue(exception is RuntimeException)
        assertEquals("Network error", exception?.message)
    }

    @Test
    fun `invoke returns Unit successfully`() = runTest {
        val id = "123"
        coEvery { repository.toggleWishlist(id) } just Runs
        val result = runCatching { useCase(id) }
        assertTrue(result.isSuccess)
        assertEquals(Unit, result.getOrNull())
    }
}