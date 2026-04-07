package ru.sochasapps.vk_education_create_ui.data.local

import androidx.room.TypeConverter
import ru.sochasapps.vk_education_create_ui.domain.appdetails.Category

class CategoryConverter {
    @TypeConverter
    fun fromCategory(category: Category): String = category.name

    @TypeConverter
    fun toCategory(categoryName: String): Category = Category.valueOf(categoryName)
}