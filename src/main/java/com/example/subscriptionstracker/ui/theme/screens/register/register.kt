package com.example.app.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.subscriptionstracker.navigation.ROUTE_DASHBOARD
import com.example.subscriptionstracker.navigation.ROUTE_LOGIN

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(navController: NavController) {

    var fullName        by remember { mutableStateOf("") }
    var email           by remember { mutableStateOf("") }
    var password        by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmVisible  by remember { mutableStateOf(false) }

    // Clashing background — classic amateur move
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Blue)
            .verticalScroll(rememberScrollState())
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(10.dp))


        Text(
            text = "*** REGISTER HERE ***",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Monospace,
            color = Color(0xFFFF0000),
            textAlign = TextAlign.Center
        )

        Text(
            text = " please fill all fields ",
            fontSize = 11.sp,
            fontStyle = FontStyle.Italic,
            color = Color(0xFF800080),
            fontFamily = FontFamily.Monospace
        )

        Spacer(Modifier.height(8.dp))


        Spacer(Modifier.height(6.dp))

        Text(
            text = "Welcome 2 SubTracker v1.0 !!",
            fontSize = 13.sp,
            color = Color(0xFF006400),
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(14.dp))


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFFFACD))
                .border(3.dp, Color(0xFFFF4500))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Text(
                text = "[ YOUR INFORMATION ]",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = Color(0xFFFF0000)
            )

            Spacer(Modifier.height(10.dp))
            Text("Full Name:", fontSize = 12.sp, color = Color.Black,
                fontFamily = FontFamily.Monospace)
            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                placeholder = { Text("type ur full name here", fontSize = 12.sp,
                    color = Color.Gray, fontFamily = FontFamily.Monospace) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFF0000),
                    unfocusedBorderColor = Color(0xFF800080),
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color(0xFFF0F0F0)
                ),
                modifier = Modifier.fillMaxWidth()
            )


            Text("Email Adress:", fontSize = 12.sp, color = Color.Black,
                fontFamily = FontFamily.Monospace) 
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("type ur email here", fontSize = 12.sp,
                    color = Color.Gray, fontFamily = FontFamily.Monospace) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF008000),
                    unfocusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color(0xFFF0F0F0)
                ),
                modifier = Modifier.fillMaxWidth()
            )


            Text("Password ", fontSize = 12.sp, color = Color.Black,
                fontFamily = FontFamily.Monospace)
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("shhh its secret", fontSize = 12.sp,
                    color = Color.Gray, fontFamily = FontFamily.Monospace) },
                visualTransformation = if (passwordVisible)
                    VisualTransformation.None else PasswordVisualTransformation(),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFF4500),
                    unfocusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color(0xFFF0F0F0)
                ),
                modifier = Modifier.fillMaxWidth()
            )


            Text("Confirm Pasword:", fontSize = 12.sp, color = Color.Black,
                fontFamily = FontFamily.Monospace) // intentional typo
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                placeholder = { Text("type again plz", fontSize = 12.sp,
                    color = Color.Gray, fontFamily = FontFamily.Monospace) },
                visualTransformation = if (confirmVisible)
                    VisualTransformation.None else PasswordVisualTransformation(),
                isError = confirmPassword.isNotEmpty() && confirmPassword != password,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFF4500),
                    unfocusedBorderColor = Color.Black,
                    errorBorderColor = Color.Red,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color(0xFFF0F0F0)
                ),
                modifier = Modifier.fillMaxWidth()
            )

//
//            if (confirmPassword.isNotEmpty() && confirmPassword != password) {
//                Text(
//                    text = "!! PASSWORDS DO NOT MATCH !!",
//                    color = Color.Red,
//                    fontSize = 11.sp,
//                    fontWeight = FontWeight.Bold,
//                    fontFamily = FontFamily.Monospace
//                )
//            }

            // Awkward checkbox

        }

        Spacer(Modifier.height(14.dp))

        // Big ugly green button
        Button(
            onClick = { navController.navigate(ROUTE_DASHBOARD) },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .border(3.dp, Color.Black),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF32CD32)
            ),
            shape = androidx.compose.foundation.shape.RoundedCornerShape(4.dp)
        ) {
            Text(
                text = ">> REGISTER NOW <<",
                color = Color.Black,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                fontFamily = FontFamily.Monospace
            )
        }

        Spacer(Modifier.height(8.dp))


        Spacer(Modifier.height(10.dp))

        Text(
            text = "already registered? click here to login",
            color = Color(0xFF00008B),
            fontSize = 12.sp,
            fontFamily = FontFamily.Monospace,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            modifier = Modifier.clickable { navController.navigate(ROUTE_LOGIN) }
        )

        Text(
            text = "© 2026 Trackify. All Rites Reserved.",
            fontSize = 10.sp,
            color = Color.DarkGray,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegisterScreenPreview() {
    RegisterScreen(rememberNavController())
}