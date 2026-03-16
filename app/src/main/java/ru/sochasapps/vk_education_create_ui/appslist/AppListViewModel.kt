package ru.sochasapps.vk_education_create_ui.appslist

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.MockData
import ru.sochasapps.vk_education_create_ui.domain.applist.AppListRepository
import javax.inject.Inject


sealed class AppListState{
    data object Loading : AppListState()
    data class Content(val appsList : List<AppDetails>) : AppListState()
    data class Error(val message : String) : AppListState()
}

sealed interface AppListEvent {
    data class ShowError(val message: String) : AppListEvent
    data class ShowSnackbar(val message: String) : AppListEvent
}

@HiltViewModel
class AppListViewModel @Inject constructor(private val repository: AppListRepository) : ViewModel() {

    private val _state = MutableStateFlow<AppListState>(AppListState.Loading)
    val state = _state.asStateFlow()

    private val _events = Channel<AppListEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        getAppList()
    }

    fun getAppList() {
        viewModelScope.launch {
            Log.d("RRRR", "Вызов getAppList()")
            _state.value = AppListState.Loading

            try {
                val result = repository.getAppList()
                _state.value = AppListState.Content(result)
            } catch (e: Exception) {
                _state.value = AppListState.Error(e.message ?: "Неизвестная ошибка. Попробуйте позже")
                _events.send(AppListEvent.ShowError(e.message ?: "Неизвестная ошибка. Попробуйте позже"))
            }
        }
    }

    fun refreshAppList() {
        getAppList()
    }

    fun onLogoClicked(appTitle : String) {
        viewModelScope.launch {
            Log.d("RRRR", "Вызов onLogoClicked()")
            _events.send(AppListEvent.ShowSnackbar("Нажато $appTitle"))
        }
    }

}