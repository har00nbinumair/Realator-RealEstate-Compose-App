package com.example.realstateapp.screens

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R

object ChatScreen : Screen {
    @Composable
    override fun Content() {
        ChatScreenContent()
    }
}

@Composable
fun ChatScreenContent() {
    val navigator = LocalNavigator.currentOrThrow
    val context = LocalContext.current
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
            title = stringResource(R.string.messages)
        )

        LazyColumn(
            modifier = Modifier
                .padding(bottom = 42.dp, top = 16.dp)
        ) {
            items(15) {
                ChatItem()
            }
        }

    }
}

@SuppressLint("ResourceAsColor")
@Composable
fun ChatItem() {
    Column(
        modifier = Modifier
            .padding(bottom = 12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(67.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.chats_demo_image),
                contentDescription = stringResource(id = R.string.dummy_content_description),
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .align(Alignment.CenterVertically)
            )
            Column(
                modifier = Modifier
                    .padding(start = 6.dp)
                    .fillMaxHeight()
                    .weight(1f)
                    .drawBehind {
                        val strokeWidth = 1f
                        val x = size.width - strokeWidth
                        val y = size.height - strokeWidth
                        drawLine(
                            color = Color(color = R.color.bottom_line_color),
                            start = Offset(0f, y),
                            end = Offset(x, y),
                            strokeWidth = strokeWidth
                        )
                    },
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {

                Text(
                    text = stringResource(R.string.agent_name),
                    color = colorResource(id = R.color.black),
                    fontSize = 18.sp,
                    modifier = Modifier
                        .padding(bottom = 4.dp, start = 8.dp)
                        .align(Alignment.Start),
                    maxLines = 1,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "2 Bedrooms House on Sale 2 Bedrooms House on Sale 2 Bedrooms House on Sale",
                    color = colorResource(id = R.color.color_gray),
                    fontSize = 14.sp,
                    modifier = Modifier
                        .padding(bottom = 4.dp, start = 8.dp)
                        .align(Alignment.Start),
                    maxLines = 1
                )

            }

        }
    }
}

