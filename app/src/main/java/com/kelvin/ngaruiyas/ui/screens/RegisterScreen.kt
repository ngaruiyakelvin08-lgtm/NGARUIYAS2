package com.kelvin.ngaruiyas.ui.screens

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import model.UserProfile
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary
import com.navigation.Routes

@Composable
fun RegisterScreen(
    navController: NavController
) {

    // =====================================================
    // STATE
    // =====================================================

    var fullName by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var confirmPassword by remember {
        mutableStateOf("")
    }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    var confirmPasswordVisible by remember {
        mutableStateOf(false)
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    // =====================================================
    // FIREBASE
    // =====================================================

    val auth = remember {
        FirebaseAuth.getInstance()
    }

    val firestore = remember {
        FirebaseFirestore.getInstance()
    }

    // =====================================================
    // SCREEN
    // =====================================================

    Scaffold(
        containerColor = NgaruiyasIvory,

        topBar = {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NgaruiyasIvory)
                    .padding(
                        horizontal = 10.dp,
                        vertical = 8.dp
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {
                        navController.popBackStack()
                    },
                    enabled = !isLoading
                ) {

                    Icon(
                        imageVector =
                            Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Back",
                        tint = NgaruiyasGreen
                    )
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "NGA'RUIYA'S",
                        color = NgaruiyasGreen,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.3.sp
                    )

                    Text(
                        text = "Create your account",
                        color = NgaruiyasTextSecondary,
                        fontSize = 10.sp
                    )
                }
            }
        }

    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(NgaruiyasIvory)
                .padding(innerPadding)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 24.dp,
                        vertical = 15.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                // =================================================
                // HEADER
                // =================================================

                Text(
                    text = "JOIN NGA'RUIYA'S",
                    color = NgaruiyasGold,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = "Start your property journey.",
                    color = NgaruiyasText,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(7.dp)
                )

                Text(
                    text = "Create an account to explore property, land and future investment opportunities.",
                    color = NgaruiyasTextSecondary,
                    fontSize = 11.sp,
                    lineHeight = 17.sp
                )

                Spacer(
                    modifier = Modifier.height(25.dp)
                )

                // =================================================
                // FULL NAME
                // =================================================

                OutlinedTextField(
                    value = fullName,
                    onValueChange = {
                        fullName = it
                        errorMessage = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isLoading,
                    singleLine = true,
                    label = {
                        Text("Full name")
                    },
                    placeholder = {
                        Text("Enter your full name")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = "Full name"
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NgaruiyasGreen,
                        unfocusedBorderColor =
                            Color.Black.copy(alpha = 0.12f),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                Spacer(
                    modifier = Modifier.height(13.dp)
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
                            Color.Black.copy(alpha = 0.12f),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                Spacer(
                    modifier = Modifier.height(13.dp)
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
                        Text("Create a password")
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
                            Color.Black.copy(alpha = 0.12f),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                Spacer(
                    modifier = Modifier.height(13.dp)
                )

                // =================================================
                // CONFIRM PASSWORD
                // =================================================

                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = {
                        confirmPassword = it
                        errorMessage = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isLoading,
                    singleLine = true,
                    label = {
                        Text("Confirm password")
                    },
                    placeholder = {
                        Text("Repeat your password")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = "Confirm password"
                        )
                    },
                    trailingIcon = {

                        IconButton(
                            onClick = {
                                confirmPasswordVisible =
                                    !confirmPasswordVisible
                            }
                        ) {

                            Icon(
                                imageVector =
                                    if (confirmPasswordVisible)
                                        Icons.Outlined.VisibilityOff
                                    else
                                        Icons.Outlined.Visibility,

                                contentDescription =
                                    if (confirmPasswordVisible)
                                        "Hide password"
                                    else
                                        "Show password"
                            )
                        }
                    },
                    visualTransformation =
                        if (confirmPasswordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NgaruiyasGreen,
                        unfocusedBorderColor =
                            Color.Black.copy(alpha = 0.12f),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                // =================================================
                // ERROR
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
                // CREATE ACCOUNT
                // =================================================

                Button(
                    onClick = {

                        val cleanName = fullName.trim()
                        val cleanEmail = email.trim()

                        when {

                            cleanName.isEmpty() -> {
                                errorMessage =
                                    "Please enter your full name."
                            }

                            cleanEmail.isEmpty() -> {
                                errorMessage =
                                    "Please enter your email."
                            }

                            !Patterns.EMAIL_ADDRESS
                                .matcher(cleanEmail)
                                .matches() -> {
                                errorMessage =
                                    "Please enter a valid email address."
                            }

                            password.length < 6 -> {
                                errorMessage =
                                    "Password must contain at least 6 characters."
                            }

                            password != confirmPassword -> {
                                errorMessage =
                                    "Passwords do not match."
                            }

                            else -> {

                                isLoading = true
                                errorMessage = ""

                                // ==========================================
                                // CREATE FIREBASE AUTH ACCOUNT
                                // ==========================================

                                auth.createUserWithEmailAndPassword(
                                    cleanEmail,
                                    password
                                )
                                    .addOnCompleteListener { task ->

                                        if (!task.isSuccessful) {

                                            isLoading = false

                                            errorMessage =
                                                task.exception
                                                    ?.localizedMessage
                                                    ?: "Unable to create account."

                                            return@addOnCompleteListener
                                        }

                                        // ======================================
                                        // GET FIREBASE USER
                                        // ======================================

                                        val firebaseUser =
                                            auth.currentUser

                                        if (firebaseUser == null) {

                                            isLoading = false

                                            errorMessage =
                                                "Account created, but user information could not be loaded."

                                            return@addOnCompleteListener
                                        }

                                        // ======================================
                                        // CREATE FIRESTORE PROFILE
                                        // ======================================

                                        val profile =
                                            UserProfile(
                                                uid = firebaseUser.uid,
                                                name = cleanName,
                                                email = firebaseUser.email
                                                    ?: cleanEmail,
                                                phone = "",
                                                role = "buyer",
                                                profileImage = "",
                                                createdAt =
                                                    System.currentTimeMillis()
                                            )

                                        firestore
                                            .collection("users")
                                            .document(firebaseUser.uid)
                                            .set(profile)
                                            .addOnSuccessListener {

                                                isLoading = false

                                                // ==================================
                                                // EVERYTHING SUCCESSFUL
                                                // ==================================

                                                navController.navigate(
                                                    Routes.Home.route
                                                ) {

                                                    popUpTo(
                                                        Routes.Register.route
                                                    ) {
                                                        inclusive = true
                                                    }

                                                    launchSingleTop = true
                                                }
                                            }
                                            .addOnFailureListener { exception ->

                                                isLoading = false

                                                errorMessage =
                                                    "Account created, but profile setup failed: " +
                                                            (exception.localizedMessage
                                                                ?: "Unknown error")
                                            }
                                    }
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
                            text = "CREATE ACCOUNT",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.8.sp
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                // =================================================
                // LOGIN
                // =================================================

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Already have an account?",
                        color = NgaruiyasTextSecondary,
                        fontSize = 11.sp
                    )

                    Text(
                        text = "  Sign in",
                        color = NgaruiyasGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable {

                            navController.navigate(
                                Routes.Login.route
                            ) {

                                popUpTo(
                                    Routes.Register.route
                                ) {
                                    inclusive = true
                                }
                            }
                        }
                    )
                }

                Spacer(
                    modifier = Modifier.height(15.dp)
                )

                Text(
                    text = "Your account is securely managed through Firebase Authentication.",
                    color = NgaruiyasTextSecondary,
                    fontSize = 9.sp,
                    lineHeight = 14.sp
                )
            }
        }
    }
}