package ru.sochasapps.vk_education_create_ui.data

import retrofit2.http.GET
import retrofit2.http.Path

interface AppApi {

    @GET("/catalog")
    suspend fun getAppList(): List<AppListItemDto>?

    @GET("/catalog/{id}")
    suspend fun getAppDetails(@Path("id") id: String): AppDetailsDto?


}