package com.example.realstateapp.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.example.realstateapp.models.TextAndDrawableModel
import com.example.realstateapp.viewmodels.FirebaseViewModel

object SettingsScreen : Screen {
    @Composable
    override fun Content() {
        SettingsScreenContent()
    }
}

@Composable
fun SettingsScreenContent() {
    val navigator = LocalNavigator.currentOrThrow
    val context = LocalContext.current
    val rootNavigator = LocalNavigator.currentOrThrow.parent
    val firebaseViewModel = FirebaseViewModel()

    val informationItems = mutableListOf<TextAndDrawableModel>()
    informationItems.add(TextAndDrawableModel(stringResource(R.string.version), R.drawable.version))
    informationItems.add(TextAndDrawableModel(stringResource(R.string.terms_of_service), R.drawable.terms))
    informationItems.add(TextAndDrawableModel(stringResource(R.string.privacy), R.drawable.privacy))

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
            title = stringResource(R.string.settings)
        )

        Heading("My Account", Modifier)

        SettingsScreenItem("Profile", R.drawable.user) {
            rootNavigator!!.push(ProfileScreen)
        }
        SettingsScreenItem("Address Book", R.drawable.book) {
            Toast.makeText(context, "Address Book clicked", Toast.LENGTH_SHORT).show()
        }
        SettingsScreenItem("Payment Information", R.drawable.card) {
            Toast.makeText(context, "Payment Information clicked", Toast.LENGTH_SHORT).show()
        }
        SettingsScreenItem("Payout Information", R.drawable.payout) {
            Toast.makeText(context, "Payout Information clicked", Toast.LENGTH_SHORT).show()
        }
        SettingsScreenItem("Notifications", R.drawable.bell) {
            rootNavigator!!.push(NotificationScreen)
        }

        Heading("Information", Modifier)

        informationItems.forEach { item ->
            SettingsScreenItem(
                text = item.text, drawable = item.image,
                onItemClick = {
                    Toast.makeText(context, item.text + " clicked", Toast.LENGTH_SHORT).show()
                },
            )
        }

        Text(
            text = stringResource(R.string.sign_out),
            modifier = Modifier
                .padding(vertical = 16.dp)
                .clickable {
                    firebaseViewModel.logout()
                    rootNavigator!!.replaceAll(LoginScreenVoyager(firebaseViewModel))
                },
            color = colorResource(id = R.color.color_blue),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun SettingsScreenItem(text: String, drawable: Int, onItemClick: () -> Unit) {
    Row(
        modifier = Modifier
            .clickable {
                onItemClick()
            }
            .padding(vertical = 16.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            color = colorResource(id = R.color.black),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Icon(
            painter = painterResource(id = drawable),
            contentDescription = stringResource(id = R.string.dummy_content_description),
            tint = colorResource(id = R.color.black)

        )

    }
}