package com.example.habitai.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.habitai.ui.navigation.Screen
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(modifier: Modifier = Modifier, navController: NavController){
    LaunchedEffect(Unit) {
        delay(2000)
        navController.navigate(Screen.Login.route){
            popUpTo(Screen.SplashScreen.route) { inclusive = true }
        }
        }
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text("HabitAi", style = MaterialTheme.typography.headlineMedium)
    }
}