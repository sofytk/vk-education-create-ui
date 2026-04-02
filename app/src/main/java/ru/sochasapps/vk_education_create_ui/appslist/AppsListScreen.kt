package ru.sochasapps.vk_education_create_ui.appslist

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import ru.sochasapps.vk_education_create_ui.domain.appdetails.AppDetails
import ru.sochasapps.vk_education_create_ui.domain.appdetails.MockData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppsListScreen(navController: NavHostController){

    val apps = remember { MockData.getAppsList() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "RuStore",
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(apps) { app ->
                AppListItem(
                    app = app,
                    onClick = {
                        navController.navigate("app_info_screen/${app.id}")
                    }
                )
            }
        }
    }
}