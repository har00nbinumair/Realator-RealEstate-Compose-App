package com.example.realstateapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import cafe.adriel.voyager.navigator.Navigator
import com.example.realstateapp.screens.SplashScreen
import com.example.realstateapp.ui.theme.RealStateAppTheme
import com.example.realstateapp.viewmodels.FirebaseViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RealStateAppTheme {
                Navigator(SplashScreen)
            }
        }
    }
}


