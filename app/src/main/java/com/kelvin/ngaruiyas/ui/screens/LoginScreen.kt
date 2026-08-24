package com.kelvin.ngaruiyas.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.data.AuthRepository
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary
import com.navigation.Routes
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navController: NavController
) {

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    val repository = remember {
        AuthRepository()
    }

    val scope = rememberCoroutineScope()

    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NgaruiyasIvory),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // =================================================
            // BRAND
            // =================================================

            Text(
                text = "NGA'RUIYA'S",
                color = NgaruiyasGreen,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = "PROPERTY SOLUTIONS",
                color = NgaruiyasGold,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(
                modifier = Modifier.height(35.dp)
            )

            // =================================================
            // TITLE
            // =================================================

            Text(
                text = "Welcome back",
                color = NgaruiyasText,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(7.dp)
            )

            Text(
                text = "Sign in to continue your property journey.",
                color = NgaruiyasTextSecondary,
                fontSize = 12.sp
            )

            Spacer(
                modifier = Modifier.height(28.dp)
            )

            // =================================================
            // EMAIL
            // =================================================

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading,
                singleLine = true,

                label = {
                    Text("Email")
                },

                placeholder = {
                    Text("Enter your email")
                },

                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Email,
                        contentDescription = "Email"
                    )
                },

                shape = RoundedCornerShape(16.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = NgaruiyasGreen,
                    unfocusedBorderColor =
                        Color.Black.copy(alpha = 0.15f),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            // =================================================
            // PASSWORD
            // =================================================

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading,
                singleLine = true,

                label = {
                    Text("Password")
                },

                placeholder = {
                    Text("Enter your password")
                },

                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Lock,
                        contentDescription = "Password"
                    )
                },

                trailingIcon = {

                    IconButton(
                        onClick = {
                            passwordVisible =
                                !passwordVisible
                        }
                    ) {

                        Icon(
                            imageVector =
                                if (passwordVisible)
                                    Icons.Outlined.VisibilityOff
                                else
                                    Icons.Outlined.Visibility,

                            contentDescription =
                                if (passwordVisible)
                                    "Hide password"
                                else
                                    "Show password"
                        )
                    }
                },

                visualTransformation =
                    if (passwordVisible)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),

                shape = RoundedCornerShape(16.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = NgaruiyasGreen,
                    unfocusedBorderColor =
                        Color.Black.copy(alpha = 0.15f),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            // =================================================
            // FIREBASE ERROR
            // =================================================

            if (errorMessage.isNotEmpty()) {

                Text(
                    text = errorMessage,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),

                    color = Color(0xFFD32F2F),

                    fontSize = 11.sp,

                    lineHeight = 16.sp
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )
            }

            // =================================================
            // SIGN IN
            // =================================================

            Button(

                onClick = {

                    val cleanEmail =
                        email.trim()

                    if (cleanEmail.isEmpty()) {

                        errorMessage =
                            "Enter your email."

                        return@Button
                    }

                    if (password.isEmpty()) {

                        errorMessage =
                            "Enter your password."

                        return@Button
                    }

                    // -----------------------------------------
                    // START FIREBASE LOGIN
                    // -----------------------------------------

                    isLoading = true
                    errorMessage = ""

                    scope.launch {
                        val result = repository.loginUser(
                            cleanEmail,
                            password
                        )

                        isLoading = false

                        result.onSuccess {
                            // =================================
                            // LOGIN SUCCESS
                            // =================================
                            navController.navigate(
                                Routes.Home.route
                            ) {
                                popUpTo(
                                    Routes.Login.route
                                ) {
                                    inclusive = true
                                }
                                launchSingleTop = true
                            }
                        }.onFailure { exception ->
                            // =================================
                            // LOGIN FAILED
                            // =================================
                            errorMessage = exception.localizedMessage
                                ?: "Firebase authentication failed."
                        }
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),

                enabled = !isLoading,

                shape = RoundedCornerShape(16.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = NgaruiyasGreen,
                    contentColor = Color.White
                )
            ) {

                if (isLoading) {

                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = NgaruiyasGold,
                        strokeWidth = 2.dp
                    )

                } else {

                    Text(
                        text = "SIGN IN",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            // =================================================
            // REGISTER
            // =================================================

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Don't have an account?",
                    color = NgaruiyasTextSecondary,
                    fontSize = 11.sp
                )

                Text(
                    text = " Create one",
                    color = NgaruiyasGreen,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,

                    modifier = Modifier.clickable {

                        navController.navigate(
                            Routes.Register.route
                        )
                    }
                )
            }
        }
    }
}