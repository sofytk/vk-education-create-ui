package ru.sochasapps.vk_education_create_ui.presentation.appdetails

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import ru.sochasapps.vk_education_create_ui.domain.appdetails.GetAppDetailsUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetailsRepository
import ru.sochasapps.vk_education_create_ui.domain.appdetails.ToggleWishlistUseCase
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val getAppDetailsUseCase: GetAppDetailsUseCase,
    private val toggleWishlistUseCase: ToggleWishlistUseCase,
    private val repository: AppDetailsRepository
) : ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state = _state.asStateFlow()

    private val _events = Channel<AppDetailsEvent>(BUFFERED)
    val events = _events.receiveAsFlow()

    private var appId: String = ""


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

        this.appId = id

        viewModelScope.launch {
            _state.value = AppDetailsState.Loading
            try {
                val appDetails = getAppDetailsUseCase(id)
                _state.value = if (appDetails != null) {
                    Log.i("RRRR", "Screnshot list: ${appDetails.screenshotUrlList}")
                    AppDetailsState.Content(
                        appDetails = appDetails,
                        descriptionCollapsed = false
                    )
                } else {
                    AppDetailsState.Error
                }
                observeAppDetails()
            } catch (e: Exception) {
                Log.e("RRRR", e.message.toString())
                _state.value = AppDetailsState.Error
            }
        }
    }

    private fun observeAppDetails() {
        viewModelScope.launch {
            repository.observeAppDetails(appId)
                .catch { e ->
                    Log.e("RRRR", "Observe error: ${e.message}")
                    _state.value = AppDetailsState.Error
                }
                .collect { appDetails ->
                    val currentState = _state.value
                    if (currentState is AppDetailsState.Content) {
                        _state.value = currentState.copy(
                            appDetails = appDetails
                        )
                    } else {
                        _state.value = AppDetailsState.Content(
                            appDetails = appDetails,
                            descriptionCollapsed = false
                        )
                    }
                }
        }
    }

    fun toggleWishlist() {
        viewModelScope.launch {
            toggleWishlistUseCase(appId)
        }
    }
}
