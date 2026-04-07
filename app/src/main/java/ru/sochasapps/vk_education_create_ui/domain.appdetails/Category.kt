package ru.sochasapps.vk_education_create_ui.domain.appdetails

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class Category {
    @SerialName("Приложения")
    APP,

    @SerialName("Игры")
    GAME,

    @SerialName("Производительность")
    PRODUCTIVITY,

    @SerialName("Социальные сети")
    SOCIAL,

    @SerialName("Образование")
    EDUCATION,

    @SerialName("Развлечения")
    ENTERTAINMENT,

    @SerialName("Музыка")
    MUSIC,

    @SerialName("Видео")
    VIDEO,

    @SerialName("Фотография")
    PHOTOGRAPHY,

    @SerialName("Фото и видео")
    MEDIA,

    @SerialName("Здоровье и фитнес")
    HEALTH,

    @SerialName("Спорт")
    SPORTS,

    @SerialName("Новости")
    NEWS,

    @SerialName("Книги и справочники")
    BOOKS,

    @SerialName("Бизнес")
    BUSINESS,

    @SerialName("Финансы")
    FINANCE,

    @SerialName("Путешествия")
    TRAVEL,

    @SerialName("Навигация")
    MAPS,

    @SerialName("Еда и напитки")
    FOOD,

    @SerialName("Шопинг")
    SHOPPING,

    @SerialName("Утилиты")
    UTILITIES,

    @SerialName("Образ жизни")
    LIFESTYLE,

    @SerialName("Общение")
    CHAT,
    @SerialName("Погода")
    WEATHER
}