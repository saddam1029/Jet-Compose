package com.example.jetcompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ListViewItems(img: Int, title: String, subtitle: String) {
    Card(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        ),
        modifier = Modifier.padding(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(10.dp)
        ) {
            Image(
                painter = painterResource(img),
                contentDescription = "Profile Image",
                modifier = Modifier.size(48.dp)
                    .padding(3.dp)
                    .weight(.2f)
            )
            Column(
                modifier = Modifier.padding(start = 8.dp)
                    .weight(.8f)
            ) {
                Text(text = title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(text = subtitle, fontSize = 12.sp,
                    fontWeight = FontWeight.Thin)
            }
        }
    }
}

data class Category(val image: Int, val title: String, val subtitle: String)

fun getCategoryList(): MutableList<Category> {
    val list = mutableListOf<Category>()
    list.add(Category(R.drawable.profile,"DevOpp","Learn Language"))
    list.add(Category(R.drawable.edit_image,"DevOpp","Learn Language"))
    list.add(Category(R.drawable.google,"DevOpp","Learn Language"))
    list.add(Category(R.drawable.profile,"DevOpp","Learn Language"))
    list.add(Category(R.drawable.profile,"DevOpp","Learn Language"))
    list.add(Category(R.drawable.profile,"DevOpp","Learn Language"))
    list.add(Category(R.drawable.profile,"DevOpp","Learn Language"))
    list.add(Category(R.drawable.output,"DevOpp","Learn Language"))
    list.add(Category(R.drawable.profile,"DevOpp","Learn Language"))
    list.add(Category(R.drawable.profile,"DevOpp","Learn Language"))

    return list
}

@Preview(heightDp = 500)
@Composable
fun PreviewItems(){
    LazyColumn {
        items(getCategoryList()){item ->
            ListViewItems(img = item.image, title = item.title, subtitle = item.subtitle)

        }
    }
}
