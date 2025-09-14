package com.example.realstateapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.realstateapp.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheet(
    onDismiss: () -> Unit,
) {
    var text by remember { mutableStateOf("") }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val propertyTypes = listOf("Apartment", "House", "Land")
    val selectedType = remember { mutableStateOf<String?>(null) }

    val bedRooms = listOf("No Min", "Studio", "1 Bedroom")
    val selectedBedRoom = remember { mutableStateOf<String?>(null) }

    ModalBottomSheet(
        onDismissRequest = onDismiss, sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {


            SearchInput(text = text, modifier = Modifier.fillMaxWidth(), ontextChange = {
                text = it
            })

            Spacer(modifier = Modifier.height(16.dp))

            // Property Types Section
            Text(
                text = stringResource(R.string.property_types),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp),
                fontSize = 22.sp
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(propertyTypes) { type ->
                    SelectableButton(text = type,
                        isSelected = selectedType.value == type,
                        onClick = {
                            selectedType.value = if (selectedType.value == type) null else type
                        })
                }
            }

            Text(
                text = stringResource(R.string.bed_rooms),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp),
                fontSize = 22.sp
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(bedRooms) { type ->
                    SelectableButton(text = type,
                        isSelected = selectedBedRoom.value == type,
                        onClick = {
                            selectedBedRoom.value =
                                if (selectedBedRoom.value == type) null else type
                        })
                }
            }



            Spacer(modifier = Modifier.height(16.dp))

            // Property Price Range
            Text(
                text = stringResource(R.string.property_price),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp),
                fontSize = 22.sp
            )
            PriceRangeSlider(range = 200000f..600000f) { newRange ->

            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Search Button
        ConfirmationButton(
            onClick = {}, authenticate_button_text = stringResource(R.string.search)
        )
        Text(
            text = stringResource(R.string.reset),
            color = colorResource(id = R.color.color_blue),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 8.dp)
                .clickable {
                    selectedType.value = null
                    selectedBedRoom.value = null
                    text = ""
                },
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )

    }
}