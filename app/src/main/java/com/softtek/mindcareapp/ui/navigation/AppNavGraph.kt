package com.softtek.mindcareapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.softtek.mindcareapp.ui.screen.home.HomeScreen
import com.softtek.mindcareapp.ui.screen.mood.MoodScreen
import com.softtek.mindcareapp.ui.screen.progress.ProgressScreen
import com.softtek.mindcareapp.ui.screen.support.SupportScreen
import com.softtek.mindcareapp.ui.screen.psychosocial.PsychosocialScreen

@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") { HomeScreen(navController) }

        composable("mood") {
            MoodScreen(onBackClick = { navController.popBackStack() })
        }

        composable("psychosocial") {
            PsychosocialScreen(onBackClick = { navController.popBackStack() })
        }

        composable("support") {
            SupportScreen(onBackClick = { navController.popBackStack() })
        }

        composable("progress") {
            ProgressScreen(onBackClick = { navController.popBackStack() })
        }

    }
}