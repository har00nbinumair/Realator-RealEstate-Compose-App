package com.example.realstateapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R

// Login / Register Custom Text Fields

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isFocused: MutableState<Boolean>,
    onFocusChanged: (Boolean) -> Unit,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(
                width = 1.dp,
                color = if (isFocused.value) colorResource(id = R.color.color_blue) else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .onFocusChanged { onFocusChanged(it.isFocused) },
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            unfocusedContainerColor = Color.White,
            cursorColor = colorResource(R.color.color_blue)
        ),
        visualTransformation = visualTransformation,
        trailingIcon = trailingIcon
    )
}

// Confirm Button

@Composable
fun ConfirmationButton(onClick: () -> Unit, authenticate_button_text: String) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorResource(id = R.color.color_blue)
        )
    ) {
        Text(text = authenticate_button_text)
    }
}

// Login / Register Header

@Composable
fun Auth_Screen_header(
    current_page: String,
    move_to_page: String,
    screen: Screen,
) {
    val controller = LocalSoftwareKeyboardController.current
    val navigator = LocalNavigator.currentOrThrow
    Row(
        modifier = Modifier
            .padding(top = 36.dp, bottom = 16.dp)
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween // This will space out the items across the row
    ) {

        Icon(imageVector = ImageVector.vectorResource(R.drawable.filter),
            contentDescription = "",
            tint = Color.Unspecified,
            modifier = Modifier
                .size(60.dp)
                .clickable {
                    controller?.hide()
                })

        Text(
            text = current_page,
            modifier = Modifier,
            fontSize = 24.sp,
            style = TextStyle(fontWeight = FontWeight.Bold)
        )

        Text(
            text = move_to_page,
            modifier = Modifier
                .padding(end = 8.dp)
                .clickable {
                    navigator.push(screen)
                },
            fontSize = 16.sp,
            color = colorResource(R.color.color_blue),
            style = TextStyle(fontWeight = FontWeight.Bold)
        )
    }
}


// Search Input

@Composable
fun SearchInput(text: String, modifier: Modifier, ontextChange: (String) -> Unit) {
    var text = text
    TextField(
        value = text,
        onValueChange = ontextChange,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier,
        leadingIcon = {
            Image(
                painter = painterResource(id = R.drawable.search),
                contentDescription = stringResource(R.string.dummy_content_description),
                modifier = Modifier
                    .size(24.dp)
                    .padding(2.dp)
            )
        },
        placeholder = {
            Text(
                text = stringResource(R.string.search_by_zip_code),
                color = Color.Unspecified,
                fontSize = 14.sp,
                modifier = Modifier.padding(start = 2.dp)
            )
        },
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            unfocusedContainerColor = Color.Unspecified,
            cursorColor = colorResource(R.color.color_blue)
        ),
    )
}

// Bottom Sheet Selectable Button

@Composable
fun SelectableButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) colorResource(id = R.color.color_green) else Color.Transparent
        ),
        border = BorderStroke(1.dp, if (isSelected) Color.Transparent else Color.Black),
        modifier = Modifier.padding(end = 8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = text, color = if (isSelected) Color.White else Color.Black
        )
    }
}

// Price Range Slider

@Composable
fun PriceRangeSlider(
    range: ClosedFloatingPointRange<Float>,
    onRangeChanged: (ClosedFloatingPointRange<Float>) -> Unit,
) {
    var sliderPosition by remember { mutableStateOf(range) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Price Range: ${sliderPosition.start.toInt()} - ${sliderPosition.endInclusive.toInt()}",
            fontWeight = FontWeight.Bold
        )

        RangeSlider(
            value = sliderPosition,
            onValueChange = { newRange ->
                sliderPosition = newRange
                onRangeChanged(newRange)
            },
            valueRange = 0f..800000f, // Adjust as needed
            colors = SliderDefaults.colors(
                thumbColor = colorResource(id = R.color.color_green),
                activeTrackColor = colorResource(id = R.color.color_green)
            )
        )
    }
}


// Property Card

@Composable
fun PropertyCard(modifier: Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(8.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.property_image),
                contentDescription = stringResource(R.string.dummy_content_description),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(24.dp))
            )
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 12.dp),
            ) {
                Column {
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
                            modifier = Modifier
                                .size(16.dp)
                        )
                        Text(
                            text = stringResource(R.string.demo_location),
                            color = colorResource(id = R.color.color_gray),
                            fontSize = 16.sp,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                    Text(
                        text = stringResource(R.string.demo_price),
                        color = colorResource(id = R.color.color_blue),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 14.dp)
                    )

                }
                Box(
                    modifier = Modifier
                        .size(36.dp) // Ensure a fixed size for proper centering
                        .clip(CircleShape)
                        .border(
                            1.dp,
                            colorResource(R.color.color_light_red),
                            CircleShape
                        ), // Apply border to the entire shape
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.heart),
                        contentDescription = stringResource(R.string.dummy_content_description),
                        tint = colorResource(R.color.color_dark_red),
                        modifier = Modifier.size(24.dp) // Keep the icon centered
                    )
                }
            }
        }
    }
}

// Search Bar With Filter Button

@Composable
fun SearchBar(onFilterClick: () -> Unit) {
    var text by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .padding(vertical = 12.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        SearchInput(text, Modifier.weight(1f), ontextChange = {
            text = it
        })
        Spacer(modifier = Modifier.padding(horizontal = 8.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .background(color = colorResource(id = R.color.color_gray))
                .padding(6.dp)
                .clickable { onFilterClick() }, // Open bottom sheet on click
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.filter_search),
                contentDescription = stringResource(R.string.dummy_content_description),
                colorFilter = ColorFilter.tint(Color.White)
            )
        }
    }
}


// Property Features

@Composable
fun PropertyFeatures() {
    Box(
        modifier = Modifier
            .padding(vertical = 12.dp)
            .padding(end = 12.dp)
            .height(200.dp)
            .width(268.dp),
        contentAlignment = Alignment.BottomStart
    ) {
        Image(
            painter = painterResource(id = R.drawable.property_feature_demo_image),
            contentDescription = stringResource(id = R.string.dummy_content_description),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 18.dp, bottomEnd = 18.dp))
                .background(colorResource(id = R.color.black).copy(alpha = 0.6f))
                .padding(12.dp),
        ) {
            Column {
                Text(
                    text = stringResource(R.string.demo_property_name),
                    fontSize = 18.sp,
                    color = colorResource(id = R.color.white),
                    fontWeight = FontWeight.Bold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.location),
                        contentDescription = null,
                        tint = colorResource(id = R.color.white),
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = stringResource(R.string.demo_location),
                        color = colorResource(id = R.color.white),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun Heading(heading: String, modifier: Modifier){
    Text(
        text = heading,
        modifier = modifier.padding(vertical = 16.dp),
        color = colorResource(id = R.color.color_gray),
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun TogglerBtn(text: String, btn: Boolean, onBtnClick: () -> Unit = {}, modifier: Modifier) {
    Button(
        onClick = {
            onBtnClick()
        },
        modifier = modifier
            .background(Color.Unspecified)
            .padding(start = 5.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (btn) colorResource(id = R.color.color_light_blue) else Color.Transparent,
            contentColor = if (btn) colorResource(id = R.color.color_blue) else colorResource(
                id = R.color.color_gray
            )
        )
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

    }
}

@Composable
fun TogglerBtn(
    btn_1: Boolean,
    btn_2: Boolean,
    btn_3: Boolean? = null,
    onBtn1Click: () -> Unit = {},
    onBtn2Click: () -> Unit = {},
    onBtn3Click: (() -> Unit)? = null,
) {
    var btn_1 = btn_1
    var btn_2 = btn_2
    var btn_3: Boolean? = btn_3

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(100))
            .background(Color.White),
        elevation = CardDefaults.cardElevation(8.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(100))
                .background(Color.White)
        ) {
            TogglerBtn("Recent", btn_1, onBtn1Click, Modifier.weight(1f))
            TogglerBtn("Old", btn_2, onBtn2Click, Modifier.weight(1f))
            if (btn_3 != null && onBtn3Click != null) {
                TogglerBtn("Marked", btn_3, onBtn3Click, Modifier.weight(1f))
            }
        }
    }
}






