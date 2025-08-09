package com.example.jetcompose.Room

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.jetcompose.R

@Composable
fun RoomScreen(navController: NavController, userViewModel: UserViewModel = viewModel()) {
    val users by userViewModel.allUser.observeAsState(emptyList())

    Box(
        Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            Modifier.fillMaxSize()
        ) {
            LazyColumn(
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = 10.dp, vertical = 20.dp)
            ) {
                items(users) { it ->
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(10.dp)
                    ) {
                        Text(
                            text = it.name ?: "No Name",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                        )

                        Spacer(Modifier.height(5.dp))

                        Text(
                            text = it.number ?: "No Number",
                            fontSize = 10.sp,
                        )
                    }
                }
            }
        }



        FloatingActionButton(
            onClick = {
                navController.navigate("insert")
            },
            Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.plus),
                contentDescription = null,
                Modifier.size(15.dp)
            )
        }
    }
}

@Composable
fun InsertUser(navController: NavController, userViewModel: UserViewModel = viewModel()) {
    var name by remember { mutableStateOf("") }
    var number by remember { mutableStateOf("") }

    Box(
        Modifier.fillMaxSize()
    ) {
        Column(
            Modifier
                .align(Alignment.Center)
                .padding(30.dp)
        ) {

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                label = {
                    Text(
                        text = "Enter Your Name",
                        color = Color(0xFF8C8C8C)
                    )
                }
            )

            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = number,
                onValueChange = { number = it },
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                label = {
                    Text(
                        text = "Enter Your Number",
                        color = Color(0xFF8C8C8C)
                    )
                }
            )

            Spacer(Modifier.height(40.dp))

            Button(
                onClick = {
                    userViewModel.insertUser(User(name = name, number = number))

                    navController.navigate("room")
                },
                Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7))
            ) {
                Text(
                    text = "Save"
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RoomPreview() {
    val navController = rememberNavController()
    RoomScreen(navController)
//    InsertUser(navController)
}