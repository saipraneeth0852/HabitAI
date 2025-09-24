package com.example.habitai.ui.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.habitai.ui.screens.GreetingScreen
import com.example.habitai.ui.screens.HomeScreen
import com.example.habitai.ui.screens.LoginScreen
import com.example.habitai.ui.screens.SplashScreen

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier){
    NavHost(
        navController = navController,
        startDestination = Screen.SplashScreen.route,
        modifier = modifier
    ) {
        composable(Screen.SplashScreen.route) { SplashScreen(navController = navController) }
        composable(Screen.Greeting.route) { GreetingScreen(navController) }
        composable(Screen.Home.route) { HomeScreen() }
        composable (Screen.Login.route){ LoginScreen(navController = navController) }

    }
}

sealed class Screen(val route: String){
    object Greeting: Screen("greeting")
    object Home: Screen("home")
    object SplashScreen: Screen("splash")
    object Login: Screen("login")
}
