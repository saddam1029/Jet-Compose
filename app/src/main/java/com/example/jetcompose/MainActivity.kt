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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetcompose.FoodApp.HomeScreen
import com.example.jetcompose.FoodApp.WelcomeScreen
import com.example.jetcompose.MoneyConverter.CurrencySelectionScreen
import com.example.jetcompose.MoneyConverter.MoneyConverterScreen
import com.example.jetcompose.MoneyConverter.MoneyConverterViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MoneyConverterApp()
        }
    }
}

@Composable
fun MoneyConverterApp() {
    val navController = rememberNavController()
    val viewModel: MoneyConverterViewModel = viewModel()

    NavHost(navController = navController, startDestination = "money_converter") {
        composable("money_converter") {
            MoneyConverterScreen(navController, viewModel)
        }
        composable("currency_selection/{type}") { backStackEntry ->
            val type = backStackEntry.arguments?.getString("type") ?: "from"
            CurrencySelectionScreen(navController, viewModel, type)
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
            HomeScreen(navController)
        }

    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CounterApp()
}
