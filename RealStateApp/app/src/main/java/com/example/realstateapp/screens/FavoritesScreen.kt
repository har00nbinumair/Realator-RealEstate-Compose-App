package com.example.realstateapp.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R

object FavoritesScreen : Screen {
    @Composable
    override fun Content() {
        FavoritesScreenContent()
    }
}

@Composable
fun FavoritesScreenContent() {
    val navigator = LocalNavigator.currentOrThrow
    val context = LocalContext.current
    val rootNavigator = LocalNavigator.currentOrThrow.parent
    Column(
        modifier = Modifier
            .padding(bottom = 42.dp, top = 36.dp)
            .padding(horizontal = 18.dp)
    ) {
        CustomTopAppBar(
            onBackClick = {
                if (navigator.canPop) {
                    navigator.pop()
                }
            },
            onMenuClick = {
                Toast.makeText(context, "Menu clicked", Toast.LENGTH_SHORT).show()
            },
            title = stringResource(id = R.string.saved_properties)
        )

        LazyColumn(
            modifier = Modifier.padding(bottom = 34.dp, top = 12.dp)
        ) {
            item {
                PropertyCard(modifier = Modifier.clickable {
                    rootNavigator?.push(PropertyDetailsScreen)
                })
                PropertyCard(modifier = Modifier.clickable {
                    rootNavigator?.push(PropertyDetailsScreen)
                })
                PropertyCard(modifier = Modifier.clickable {
                    rootNavigator?.push(PropertyDetailsScreen)
                })
                PropertyCard(modifier = Modifier.clickable {
                    rootNavigator?.push(PropertyDetailsScreen)
                })
            }
        }

    }
}


