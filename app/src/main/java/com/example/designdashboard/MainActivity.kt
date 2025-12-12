package com.example.designdashboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.designdashboard.ui.theme.DesignDashboardTheme
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.designdashboard.ui.theme.MyGrey
import com.example.designdashboard.ui.theme.MyRed

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DesignDashboardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Dashboard(

                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun Dashboard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyGrey)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .background(MyRed)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Zomato",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Italic,
                modifier = Modifier.weight(1f)
            )
            Image(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White, CircleShape)
                    .padding(4.dp)
            )
        }

        // Main content area
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF2F2FF))
                .padding(horizontal = 16.dp)
        ) {
            // Search Field
            var searchText by rememberSaveable { mutableStateOf("") }
            TextField(
                value = searchText,
                onValueChange = { searchText = it },
                placeholder = { Text("Search restaurants...") },
                trailingIcon = {
                    Image(
                        painter = painterResource(id = R.drawable.search),
                        contentDescription = null,
                        modifier = Modifier.size(28.dp)
                    )
                },
                shape = RoundedCornerShape(50.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(top = 24.dp)
                    .shadow(2.dp, shape = RoundedCornerShape(50.dp))
            )

            // Promo Card
            ConstraintLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
                    .shadow(5.dp, shape = RoundedCornerShape(25.dp))
                    .height(150.dp)
                    .background(color = MyRed, shape = RoundedCornerShape(25.dp))
            ) {
                val (bannerImage, flatText, freeText, couponText) = createRefs()

                Image(
                    painter = painterResource(id = R.drawable.bannerimg),
                    contentDescription = null,
                    modifier = Modifier
                        .size(90.dp)
                        .constrainAs(bannerImage) {
                            top.linkTo(parent.top)
                            end.linkTo(parent.end, margin = 16.dp)
                            bottom.linkTo(parent.bottom)
                        }
                )

                Text(
                    text = "FLAT 50% OFF",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .padding(start = 16.dp, top = 32.dp)
                        .constrainAs(flatText) {
                            top.linkTo(parent.top)
                            start.linkTo(parent.start, margin = 16.dp)
                            end.linkTo(bannerImage.start, margin = 8.dp)
                        }
                )

                Text(
                    text = "Free Delivery • 10% Cashback",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White,
                    modifier = Modifier
                        .padding(start = 16.dp, top = 4.dp)
                        .constrainAs(freeText) {
                            top.linkTo(flatText.bottom)
                            start.linkTo(flatText.start)
                            end.linkTo(flatText.end)
                        }
                )

                Text(
                    text = "Coupon: FOOD50",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .padding(start = 16.dp, top = 8.dp)
                        .constrainAs(couponText) {
                            top.linkTo(freeText.bottom)
                            start.linkTo(freeText.start)
                            end.linkTo(freeText.end)
                        }
                )
            }

            // Categories Title
            Text(
                text = "CATEGORIES",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
                    .align(Alignment.CenterHorizontally)
            )

// Inside your Dashboard() composable, replace the Row with:
            val categories = listOf(
                Pair(R.drawable.cake, "Cake"),
                Pair(R.drawable.pizza, "Pizza"),
                Pair(R.drawable.sandwiches, "Sandwich"),
                Pair(R.drawable.noodles, "Noodles"),
                Pair(R.drawable.pasta, "Pasta"),
                Pair(R.drawable.biryani, "Biryani"),
                Pair(R.drawable.burger, "Burger"),
                Pair(R.drawable.icecream, "Ice Cream"),
                Pair(R.drawable.dalrice, "Dal Rice")
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                content = {
                    items(categories) { (icon, label) ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .padding(8.dp)
                        ) {
                            Image(
                                painter = painterResource(id = icon),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(70.dp)
                                    .background(Color.White, RoundedCornerShape(10.dp))
                                    .shadow(3.dp, RoundedCornerShape(10.dp))
                                    .padding(16.dp)
                            )
                            Text(
                                text = label,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                }
            )
        }
    }
}

