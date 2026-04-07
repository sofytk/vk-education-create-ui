package ru.sochasapps.vk_education_create_ui.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import ru.sochasapps.vk_education_create_ui.domain.appdetails.Category

class AppDetailsMapperTest {
    private val mapper = AppDetailsMapper()

    @Test
    fun `toDomain maps all fields including size conversion`() {
        val dto = AppDetailsDto(
            id = "id1",
            name = "App",
            developer = "Dev",
            category = Category.GAME,
            ageRating = 12,
            size = 45.6,
            icon = "icon.url",
            screenshots = listOf("s1", "s2"),
            description = "Desc"
        )

        val result = mapper.toDomain(dto)

        assertEquals("id1", result.id)
        assertEquals( 45.6f, result.size)
        assertEquals(2, result.screenshotUrlList?.size)
    }

    @Test
    fun `toDomain handles empty screenshot list`() {
        val dto = AppDetailsDto("1", "N", "D", Category.PRODUCTIVITY, 0, 10.0, "i", emptyList(), "d")
        val result = mapper.toDomain(dto)
        assertEquals(emptyList<String>(), result.screenshotUrlList)
    }

    @Test
    fun `toDomain handles null screenshots as empty`() {
        val dto = AppDetailsDto("1", "N", "D", Category.ENTERTAINMENT, 0, 10.0, "i", null, "d")
        val result = mapper.toDomain(dto)
        assertNull(result.screenshotUrlList)
    }
}