package ru.sochasapps.vk_education_create_ui.data

import org.junit.Test
import ru.sochasapps.vk_education_create_ui.domain.appdetails.Category
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals

class AppListItemMapperTest {
    private val mapper = AppListItemMapper()

    @Test
    fun `toDomain maps all fields correctly`() {
        val dto = AppListItemDto(
            id = "1",
            name = "Game",
            category = Category.GAME,
            iconUrl = "http://icon.com",
            description = "desc"
        )

        val result = mapper.toDomain(dto)

        assertEquals("1", result.id)
        assertEquals("Game", result.name)
        assertEquals(Category.GAME, result.category)
        assertEquals("http://icon.com", result.iconUrl)
        assertEquals("desc", result.description)
    }

    @Test
    fun `toDomain handles empty strings`() {
        val dto = AppListItemDto(
            id = "3",
            name = "",
            category = Category.GAME,
            iconUrl = "",
            description = ""
        )
        val result = mapper.toDomain(dto)

        assertEquals("", result.name)
        assertEquals("", result.iconUrl)
        assertEquals("", result.description)
    }

    @Test
    fun `toDomain works with multiple mappers independently`() {
        val dto1 = AppListItemDto(
            id = "1",
            name = "A",
            category = Category.GAME,
            iconUrl = "U",
            description = "D"
        )
        val dto2 = AppListItemDto(
            id = "2",
            name = "B",
            category = Category.PRODUCTIVITY,
            iconUrl = "U2",
            description = "D2"
        )
        val result1 = mapper.toDomain(dto1)
        val result2 = mapper.toDomain(dto2)

        assertNotEquals(result1.id, result2.id)
    }

}
