package com.example.jetcompose.Photo

import android.util.Log
import androidx.compose.foundation.Image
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.jetcompose.R

@Composable
fun PhotoScreen(viewModel: PhotoViewModel = viewModel()) {
    val photos by viewModel.photo.observeAsState(emptyList())

    LaunchedEffect(Unit) {
        viewModel.fetchPhoto()
    }

    LazyColumn(
        Modifier
            .padding(horizontal = 10.dp, vertical = 10.dp)
            .fillMaxSize()
    ) {
        items(photos) { photo ->
            PhotoItem(photo = photo)
        }
    }

}

@Composable
fun PhotoItem(photo: PhotoX) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp)
        ) {
            val painter = rememberAsyncImagePainter(
                model = photo.src.original.takeIf { !it.isNullOrEmpty() } ?: R.drawable.baby_mummy
            )

            Image(
                painter = painter,
                contentDescription = null,
                Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.height(15.dp))

            Text(
                text = photo.alt ?: "Description",
                color = Color.Black,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PhotoPreview() {
//    PhotoItem()
}