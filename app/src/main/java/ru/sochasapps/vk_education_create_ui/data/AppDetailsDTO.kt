package ru.sochasapps.vk_education_create_ui.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.sochasapps.vk_education_create_ui.domain.appdetails.Category

@Serializable
data class AppDetailsDto(
    val id: String,
    val name: String,
    val developer: String,
    val category: Category,
    val ageRating: Int,
    val size: Double,
    @SerialName("iconUrl")
    val icon: String,
    @SerialName("screenshotUrlList")
    val screenshots: List<String>? = null,
    val description: String,
)
