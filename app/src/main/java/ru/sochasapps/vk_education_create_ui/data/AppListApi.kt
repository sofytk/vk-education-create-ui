package ru.sochasapps.vk_education_create_ui.data


import ru.sochasapps.vk_education_create_ui.domain.appdetails.MockData

class AppListApi {

    fun getListFromServer() : List<AppDetailsDto>{
        return MockData.getAppsDtoList();
    }

}