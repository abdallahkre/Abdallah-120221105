package com.example.foodapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    LoginScreen(rememberNavController())
}

@Composable
fun LoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("************") }



    Column(
        modifier = Modifier.fillMaxSize().background(Color.White).padding(horizontal = 25.dp))
    {



        Row(modifier = Modifier.fillMaxWidth().padding(top = 60.dp), horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        )

        {

            Image(painter = painterResource(id = R.drawable.logo),contentDescription = "logo", modifier = Modifier.size(32.dp)
            )
            Text(text = "New App", fontSize = 20.sp,color = colorResource(id = R.color.green),
                modifier = Modifier.padding(start = 6.dp)
            )
        }

        Text(text = "Let's get started",fontSize = 28.sp,fontWeight = FontWeight.Bold, color = colorResource(id = R.color.dark),
            modifier = Modifier.padding(top = 40.dp)
        )






        Text(text = "Login to your account",fontSize = 16.sp,color = colorResource(id = R.color.grey),
            modifier = Modifier.padding(top = 8.dp))



        Text(text = "Email",fontSize = 14.sp,color = colorResource(id = R.color.dark), modifier = Modifier.padding(top = 45.dp))



        OutlinedTextField(value = email, onValueChange = { email = it }, shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth().height(52.dp).padding(top = 0.dp))






        Text(
            text = "Password",fontSize = 14.sp, color = colorResource(id = R.color.dark), modifier = Modifier.padding(top = 20.dp))




        OutlinedTextField(value = password, onValueChange = { password = it }, shape = RoundedCornerShape(8.dp),trailingIcon = {




                Image(painter = painterResource(id = R.drawable.eye_off),contentDescription = "eye",
                    modifier = Modifier.size(22.dp)
                )
            },modifier = Modifier.fillMaxWidth().height(52.dp)


        )

        Text(text = "Forget Password?", fontSize = 14.sp, color = colorResource(id = R.color.green), modifier = Modifier.align(Alignment.End).padding(top = 15.dp)
        )

        Button(
            onClick = { navController.navigate("main") }, shape = RoundedCornerShape(8.dp), modifier = Modifier
                .fillMaxWidth().height(60.dp).padding(top = 0.dp),colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green))
        ) {



            Text(text = "Login", fontSize = 18.sp, color = Color.White)
        }

        Text(text = "Or login with account", fontSize = 14.sp, color = colorResource(id = R.color.grey), modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 25.dp))



        Row(modifier = Modifier.fillMaxWidth().padding(top = 20.dp),horizontalArrangement = Arrangement.SpaceBetween) {





            Card(
                modifier = Modifier.size(width = 100.dp, height = 44.dp),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, colorResource(id = R.color.border))
            ) {
            
            
                Box(
                    modifier = Modifier.fillMaxSize(),contentAlignment = Alignment.Center
                ) {


                    Image(painter = painterResource(id = R.drawable.google), contentDescription = "google", modifier = Modifier.size(20.dp))
                }
            }

            Card(modifier = Modifier.size(width = 100.dp, height = 44.dp), shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, colorResource(id = R.color.border))
            )

            {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { Image(painter = painterResource(id = R.drawable.apple),contentDescription = "apple",
                    modifier = Modifier.size(24.dp)
                    )
                }
            }
            Card(
                modifier = Modifier.size(width = 100.dp, height = 44.dp),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, colorResource(id = R.color.border))
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.facebook),
                        contentDescription = "facebook",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        // زر Contact
        Button(
            onClick = { navController.navigate("contact") },
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 40.dp)
                .size(width = 148.dp, height = 43.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Text(text = "Contact", fontSize = 16.sp, color = Color.White)
        }
    }
}