package ru.sochasapps.vk_education_create_ui.presentation.appdetails

import androidx.compose.runtime.Immutable
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails

@Immutable
sealed interface AppDetailsState {
    data object Error : AppDetailsState
    data object Loading : AppDetailsState
    data class Content(
        val appDetails: AppDetails,
        val descriptionCollapsed: Boolean,
    ) : AppDetailsState
}