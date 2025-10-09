package com.example.jetcompose.Halloween

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetcompose.R
import com.example.jetcompose.ui.theme.light_gray
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import com.example.jetcompose.ui.theme.light_green


@Composable
fun ResetPasswordHalloween(
//    navController: NavController
) {
    var password by remember { mutableStateOf("") }
    var conformPassword by remember { mutableStateOf("") }

    Column(
        Modifier
            .padding(horizontal = 25.dp, vertical = 20.dp)
            .fillMaxSize()
            .background(color = Color.White)
    ) {
        Spacer(Modifier.height(20.dp))

        Row(Modifier.fillMaxWidth()) {
            Icon(
                painter = painterResource(R.drawable.back),
                contentDescription = null,
                tint = Color(0xFF464646),
                modifier = Modifier.size(20.dp)
            )
        }

        Image(
            painter = painterResource(R.drawable.chunky_bat),
            contentDescription = null,
            Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )

        Spacer(Modifier.height(15.dp))

        Text(
            text = "Reset\nPassword",
            fontSize = 33.sp,
            color = light_gray,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(30.dp))

        Text(
            text = "It's time to conjure up a new password!\n" +
                    "Enter a new one and you'll be ready for the\n" +
                    "Halloween celebration",
            fontSize = 17.sp,
            color = light_gray,
            modifier = Modifier.fillMaxWidth()

        )

        Spacer(Modifier.height(30.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            Modifier.fillMaxWidth(),
            label = {
                Text(
                    text = "Password",
                    color = light_gray
                )
            },
            shape = RoundedCornerShape(10.dp),
            leadingIcon = {
                Icon(
                    painter = painterResource(R.drawable.lock),
                    contentDescription = null
                )
            },
            trailingIcon = {
                Icon(
                    painter = painterResource(R.drawable.eye_closed),
                    contentDescription = null
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedLabelColor = Color(0xFFC9C9C9),
                unfocusedBorderColor = Color(0xFFC9C9C9)
            )
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = conformPassword,
            onValueChange = {
                conformPassword = it
            },
            Modifier.fillMaxWidth(),
            label = {
                Text(
                    text = "Conform Password",
                    color = light_gray
                )
            },
            leadingIcon = {
                Icon(painter = painterResource(R.drawable.lock),
                    contentDescription = null)
            },
            trailingIcon = {
                Icon(painter = painterResource(R.drawable.eye_closed),
                    contentDescription = null)
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFC9C9C9),
                unfocusedBorderColor = Color(0xFFC9C9C9)
            ),
            shape = RoundedCornerShape(10.dp)
        )

        Spacer(Modifier.height(30.dp))

        Button(
            onClick = {
//                navController.navigate("login")
            },
            Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = light_green)
        ) {
            Text(
                text = "Submit"
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PreviewResetPassword() {

    ResetPasswordHalloween()
}