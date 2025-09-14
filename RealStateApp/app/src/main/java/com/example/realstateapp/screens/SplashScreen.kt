package com.example.realstateapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R
import com.example.realstateapp.navigation.BottomNavScreen
import com.example.realstateapp.viewmodels.AuthState
import com.example.realstateapp.viewmodels.FirebaseViewModel
import kotlinx.coroutines.delay

object SplashScreen : Screen {
    @Composable
    override fun Content() {
        SplashScreenContent()
    }
}

@Composable
fun SplashScreenContent(){
    val navigator = LocalNavigator.currentOrThrow
    val firebaseViewModel = remember { FirebaseViewModel() }
    val authState by firebaseViewModel.authState.collectAsState()

    LaunchedEffect(Unit) {
        delay(2000)

        when (authState) {
            is AuthState.LoggedIn -> navigator.replaceAll(BottomNavScreen)
            else -> navigator.replaceAll(LoginScreenVoyager(firebaseViewModel))
        }
    }
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(id = R.color.color_blue)),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.home),
            contentDescription = "",
            tint = Color.Unspecified,
            modifier = Modifier.size(60.dp),
        )
        Text(
            text = stringResource(R.string.app_name),
            fontSize = 60.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(8.dp)
        )
    }
}
