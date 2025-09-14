package com.example.realstateapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.realstateapp.R
import com.example.realstateapp.viewmodels.FirebaseViewModel

class RegisterScreenVoyager(private val firebaseViewModel: FirebaseViewModel) : Screen {
    @Composable
    override fun Content() {
        RegisterScreenContent(firebaseViewModel = firebaseViewModel)
    }
}

@Composable
fun RegisterScreenContent(
    firebaseViewModel: FirebaseViewModel,
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val passwordVisible = remember { mutableStateOf(false) }
    val isNameFocused = remember { mutableStateOf(false) }
    val isEmailFocused = remember { mutableStateOf(false) }
    val isPasswordFocused = remember { mutableStateOf(false) }
    val isTermsChecked = remember { mutableStateOf(false) }


    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Auth_Screen_header(
                 "Register",
                "Login",
                LoginScreenVoyager(firebaseViewModel),
            )
            CustomTextField(
                value = name,
                onValueChange = { name = it },
                label = "Name",
                isFocused = isNameFocused,
                onFocusChanged = { isNameFocused.value = it }
            )
            CustomTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email",
                isFocused = isEmailFocused,
                onFocusChanged = { isEmailFocused.value = it }
            )
            CustomTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                isFocused = isPasswordFocused,
                onFocusChanged = { isPasswordFocused.value = it },
                visualTransformation = if (passwordVisible.value) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    Text(
                        text = if (passwordVisible.value) "Hide" else "Show",
                        color = colorResource(id = R.color.color_blue),
                        modifier = Modifier.clickable {
                            passwordVisible.value = !passwordVisible.value
                        }
                    )
                }
            )
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(8.dp)
            ) {
                Checkbox(
                    checked = isTermsChecked.value,
                    onCheckedChange = {
                        isTermsChecked.value = it
                    }
                )
                Text(
                    text = stringResource(R.string.terms_conditions),
                    color = colorResource(id = R.color.color_blue),
                    fontSize = 18.sp,
                    modifier = Modifier
                        .padding(vertical = 12.dp),
                )
            }
            Column(
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier
                    .imePadding()
                    .weight(1f)
                    .padding(vertical = 8.dp)
            ) {
                ConfirmationButton(
                    onClick = { firebaseViewModel.signUp(email, password) },
                    "Register"
                )
                Text(
                    text = stringResource(R.string.forgot_password),
                    color = colorResource(id = R.color.color_blue),
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(vertical = 8.dp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold

                )
            }
        }
    }
}