package com.example.jetcompose

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.jetcompose.ui.theme.JetComposeTheme


@Composable
fun LoginScreen(navController: NavController) {

        // State variable to hold the email value, initialized with an empty string
        var email  by remember {
                mutableStateOf("")
        }

        // State variable to hold the password value, initialized with an empty string
        var password  by remember {
                mutableStateOf("")
        }

        // Column layout that centers content both horizontally and vertically
        Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
        ) {

                // Logo image at the top, resized to 300dp
                Image(painter = painterResource(id = R.drawable.logo),
                        contentDescription = "logo",
                        modifier = Modifier.size(300.dp))

                // Spacer to create vertical space between the logo and next element
                Spacer(modifier = Modifier.height(50.dp))

                // Outlined text field for email input with a label "Username"
                OutlinedTextField(value = email, onValueChange = { email = it },
                        label = {
                                Text(text = "Username")
                        })

                // Spacer between the email and password fields
                Spacer(modifier = Modifier.height(10.dp))

                // Outlined text field for password input with password masking
                OutlinedTextField(value = password, onValueChange = { password = it },
                        label = {
                                Text(text = "Password")
                        }, visualTransformation = PasswordVisualTransformation())

                // "Forgot password?" text with a clickable modifier to handle user interaction
                Text(text = "Forgot password?", color = Color.Blue,
                        modifier = Modifier
                                .clickable {}
                                .align(Alignment.End)
                                .padding(12.dp)
                )

                // Spacer between the "Forgot password?" and sign-in button
                Spacer(modifier = Modifier.height(50.dp))

                // Sign In button with a placeholder click handler
                Button(onClick = {
                        navController.navigate("profile")
                }) {
                        Text(text = "Sign In")
                }

                // Row layout for showing social media login buttons
                Row(
                        modifier = Modifier
                                .fillMaxWidth()
                                .padding(50.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                ) {
                        // Google icon button
                        Image(painter = painterResource(id = R.drawable.google),
                                contentDescription = "google",
                                modifier = Modifier.size(50.dp))

                        // Another icon button (possibly for another social login)
                        Image(painter = painterResource(id = R.drawable.edit_image),
                                contentDescription = "edit_image",
                                modifier = Modifier.size(50.dp))

                        // Another icon button
                        Image(painter = painterResource(id = R.drawable.output),
                                contentDescription = "output",
                                modifier = Modifier.size(50.dp))
                }
        }
}


@Preview(showBackground = true, showSystemUi = true, device = "id:pixel_4_xl")
@Composable
fun Greeting() {
        JetComposeTheme {
                val navController = rememberNavController()

            LoginScreen(navController)
        }
}