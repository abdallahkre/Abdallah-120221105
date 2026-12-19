package com.example.foodapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun OrderItemsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.background))
            .padding(horizontal = 25.dp)
    ) {

        Text(
            text = "Order Items",
            fontSize = 16.sp,
            color = colorResource(id = R.color.dark),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 50.dp)
        )

        Text(
            text = "My Order",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(id = R.color.dark),
            modifier = Modifier.padding(top = 30.dp, bottom = 15.dp)
        )

        LazyColumn(modifier = Modifier.weight(1f)) {
            item {
                OrderItem(rated = false)
            }
            items(4) {
                OrderItem(rated = true)
            }
        }

        Text(
            text = "Address",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(id = R.color.dark),
            modifier = Modifier.padding(top = 20.dp, bottom = 15.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorResource(id = R.color.address_box)
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 20.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Current Location",
                    fontSize = 16.sp,
                    color = colorResource(id = R.color.dark)
                )
                Text(
                    text = "Palestine , Gaza , Yafa ST 3113 / 2A",
                    fontSize = 14.sp,
                    color = colorResource(id = R.color.blue)
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun OrderItem(rated: Boolean) {
    Card(
        modifier = Modifier
            .padding(bottom = 12.dp)
            .fillMaxWidth()
            .height(70.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.dish),
                contentDescription = "dish",
                modifier = Modifier.size(32.dp)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp)
            ) {
                Text(
                    text = "Beef Burger",
                    fontSize = 16.sp,
                    color = colorResource(id = R.color.dark)
                )
                Text(
                    text = "5.3 $",
                    fontSize = 14.sp,
                    color = colorResource(id = R.color.grey_text)
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "1 pcs",
                    fontSize = 16.sp,
                    color = colorResource(id = R.color.dark)
                )
                if (rated) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.star),
                            contentDescription = "star",
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "4.5",
                            fontSize = 14.sp,
                            color = colorResource(id = R.color.grey_text),
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                } else {
                    Text(
                        text = "not rated",
                        fontSize = 14.sp,
                        color = colorResource(id = R.color.blue_light)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
fun OrderItemsPreview() {
    OrderItemsScreen()
}