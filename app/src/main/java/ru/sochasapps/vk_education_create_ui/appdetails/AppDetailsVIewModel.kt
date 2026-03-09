package ru.sochasapps.vk_education_create_ui.appdetails

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ru.sochasapps.vk_education_create_ui.domain.appdetails.GetAppDetailsUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val getAppDetailsUseCase: GetAppDetailsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state = _state.asStateFlow()

    private val _events = Channel<AppDetailsEvent>(BUFFERED)
    val events = _events.receiveAsFlow()



    fun showUnderDevelopmentMessage() {
        viewModelScope.launch {
            _events.send(AppDetailsEvent.UnderDevelopment)
        }
    }

    fun collapseDescription() {
        _state.update { currentState ->
            if (currentState is AppDetailsState.Content) {
                currentState.copy(descriptionCollapsed = true)
            } else {
                currentState
            }
        }
    }

    fun getAppDetails(id: String) {
        Log.i("RRRR", "viewModel $id")
        if (id.isBlank()) {
            _state.value = AppDetailsState.Error
            return
        }
        viewModelScope.launch {
            _state.value = AppDetailsState.Loading

            getAppDetailsUseCase(id).collect { Log.i("RRRR", "app details $it") }
            getAppDetailsUseCase(id).catch { e ->
                _state.value = AppDetailsState.Error
                Log.d("HOHOHO", "ERROR $e")
            }.collect { appDetails ->
                appDetails?.id?.let { Log.i("RRRR", "app details $it") }
                _state.value = AppDetailsState.Content(
                    appDetails = appDetails!!,
                    descriptionCollapsed = false
                )
            }
        }
    }
}