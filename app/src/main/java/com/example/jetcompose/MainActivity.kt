package com.example.jetcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetcompose.BottomNav.BottomNavigation
import com.example.jetcompose.FoodApp.HomeScreen
import com.example.jetcompose.FoodApp.WelcomeScreen
import com.example.jetcompose.Halloween.ForgetPasswordHalloween
import com.example.jetcompose.Halloween.LoginHalloween
import com.example.jetcompose.Halloween.ResetPasswordHalloween
import com.example.jetcompose.Halloween.SignUpHalloween
import com.example.jetcompose.News.NewScreen
import com.example.jetcompose.Photo.PhotoScreen
import com.example.jetcompose.Room.InsertUser
import com.example.jetcompose.Room.RoomScreen
import com.example.jetcompose.ui.theme.BottomNavi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BottomNavi()
        }
    }
}

@Composable
fun Room(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "room"){
        composable("room") {
            RoomScreen(navController)
        }

        composable("insert"){
            InsertUser(navController)
        }
    }

}

@Composable
fun Halloween(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login"){
        composable("login"){
            LoginHalloween(navController)
        }

        composable("signup") {
            SignUpHalloween(navController)
        }

        composable("forget"){
            ForgetPasswordHalloween(navController)
        }

        composable("reset"){
            ResetPasswordHalloween()
        }
    }
}

@Composable
fun FoodApp(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "welcome"){

        composable("welcome") {
            WelcomeScreen(navController)
        }

        composable("home") {
//            HomeScreen(navController)
        }

    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
//    BottomNavi()
}
