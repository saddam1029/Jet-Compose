package com.example.jetcompose.MoneyConverter

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoneyConverterScreen(
    navController: NavController,
    viewModel: MoneyConverterViewModel
) {
    val amount = viewModel.amount.value
    val convertedAmount = viewModel.convertedAmount.value
    val fromCurrency = viewModel.fromCurrency.value
    val toCurrency = viewModel.toCurrency.value
    val rate = viewModel.rate.value
    val isLoading = viewModel.isLoading.value

    val lightBlue = Color(0xFFEBF3FF)
    val mainBlue = Color(0xFF7CB9FF)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Money Convert", 
                        fontWeight = FontWeight.Bold, 
                        fontSize = 24.sp,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back */ }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.refresh() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh", modifier = Modifier.size(28.dp))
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
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // From Section
            SectionLabel("From")
            CurrencySelectorRow(
                currency = fromCurrency,
                onClick = { navController.navigate("currency_selection/from") },
                backgroundColor = lightBlue
            )

            // To Section
            SectionLabel("To")
            CurrencySelectorRow(
                currency = toCurrency,
                onClick = { navController.navigate("currency_selection/to") },
                backgroundColor = lightBlue
            )

            // Amount Section
            SectionLabel("Enter Amount")
            TextField(
                value = amount,
                onValueChange = { viewModel.onAmountChange(it) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .onFocusChanged { focusState ->
                        if (focusState.isFocused && amount == "0") {
                            viewModel.onAmountChange("")
                        }
                    },
                placeholder = { Text("Enter Amount here", color = Color.Gray) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = lightBlue,
                    unfocusedContainerColor = lightBlue,
                    disabledContainerColor = lightBlue,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                )
            )

            // Result Section
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = lightBlue)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Converted Amount",
                        fontSize = 16.sp,
                        color = Color(0xFF1976D2),
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = convertedAmount,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF424242)
                    )
                    if (rate.isNotEmpty()) {
                        Text(
                            text = rate,
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    } else {
                        // Default placeholder as in image
                        Text(
                            text = "1 ${fromCurrency.code} = 0.0 ${toCurrency.code}",
                            fontSize = 14.sp,
                            color = Color.LightGray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Convert Button
            Button(
                onClick = { viewModel.convert() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = mainBlue),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                } else {
                    Text("Convert", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(
        text = text,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 4.dp)
    )
}

@Composable
fun CurrencySelectorRow(
    currency: CurrencyInfo,
    onClick: () -> Unit,
    backgroundColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(backgroundColor, RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Flag Placeholder
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(Color.White, RoundedCornerShape(4.dp)),
            contentAlignment = Alignment.Center
        ) {
            // Placeholder text or icon instead of actual flag for now
            Text(text = "🏳️", fontSize = 20.sp) 
        }
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Text(
            text = currency.code,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        
        Icon(
            Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MoneyConverterScreenPreview() {
    val navController = rememberNavController()
    val viewModel = MoneyConverterViewModel()
    MoneyConverterScreen(navController, viewModel)
}
