package com.example.realstateapp.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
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
import com.example.realstateapp.navigation.BottomNavScreen
import com.example.realstateapp.viewmodels.AuthState
import com.example.realstateapp.viewmodels.FirebaseViewModel


class LoginScreenVoyager(private val firebaseViewModel: FirebaseViewModel) : Screen {
    @Composable
    override fun Content() {
        LoginScreen(firebaseViewModel = firebaseViewModel)
    }
}

@Composable
fun LoginScreen(
    firebaseViewModel: FirebaseViewModel,
) {
    val navigator = LocalNavigator.currentOrThrow

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val passwordVisible = remember { mutableStateOf(false) }
    val isEmailFocused = remember { mutableStateOf(false) }
    val isPasswordFocused = remember { mutableStateOf(false) }

    val authState = firebaseViewModel.authState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(authState.value) {
        when (authState.value) {

            is AuthState.LoggedIn -> {
                navigator.replaceAll(BottomNavScreen)// Navigate properly
            }

            is AuthState.Error -> {
                Toast.makeText(
                    context,
                    (authState.value as AuthState.Error).message,
                    Toast.LENGTH_LONG
                ).show()
            }

            else -> {
                Unit
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Auth_Screen_header(
                "Login",
                "Register",
                RegisterScreenVoyager(firebaseViewModel),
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
        }

        Column(
            verticalArrangement = Arrangement.Bottom,
            modifier = Modifier
                .imePadding()
                .weight(1f)
                .padding(vertical = 8.dp)
        ) {
            ConfirmationButton(onClick = { firebaseViewModel.login(email, password) }, "Login")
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




