package com.example.jetcompose.News

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycling
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.jetcompose.R
import com.example.jetcompose.ui.theme.light_gray
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun NewScreen(viewModel: NewsViewModel = viewModel()) {
    val articles by viewModel.articles.observeAsState(emptyList())

    LaunchedEffect(Unit) {
        viewModel.fetchNews()
    }

    Log.d("News", "Article count: ${articles.size}")


    LazyColumn(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 15.dp, vertical = 5.dp)
    ) {
        items(articles) { article ->
            NewsItem(article = article)
        }
    }
}

@Composable
fun NewsItem(article: Article) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 3.dp, vertical = 10.dp)
            .background(color = Color.White),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(Modifier.fillMaxWidth().
        padding(horizontal = 10.dp, vertical = 10.dp)) {
            val imagePainter = rememberAsyncImagePainter(
                model = article.urlToImage.takeIf { !it.isNullOrEmpty() } ?: R.drawable.baby_mummy
            )
            Image(
                painter = imagePainter,
                contentDescription = null,
                Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.height(25.dp))

            Text(
                text = article.author ?: "No Author",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color.Black,
                maxLines = 1
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = article.title ?: "No Title",
                maxLines = 3,
                modifier = Modifier.fillMaxWidth(),
                color = light_gray,
                fontSize = 12.sp
            )
        }
    }

}

@Preview(showBackground = true)
@Composable
fun NewsPreview() {
//    NewsItem()
//    NewScreen()
}