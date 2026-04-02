package ru.sochasapps.vk_education_create_ui.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.sochasapps.vk_education_create_ui.appdetails.AppDetailsContent
import ru.sochasapps.vk_education_create_ui.appdetails.AppDetailsScreen
import ru.sochasapps.vk_education_create_ui.appdetails.AppDetailsState
import ru.sochasapps.vk_education_create_ui.appslist.AppsListScreen
import ru.sochasapps.vk_education_create_ui.domain.appdetails.MockData

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "apps_list_screen",
    ) {

        composable("apps_list_screen") {
            AppsListScreen (navController)
        }

        composable(
            route = "app_info_screen/{appId}",
            arguments = listOf(navArgument("appId") { type = NavType.StringType })
        ) { backStackEntry ->
            val appId = backStackEntry.arguments?.getString("appId") ?: ""
            Log.i("RRRR", "App id: $appId")
            AppDetailsScreen(appId = appId, onBackClick = { navController.navigateUp() })
        }
    }
}