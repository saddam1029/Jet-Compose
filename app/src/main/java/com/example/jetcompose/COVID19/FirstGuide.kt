package com.example.jetcompose.COVID19

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetcompose.R

@Composable
fun FirstGuide() {

    Box(
        Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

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

        }

        Column(
            Modifier.fillMaxSize()
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp, horizontal = 30.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier.size(30.dp),
                    painter = painterResource(R.drawable.back),
                    contentDescription = null,
                    tint = Color.White,
                )

                Spacer(Modifier.width(30.dp))

                Text(
                    text = "Protect Your Self",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(40.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 50.dp),

                ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFDC308)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "1",
                            color = Color(0xFF0A1E24),
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxHeight(0.4f)
                            .width(3.dp)
                            .background(Color.White)
                    )

                    Spacer(Modifier.height(10.dp))

                    Box(
                        Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFDC308)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "2",
                            color = Color(0xFF0A1E24),
                            fontWeight = FontWeight.Bold,
                            fontSize = 23.sp
                        )
                    }

                    Spacer(Modifier.height(10.dp))

                    Box(
                        Modifier
                            .fillMaxHeight(0.15f)
                            .width(3.dp)
                            .background(Color.White)
                    )

                    Spacer(Modifier.height(10.dp))

                    Box(
                        Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFDC308)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "3",
                            fontWeight = FontWeight.Bold,
                            fontSize = 23.sp,
                            color = Color(0xFF0A1E24)
                        )
                    }
                }

                Spacer(Modifier.width(20.dp))

                Column(
                    Modifier.fillMaxWidth()
                ) {
                    Box(
                        Modifier
                            .clip(RoundedCornerShape(22.dp))
                            .background(Color(0xFFFDC308))
                            .padding(horizontal = 22.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "First",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(10.dp))

                    Image(
                        painter = painterResource(R.drawable.hand),
                        contentDescription = null
                    )

                    Spacer(Modifier.height(7.dp))

                    Box(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp)) // curve corners
                            .background(Color(0xFF377FFD))
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Wash Your Hand Frequently",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp
                        )
                    }

                    Spacer(Modifier.height(65.dp))

                    Box(
                        Modifier
                            .clip(RoundedCornerShape(23.dp))
                            .background(Color(0xFFFDC308))
                            .padding(horizontal = 20.dp, vertical = 10.dp)
                    )
                    {
                        Text(
                            text = "Second",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }

                    Spacer(modifier = Modifier.size(70.dp))

                    Box(
                        Modifier
                            .clip(RoundedCornerShape(23.dp))
                            .background(Color(0xFFFDC308))
                            .padding(horizontal = 20.dp, vertical = 10.dp)
                    )
                    {
                        Text(
                            text = "Last",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                }
            }

        }

        Row(
            Modifier.fillMaxWidth().align(Alignment.BottomCenter)
                .padding(start = 20.dp, end = 20.dp,bottom = 40.dp),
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

@Preview
@Composable
fun FirstPreview() {
    FirstGuide()
}