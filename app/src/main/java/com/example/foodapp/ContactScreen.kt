package com.example.foodapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.background))
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .background(colorResource(id = R.color.contact_green))
        )

        CenterAlignedTopAppBar(
            title = {
                Text(text = "Contact", fontSize = 20.sp, color = Color.White)
            },
            navigationIcon = {
                Image(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "back",
                    modifier = Modifier
                        .padding(start = 20.dp)
                        .size(24.dp).clickable { navController.popBackStack() }
                )
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = colorResource(id = R.color.contact_green)
            )
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 105.dp, start = 10.dp, end = 10.dp),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(
                    start = 12.dp,
                    end = 18.dp,
                    top = 25.dp,
                    bottom = 10.dp
                )
            ) {
                Text(
                    text = "Contact Info",
                    fontSize = 18.sp,
                    color = colorResource(id = R.color.contact_green)
                )

                // Full Name
                Text(
                    text = "Full Name",
                    fontSize = 14.sp,
                    color = colorResource(id = R.color.dark),
                    modifier = Modifier.padding(top = 20.dp, start = 2.dp)
                )
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = {
                        Text(
                            text = "Full Name",
                            fontSize = 14.sp,
                            color = colorResource(id = R.color.hint)
                        )
                    },
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier
                        .padding(top = 7.dp)
                        .fillMaxWidth()
                        .height(56.dp)
                )

                // Phone و Email جنب بعض
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Phone",
                            fontSize = 14.sp,
                            color = colorResource(id = R.color.grey_text)
                        )
                        OutlinedTextField(
                            value = phone,
                            onValueChange = { phone = it },
                            placeholder = {
                                Text(
                                    text = "966 XXXX XXXX",
                                    fontSize = 14.sp,
                                    color = colorResource(id = R.color.hint)
                                )
                            },
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier
                                .padding(top = 7.dp)
                                .fillMaxWidth()
                                .height(56.dp)
                        )
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 15.dp)
                    ) {
                        Text(
                            text = "Email",
                            fontSize = 14.sp,
                            color = colorResource(id = R.color.grey_text)
                        )
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            placeholder = {
                                Text(
                                    text = "Email",
                                    fontSize = 14.sp,
                                    color = colorResource(id = R.color.hint)
                                )
                            },
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier
                                .padding(top = 7.dp)
                                .fillMaxWidth()
                                .height(56.dp)
                        )
                    }
                }

                Text(
                    text = "Address Details",
                    fontSize = 14.sp,
                    color = colorResource(id = R.color.grey_text),
                    modifier = Modifier.padding(top = 18.dp)
                )
                OutlinedTextField(
                    value = address,
                    onValueChange = { address = it },
                    placeholder = {
                        Text(
                            text = "like Dubai, emara street,...",
                            fontSize = 14.sp,
                            color = colorResource(id = R.color.hint)
                        )
                    },
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier
                        .padding(top = 7.dp)
                        .fillMaxWidth()
                        .height(144.dp)
                )

                Button(
                    onClick = { },
                    shape = RoundedCornerShape(25.dp),
                    modifier = Modifier
                        .padding(top = 37.dp)
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(id = R.color.contact_green)
                    )
                ) {
                    Text(text = "Send", fontSize = 18.sp, color = Color.White)
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
fun ContactPreview() {
    ContactScreen(rememberNavController())
}