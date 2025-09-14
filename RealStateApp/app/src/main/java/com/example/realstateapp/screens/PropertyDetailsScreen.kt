package com.example.realstateapp.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R
import com.example.realstateapp.models.TextAndDrawableModel

object PropertyDetailsScreen : Screen {
    @Composable
    override fun Content() {
        PropertyDetailsScreenContent()
    }
}


@Preview
@Composable
fun PropertyDetailsScreenContent() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 36.dp)
    ) {
        PropertyDetailsTopBar()
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.property_details_image),
                contentDescription = stringResource(R.string.dummy_content_description),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(
                        RoundedCornerShape(
                            topStart = 32.dp, topEnd = 32.dp
                        )
                    )
                    .height(295.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(0.dp)
            ) {
                Spacer(modifier = Modifier.height(260.dp))
                PropertyDetailsDescription()

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

    }

}

@Composable
fun PropertyDetailsDescription() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
            .background(Color.White)
            .padding(horizontal = 18.dp, vertical = 24.dp)
    ) {
        LazyColumn {
            item {
                Text(
                    text = stringResource(R.string.demo_price),
                    color = colorResource(id = R.color.color_blue),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 14.dp)
                )
                Text(
                    text = stringResource(R.string.demo_property_name),
                    color = colorResource(id = R.color.black),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.location),
                        contentDescription = stringResource(R.string.dummy_content_description),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = stringResource(R.string.demo_location),
                        color = colorResource(id = R.color.color_gray),
                        fontSize = 16.sp,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }


                Spacer(modifier = Modifier.padding(end = 10.dp))

                PropertyDetailsSlider()

                PropertyDetailsFeatures()

                Text(
                    text = stringResource(R.string.demo_property_name),
                    color = colorResource(id = R.color.black),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = stringResource(R.string.property_description),
                    color = colorResource(id = R.color.color_gray),
                    fontSize = 16.sp,
                    modifier = Modifier.padding(vertical = 12.dp)
                )


            }
        }

    }
}


@Composable
fun PropertyDetailsFeatures() {
    val bullet = "\u2022"
    val features = listOf(
        "Luxurious Apartment",
        "Completing Q4 2025",
        "One, Two, Three-Bedroom and penthouse",
        "Located Within Great Jackson Street Framework",
        "Ground rent is 0.1% of the purchase",
        "State of the art amenities",
    )
    val paragraphStyle =
        ParagraphStyle(textIndent = TextIndent(restLine = 12.sp), lineHeight = 32.sp)

    Text(
        text = stringResource(id = R.string.features),
        color = colorResource(id = R.color.black),
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    )

    Text(
        buildAnnotatedString {
            features.forEach {
                withStyle(style = paragraphStyle) {
                    append(bullet)
                    append("\t\t")
                    append(it)
                }
            }
        },
        color = colorResource(id = R.color.color_gray),
        fontSize = 16.sp,
        modifier = Modifier.padding(vertical = 12.dp)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertyDetailsTopBar() {
    val navigator = LocalNavigator.currentOrThrow
    val context = LocalContext.current
    // Top App Bar
    TopAppBar(
        modifier = Modifier.padding(horizontal = 18.dp),
        title = { Text(text = "") },
        navigationIcon = {
            IconButton(onClick = {
                navigator.pop()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.arrow_left),
                    contentDescription = stringResource(id = R.string.dummy_content_description),
                )
            }
        },
        actions = {
            IconButton(onClick = {
                Toast.makeText(context, "Saved Successfully", Toast.LENGTH_SHORT).show()
            }) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .border(1.dp, colorResource(R.color.color_light_red), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.heart),
                        contentDescription = stringResource(R.string.dummy_content_description),
                        tint = colorResource(R.color.color_dark_red),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
    )
}


@Composable
fun PropertyDetailsSlider() {
    var list = mutableListOf<TextAndDrawableModel>()
    list.add(
        TextAndDrawableModel(
            stringResource(R.string._3_beds),
            R.drawable.property_details1
        )
    )
    list.add(
        TextAndDrawableModel(
            stringResource(R.string._2_baths),
            R.drawable.property_details2
        )
    )
    list.add(
        TextAndDrawableModel(
            stringResource(R.string._1_garage),
            R.drawable.property_details3
        )
    )
    list.add(
        TextAndDrawableModel(
            stringResource(R.string._3_beds),
            R.drawable.property_details1
        )
    )
    list.add(
        TextAndDrawableModel(
            stringResource(R.string._2_baths),
            R.drawable.property_details2
        )
    )
    list.add(
        TextAndDrawableModel(
            stringResource(R.string._1_garage),
            R.drawable.property_details3
        )
    )

    LazyRow(
        modifier = Modifier
            .padding(vertical = 22.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        items(list) { listItem ->
            Box(
                modifier = Modifier
                    .padding(horizontal = 8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            color = colorResource(id = R.color.color_gray).copy(
                                alpha = .05f
                            )
                        )
                        .padding(16.dp), contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Image(
                            painter = painterResource(id = listItem.image),
                            contentDescription = stringResource(R.string.dummy_content_description),
                            modifier = Modifier
                                .size(64.dp)
                                .padding(4.dp)
                        )
                        Text(
                            text = listItem.text,
                            color = colorResource(id = R.color.black),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
