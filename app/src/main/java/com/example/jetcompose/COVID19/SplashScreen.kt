package com.example.jetcompose.COVID19

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetcompose.R

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun SplashScreen() {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDC308)) // Yellow

    ) {
        val screenWidth = maxWidth

        // Then draw the Black top with a curve
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.8f) // Cover 70% of screen height
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val width = size.width
                val height = size.height

                val path = Path().apply {
                    moveTo(0f, 0f)          // Top-left
                    lineTo(0f, height * 0.95f) // Left side down a bit

                    // Curve across bottom
                    quadraticBezierTo(
                        width / 2, height * 1.1f,
                        width, height * 0.95f
                    )

                    lineTo(width, 0f) // Top-right corner
                    close()
                }

                drawPath(path, color = Color(0xFF0A1E24)) // Black
            }


            Column(
                Modifier
                    .fillMaxSize()
                    .padding(vertical = screenWidth * 0.05f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(Modifier.height(20.dp))

                Text(
                    text = "Hello",
                    color = Color.White,
                    fontSize = 60.sp,
                    fontWeight = FontWeight.Bold

                )


                Image(
                    painter = painterResource(R.drawable.doctor),
                    contentDescription = null,
                    Modifier.weight(1f) // <-- takes available space to center itself
                )

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFDC308))
                ) {
                    Text(
                        text = "Click Me",
                        color = Color.Black
                    )
                }

            }
        }

        Row(
            Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(start = 20.dp, end = 20.dp, bottom = 40.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Saddam Dev",
                color = Color(0xFF19404B),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "www.Saddam.com",
                color = Color(0xFF19404B),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewSplashScreen() {
    SplashScreen()
}
