package com.example.jetcompose.FoodApp

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.jetcompose.R

@Composable
fun HomeScreen(
//    navController: NavController
) {

    var search by remember { mutableStateOf("") }

    val foodList = listOf(
        FoodItem("Burger", "Rs 1000", R.drawable.food_1),
        FoodItem("Pizza", "Rs 1200", R.drawable.food_2),
        FoodItem("Wrap", "Rs 1100", R.drawable.food_4),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                painter = painterResource(R.drawable.hamburger_menu), contentDescription = null,
                modifier = Modifier.size(26.dp)
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Image(
                    painter = painterResource(R.drawable.shopping_basket),
                    contentDescription = null,
                    modifier = Modifier.size(26.dp).clickable {
//                        navController.navigate("welcome")
                    }
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(text = "My Basket", fontSize = 13.sp, color = Color.Black)
            }
        }

        Text(
            text = "Hello Saddam. What Fruit Salad Combo do You Want today?",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(22.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = {
                Text(
                    "Search for Fruit Salad",
                    fontSize = 15.sp
                )
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon = {
                Icon(
                    painter = painterResource(R.drawable.search),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            },
            trailingIcon = {
                Icon(
                    painter = painterResource(R.drawable.filter_list),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            },
            shape = RoundedCornerShape(20.dp)

        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Recommended Combo",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            items(foodList) {
                CardItem(it.name, it.price, it.image)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyRow(
            Modifier.align(Alignment.CenterHorizontally),
            horizontalArrangement = Arrangement.spacedBy(30.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items(listOf("Hottest", "Popular", "New Combo", "Top")) {
                Text(
                    text = it,
                    fontSize = if (it == "Hottest") 20.sp else 15.sp,
                    color = Color(0xFF070707),
                    fontWeight = if (it == "Hottest") FontWeight.Bold else FontWeight.Normal
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            items(foodList) {
                CardItem(it.name, it.price, it.image)
            }
        }

    }
}


@Composable
fun CardItem(name: String, price: String, image: Int) {
    Card(
        modifier = Modifier.width(150.dp),
        shape = RoundedCornerShape(15.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(contentColor = Color.White)
    ) {
        Column(
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 5.dp),
                horizontalArrangement = Arrangement.End
            ) {
                Image(
                    painter = painterResource(R.drawable.heart), contentDescription = null,
                    Modifier.size(19.dp)
                )

            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(image),
                    contentDescription = null
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Spacer(Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 5.dp, bottom = 10.dp)
            ) {

                Text(
                    text = price,
                    color = Color(0xFFFF8C42),
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,

                    )

                Icon(
                    painter = painterResource(R.drawable.plus),
                    contentDescription = null,
                    tint = Color(0xFFFF8C42),
                    modifier = Modifier.size(12.dp),

                    )
            }


        }
    }
}

data class FoodItem(
    val name: String,
    val price: String,
    val image: Int
)


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()

//    CardItem("saddam","12",R.drawable.food_4)
}