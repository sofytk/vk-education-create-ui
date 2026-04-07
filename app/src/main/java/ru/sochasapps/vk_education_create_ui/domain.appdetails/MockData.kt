package ru.sochasapps.vk_education_create_ui.domain.appdetails

import ru.sochasapps.vk_education_create_ui.data.AppDetailsDto
import java.util.UUID
import kotlin.collections.listOf

object MockData {

    val listOfApps = listOf(
        AppDetails(
            id = UUID.randomUUID().toString(),
            name = "СберБанк Онлайн – с Салютом",
            description = "Больше чем банк",
            category = Category.FINANCE,
            iconUrl = "https://avatars.mds.yandex.net/get-altay/15413593/2a000001985a05f6b99cae3ee2ca9a4f521f/orig",
            ageRating = 12,
            size = 200f,
            developer = "Sber",
            screenshotUrlList = listOf()
        ),
        AppDetails(
            id = UUID.randomUUID().toString(),
            name = "Яндекс.Браузер — с Алисой",
            description = "Быстрый и безопасный браузер",
            category = Category.UTILITIES,
            iconUrl = "https://is1-ssl.mzstatic.com/image/thumb/PurpleSource221/v4/70/1d/2d/701d2dd5-175d-b880-6f6d-9135868065e4/Placeholder.mill/1200x630wa.jpg",
            ageRating = 12,
            size = 200f,
            developer = "Ya",
            screenshotUrlList = listOf()
        ),
        AppDetails(
            id = UUID.randomUUID().toString(),
            name = "Почта Mail.ru",
            description = "Почтовый клиент для любых ящиков",
            category = Category.UTILITIES,
            iconUrl = "https://avatars.mds.yandex.net/i?id=386ca08a353360f4d9c00276faad787844834369-12809540-images-thumbs&n=13",
            ageRating = 12,
            size = 112f,
            developer = "VK",
            screenshotUrlList = listOf()
        ),
        AppDetails(
            id = UUID.randomUUID().toString(),
            name = "Яндекс Навигатор",
            description = "Парковки и заправки – по пути",
            category = Category.MAPS,
            iconUrl = "https://avatars.mds.yandex.net/i?id=270652b9f072e3d54ccc9f5c9ded9ed0c123dc36-4449886-images-thumbs&n=13",
            ageRating = 6,
            size = 190f,
            developer = "Ya",
            screenshotUrlList = listOf()
        ),
        AppDetails(
            id = UUID.randomUUID().toString(),
            name = "Мой МТС",
            description = "Мой МТС — центр экосистемы МТС",
            category = Category.UTILITIES,
            iconUrl = "https://img.championat.com/i/b/c/16801688641844776610.jpg",
            ageRating = 12,
            size = 100f,
            developer = "MTS",
            screenshotUrlList = listOf()
        ),
        AppDetails(
            id = UUID.randomUUID().toString(),
            name = "Яндекс — с Алисой",
            description = "Яндекс — поиск всегда под рукой",
            category = Category.UTILITIES,
            iconUrl = "https://is1-ssl.mzstatic.com/image/thumb/Purple221/v4/31/78/99/31789968-f6de-98af-13de-63bf4326d93d/YandexAppIcon-0-0-1x_U007epad-0-11-0-85-220.png/1200x630wa.png",
            ageRating = 12,
            size = 182f,
            developer = "Ya",
            screenshotUrlList = listOf()
        )
    )


    val listOfAppsDTO = listOf(
        AppDetailsDto(
            id = UUID.randomUUID().toString(),
            name = "СберБанк Онлайн – с Салютом",
            description = "Больше чем банк",
            category = Category.FINANCE,
            icon = "https://avatars.mds.yandex.net/get-altay/15413593/2a000001985a05f6b99cae3ee2ca9a4f521f/orig",
            ageRating = 12,
            size = 200.0,
            developer = "Sber",
            screenshots = listOf()
        ),
        AppDetailsDto(
            id = UUID.randomUUID().toString(),
            name = "Яндекс.Браузер — с Алисой",
            description = "Быстрый и безопасный браузер",
            category = Category.UTILITIES,
            icon = "https://is1-ssl.mzstatic.com/image/thumb/PurpleSource221/v4/70/1d/2d/701d2dd5-175d-b880-6f6d-9135868065e4/Placeholder.mill/1200x630wa.jpg",
            ageRating = 12,
            size = 200.0,
            developer = "Ya",
            screenshots = listOf()
        ),
        AppDetailsDto(
            id = UUID.randomUUID().toString(),
            name = "Почта Mail.ru",
            description = "Почтовый клиент для любых ящиков",
            category = Category.UTILITIES,
            icon = "https://avatars.mds.yandex.net/i?id=386ca08a353360f4d9c00276faad787844834369-12809540-images-thumbs&n=13",
            ageRating = 12,
            size = 112.0,
            developer = "VK",
            screenshots = listOf()
        ),
        AppDetailsDto(
            id = UUID.randomUUID().toString(),
            name = "Яндекс Навигатор",
            description = "Парковки и заправки – по пути",
            category = Category.MAPS,
            icon = "https://avatars.mds.yandex.net/i?id=270652b9f072e3d54ccc9f5c9ded9ed0c123dc36-4449886-images-thumbs&n=13",
            ageRating = 6,
            size = 190.0,
            developer = "Ya",
            screenshots = listOf()
        ),
        AppDetailsDto(
            id = UUID.randomUUID().toString(),
            name = "Мой МТС",
            description = "Мой МТС — центр экосистемы МТС",
            category = Category.UTILITIES,
            icon = "https://img.championat.com/i/b/c/16801688641844776610.jpg",
            ageRating = 12,
            size = 100.0,
            developer = "MTS",
            screenshots = listOf()
        ),
        AppDetailsDto(
            id = UUID.randomUUID().toString(),
            name = "Яндекс — с Алисой",
            description = "Яндекс — поиск всегда под рукой",
            category = Category.UTILITIES,
            icon = "https://is1-ssl.mzstatic.com/image/thumb/Purple221/v4/31/78/99/31789968-f6de-98af-13de-63bf4326d93d/YandexAppIcon-0-0-1x_U007epad-0-11-0-85-220.png/1200x630wa.png",
            ageRating = 12,
            size = 182.0,
            developer = "Ya",
            screenshots = listOf()
        )
    )

    fun getAppsList(): List<AppDetails> {
        return listOfApps
    }

    fun getAppsDtoList(): List<AppDetailsDto> {
        return listOfAppsDTO
    }
}