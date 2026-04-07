package ru.sochasapps.vk_education_create_ui.presentation.appdetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel


@Composable
fun AppDetailsScreen(
    appId: String,
    viewModel: AppDetailsViewModel = hiltViewModel(),
    onBackClick: () -> Unit,
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(appId) {
        if (state is AppDetailsState.Loading) {
            viewModel.getAppDetails(appId)
        }
    }

    when (val currentState = state) {
        is AppDetailsState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        is AppDetailsState.Content -> {
            AppDetailsContent(
                content = currentState,
                onBackClick = { onBackClick() },
                onShareClick = { },
                onInstallClick = { },
                onReadMoreClick = { },
                onDeveloperClick = { },
                modifier = Modifier.fillMaxSize(),
                onWishlistClick = { viewModel.toggleWishlist() }
            )
        }
        is AppDetailsState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Приложение не найдено")
            }
        }
    }
}