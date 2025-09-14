package com.example.realstateapp.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R

object NotificationScreen : Screen {
    @Composable
    override fun Content() {
        NotificationScreenContent()
    }
}

@Composable
fun NotificationScreenContent() {
    val navigator = LocalNavigator.currentOrThrow
    val context = LocalContext.current
    var btnRecent = remember { mutableStateOf(true) }
    var btnOld = remember { mutableStateOf(false) }
    var btnMarked = remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 36.dp)
            .padding(horizontal = 18.dp)
    ) {
        CustomTopAppBar(onBackClick = {
            if (navigator.canPop) {
                navigator.pop()
            }
        }, onMenuClick = {
            Toast.makeText(context, "Menu clicked", Toast.LENGTH_SHORT).show()
        }, title = stringResource(id = R.string.notifications)
        )
        Spacer(modifier = Modifier.padding(vertical = 10.dp))


        TogglerBtn(btnRecent.value, btnOld.value, btnMarked.value,
            {
                if (btnRecent.value != true) {
                    btnRecent.value = true
                    btnOld.value = false
                    btnMarked.value = false

                }
            },
            {
                if (btnOld.value != true) {
                    btnOld.value = true
                    btnRecent.value = false
                    btnMarked.value = false
                }
            }, {
                if (btnMarked.value != true) {
                    btnMarked.value = true
                    btnRecent.value = false
                    btnOld.value = false
                }
            })
        Spacer(modifier = Modifier.padding(vertical = 10.dp))

        if (btnRecent.value) {
            LazyColumn {
                items(10) {
                    NotificationItem(
                        title = stringResource(R.string.offer),
                        text = stringResource(R.string.claim_your_50_off),
                        image = R.drawable.discount
                    )
                    Spacer(modifier = Modifier.padding(vertical = 10.dp))
                }
            }
        } else if (btnOld.value) {
            LazyColumn {
                items(10) {
                    NotificationItem(
                        title = stringResource(id = R.string.seller),
                        text = stringResource(id = R.string.there_is_a_new_proposal),
                        image = R.drawable.call
                    )
                    Spacer(modifier = Modifier.padding(vertical = 10.dp))
                }
            }
        } else if (btnMarked.value) {
            LazyColumn {
                items(10) {
                    NotificationItem(
                        title = stringResource(R.string.company),
                        text = stringResource(id = R.string.there_is_a_new_proposal),
                        image = R.drawable.profile
                    )
                    Spacer(modifier = Modifier.padding(vertical = 10.dp))
                }
            }
        }


    }
}

@Composable
fun NotificationItem(title: String, text: String, image: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp)),
        elevation = CardDefaults.cardElevation(32.dp),
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .height(75.dp)
                    .width(75.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(color = colorResource(id = R.color.color_light_blue)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = image),
                    contentDescription = stringResource(R.string.dummy_content_description),
                    modifier = Modifier
                        .width(34.dp)
                        .height(34.dp) // Change This Description
                )
            }
            Column(
                modifier = Modifier.padding(start = 12.dp, top = 6.dp, end = 6.dp)
            ) {
                Text(
                    text = title,
                    modifier = Modifier.padding(bottom = 4.dp),
                    color = colorResource(id = R.color.color_gray)
                )
                Text(text = text, fontWeight = FontWeight.Bold)
            }
        }
    }
}

