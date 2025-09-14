package com.example.realstateapp.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator
import com.example.realstateapp.screens.HomeScreen

object BottomNavScreen : Screen {
    @Composable
    override fun Content() {
        Navigator(HomeScreen) { navigator ->
            Scaffold(
                bottomBar = {
                    BottomNavigationBar(navigator)
                }
            ) { padding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 0.dp)
                ) {
                    navigator.lastItem.Content()
                }
            }
        }
    }
}
