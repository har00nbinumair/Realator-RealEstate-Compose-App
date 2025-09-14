package com.example.realstateapp.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R

object HomeScreen : Screen {
    @Composable
    override fun Content() {
        HomeScreenContent()
    }

}

@Composable
fun HomeScreenContent() {
    val navigator = LocalNavigator.currentOrThrow
    var showFilter by remember { mutableStateOf(false) }
    val rootNavigator = LocalNavigator.currentOrThrow.parent

    Column(
        modifier = Modifier
            .padding(bottom = 42.dp, top = 36.dp)
            .padding(horizontal = 18.dp)
    ) {
        ProfileInformation()
        SearchBar { showFilter = true }
        Categories()
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
        ) {
            Text(
                text = stringResource(R.string.all_properties),
                color = Color.Black,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = stringResource(R.string.view_all),
                color = Color.Black,
                fontSize = 16.sp,
            )
        }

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

// Profile Information Composable

@Composable
fun ProfileInformation() {
    val rootNavigator = LocalNavigator.currentOrThrow.parent
    Row(
        modifier = Modifier
            .padding(vertical = 12.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 6.dp),
        ) {
            Text(
                text = stringResource(R.string.hello),
                color = Color.Black,
                fontSize = 20.sp,
                modifier = Modifier.padding(bottom = 2.dp)
            )
            Text(
                text = stringResource(R.string.amanda_smithson),
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 26.sp
            )

        }
        Box(
            Modifier.size(56.dp)
                .clickable {
                    rootNavigator!!.push(ProfileScreen)
                }
        ) {
            Image(
                modifier = Modifier
                    .clip(CircleShape)
                    .border(1.dp, color = colorResource(id = R.color.black), CircleShape),
                painter = painterResource(id = R.drawable.demo_profile_image),
                contentDescription = stringResource(R.string.dummy_content_description),
            )
        }
    }
}

// Categories Composable

@Composable
fun Categories() {
    val context = LocalContext.current
    val list = listOf(
        R.drawable.category_1,
        R.drawable.category_2,
        R.drawable.category_3,
        R.drawable.category_4,
        R.drawable.category_1,
        R.drawable.category_2,
        R.drawable.category_3,
        R.drawable.category_4
    )

    LazyRow(
        modifier = Modifier
            .padding(vertical = 12.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        items(list) { listItem ->
            Box(
                modifier = Modifier.clickable {
                    Toast.makeText(context, "Category clicked", Toast.LENGTH_SHORT).show()
                }
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(color = colorResource(id = R.color.color_light_blue))
                        .padding(6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = listItem),
                        contentDescription = stringResource(R.string.dummy_content_description),
                        modifier = Modifier
                            .size(64.dp)
                            .padding(4.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.padding(end = 10.dp))
        }

    }
}

