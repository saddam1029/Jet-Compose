package com.example.jetcompose.MoneyConverter

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrencySelectionScreen(
    navController: NavController,
    viewModel: MoneyConverterViewModel,
    type: String // "from" or "to"
) {
    val searchQuery = viewModel.searchQuery.value
    val filteredCurrencies = viewModel.filteredCurrencies
    
    val lightBlue = Color(0xFFEBF3FF)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text("Choose Currency", fontWeight = FontWeight.Bold, fontSize = 22.sp) 
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            // Search Bar
            TextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(vertical = 4.dp),
                placeholder = { Text("Search country name", color = Color.Gray) },
                leadingIcon = { 
                    Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) 
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = lightBlue,
                    unfocusedContainerColor = lightBlue,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Currency List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(filteredCurrencies) { currency ->
                    CurrencySelectionItem(
                        currency = currency,
                        onClick = {
                            if (type == "from") {
                                viewModel.setFromCurrency(currency)
                            } else {
                                viewModel.setToCurrency(currency)
                            }
                            navController.popBackStack()
                        },
                        borderColor = lightBlue
                    )
                }
            }
        }
    }
}

@Composable
fun CurrencySelectionItem(
    currency: CurrencyInfo,
    onClick: () -> Unit,
    borderColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .border(1.5.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Flag Placeholder
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(Color.White, RoundedCornerShape(4.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "🏳️", fontSize = 22.sp) 
        }

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = currency.name,
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = currency.code,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1976D2)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CurrencySelectionScreenPreview() {
    val navController = rememberNavController()
    val viewModel = MoneyConverterViewModel()
    CurrencySelectionScreen(navController, viewModel, "from")
}
