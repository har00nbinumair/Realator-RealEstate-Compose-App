package com.example.realstateapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R


object SearchScreen : Screen {
    @Composable
    override fun Content() {
       SearchScreenContent()
    }
}

@Composable
fun SearchScreenContent(){
    val navigator = LocalNavigator.currentOrThrow
    var showFilter by remember { mutableStateOf(false) }
    val rootNavigator = LocalNavigator.currentOrThrow.parent
    Column(
        modifier = Modifier
            .padding(bottom = 42.dp, top = 36.dp)
            .padding(horizontal = 18.dp)
    ) {
        SearchBar { showFilter = true }
        Text(
            text = stringResource(R.string.features),
            modifier = Modifier.padding(vertical = 12.dp),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        LazyRow {
            item {
                PropertyFeatures()
                PropertyFeatures()
                PropertyFeatures()
                PropertyFeatures()
                PropertyFeatures()
                PropertyFeatures()
            }
        }

        Text(
            text = stringResource(R.string.in_your_area),
            modifier = Modifier.padding(top = 12.dp),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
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

    if (showFilter) {
        FilterBottomSheet(onDismiss = { showFilter = false })
    }
}

