package com.example.realstateapp.screens

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R

object ProfileScreen : Screen {
    @Composable
    override fun Content() {
        ProfileScreenContent()
    }
}

@Preview
@Composable
fun ProfileScreenContent() {
    val navigator = LocalNavigator.currentOrThrow
    val context = LocalContext.current
    var btnSale = remember { mutableStateOf(true) }
    var btnRent = remember { mutableStateOf(false) }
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
        }, title = stringResource(id = R.string.profile)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.demo_profile_image),
                    contentDescription = stringResource(id = R.string.dummy_content_description),
                    modifier = Modifier
                        .height(158.dp)
                        .clip(CircleShape)
                )

            }
            Text(
                text = stringResource(R.string.amanda_smithson),
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth(),
                fontSize = 36.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stringResource(R.string.agency_name),
                modifier = Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth(),
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.padding(vertical = 10.dp))

            TogglerBtn(btnSale.value, btnRent.value, null, {
                if (btnSale.value == true) {
                    btnSale.value = false
                } else {
                    btnSale.value = true
                    btnRent.value = false
                }
            }, {
                if (btnRent.value == true) {
                    btnRent.value = false
                } else {
                    btnRent.value = true
                    btnSale.value = false
                }
            },
                null
            )

            Spacer(modifier = Modifier.padding(vertical = 5.dp))


            if (btnSale.value) {
                LazyColumn {
                    items(10) {
                        HistoryItem(text = "Sale Agent")
                    }
                }
            } else if (btnRent.value) {
                LazyColumn {
                    items(10) {
                        HistoryItem(text = "Rent Agent")
                    }
                }
            }


        }
    }
}


@SuppressLint("ResourceAsColor")
@Composable
fun HistoryItem(text: String) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.history_demo_image),
            contentDescription = stringResource(id = R.string.dummy_content_description),
            modifier = Modifier
                .height(50.dp)
                .width(50.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.FillBounds
        )
        Column(
            modifier = Modifier
                .padding(start = 6.dp)
                .weight(1f)
                .drawBehind {
                    val strokeWidth = 1f
                    val x = size.width - strokeWidth
                    val y = size.height - strokeWidth
                    drawLine(
                        color = Color(color = R.color.color_gray),
                        start = Offset(0f, y),
                        end = Offset(x, y),
                        strokeWidth = strokeWidth
                    )
                },
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {

            Text(
                text = text,
                color = colorResource(id = R.color.black),
                fontSize = 18.sp,
                modifier = Modifier
                    .padding(bottom = 4.dp, start = 8.dp)
                    .align(Alignment.Start),
                maxLines = 1,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = stringResource(R.string.demo_text),
                color = colorResource(id = R.color.color_gray),
                fontSize = 14.sp,
                modifier = Modifier
                    .padding(bottom = 4.dp, start = 8.dp)
                    .align(Alignment.Start),
            )

        }
    }
}