package com.example.realstateapp.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.Navigator
import com.example.realstateapp.R
import com.example.realstateapp.screens.ChatScreen
import com.example.realstateapp.screens.FavoritesScreen
import com.example.realstateapp.screens.HomeScreen
import com.example.realstateapp.screens.SearchScreen
import com.example.realstateapp.screens.SettingsScreen

@Composable
fun BottomNavigationBar(navigator: Navigator) {
    val items = listOf(
        BottomNavItem("Home", R.drawable.home, HomeScreen),
        BottomNavItem("Search", R.drawable.bottom_search, SearchScreen),
        BottomNavItem("Favorites", R.drawable.heart, FavoritesScreen),
        BottomNavItem("Chat", R.drawable.chat, ChatScreen),
        BottomNavItem("Settings", R.drawable.setting, SettingsScreen)
    )

    NavigationBar(
        modifier = Modifier.clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
    ) {
        val currentScreen = navigator.lastItem

        items.forEach { item ->
            NavigationBarItem(
                selected = currentScreen == item.screen,
                onClick = {
                    if (navigator.lastItem != item.screen) {
                        navigator.push(item.screen)
                    }
                },
                icon = {
                    Image(
                        painter = painterResource(id = item.icon),
                        contentDescription = item.label,
                        modifier = Modifier.size(24.dp),
                        colorFilter = if (currentScreen == item.screen)
                            ColorFilter.tint(colorResource(id = R.color.nav_selected))
                        else
                            ColorFilter.tint(colorResource(id = R.color.nav_unselected))
                    )
                }
            )
        }
    }
}
