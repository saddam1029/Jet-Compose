import com.example.jetcompose.R // Import your app's R class

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.example.jetcompose.ui.theme.JetComposeTheme

@Composable
fun MoreTabScreen(
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        // Profile section with avatar and user details
        ProfileHeader()

        Spacer(modifier = Modifier.height(16.dp))

        // More tab list with navigation controller
        MoreTabList()
    }
}

@Composable
fun ProfileHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFF72D6FF), Color(0xFF1899CD)),
                    start = Offset(0f, 0f),
                    end = Offset(0f, 500f)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                Image(
                    painter = painterResource(id = R.drawable.google),
                    contentDescription = "Profile Image",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.Gray)
                )
                Icon(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Edit Profile",
                    tint = Color.Black,
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .padding(4.dp)
                )
            }
            // Spacer for spacing between image and username
            Spacer(modifier = Modifier.height(8.dp))
            // Display Username and User Email from ViewModel's state
            Text(
                text = "Saddam",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "saddam@mail.com",
                fontSize = 14.sp,
                color = Color.LightGray
            )
        }
    }
}

@Composable
fun MoreTabList() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(top = 16.dp)
    ) {
        MoreTabListItem(
            icon = R.drawable.logo,
            title = "Profile settings",
            onClick = {  }
        )
        DividerWithPadding()

        MoreTabListItem(
            icon = R.drawable.google,
            title = "Additional Lives",
            onClick = {}
        )
        DividerWithPadding()

        MoreTabListItem(
            icon = R.drawable.google,
            title = "Health Data Shares",
            onClick = {}
        )
        DividerWithPadding()

        // Linked Institutions item with navigation action
        MoreTabListItem(
            icon = R.drawable.google,
            title = "Linked Institutions",
            onClick = {}
        )
        DividerWithPadding()

        MoreTabListItem(
            icon = R.drawable.google,
            title = "Notifications settings",
            onClick = {}
        )
        DividerWithPadding()

        MoreTabListItem(
            icon = R.drawable.google,
            title = "Subscription Plan",
            onClick = {}
        )
        DividerWithPadding()

        MoreTabListItem(
            icon = R.drawable.google,
            title = "About Us",
            onClick = {}
        )
        DividerWithPadding()

        MoreTabListItem(
            icon = R.drawable.google,
            title = "Logout",
            onClick = {}
        )
    }
}

@Composable
fun DividerWithPadding(startPadding: Int = 16, endPadding: Int = 16) {
    androidx.compose.material3.HorizontalDivider(
        color = Color.LightGray,
        thickness = 0.5.dp,
        modifier = Modifier.padding(start = startPadding.dp, end = endPadding.dp)
    )
}

@Composable
fun MoreTabListItem(
    icon: Int,
    title: String,
    subtitle: String? = null,
    subtitleColor: Color = Color.Gray,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() } // Trigger onClick when clicked
            .padding(vertical = 16.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Add a gray circle around the icon
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(40.dp) // Adjust the size of the circle
                .clip(CircleShape)
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = title,
                modifier = Modifier.size(24.dp), // Icon size
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontSize = 16.sp, fontWeight = FontWeight.Medium)
            subtitle?.let {
                Text(text = it, fontSize = 14.sp, color = subtitleColor)
            }
        }

        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Go to $title",
            modifier = Modifier.size(16.dp),
            tint = Color.Gray
        )
    }
}


@Preview(showBackground = true, showSystemUi = true, device = "id:pixel_4_xl")
@Composable
fun Greetings() {
    MoreTabScreen()
//    Test()
}