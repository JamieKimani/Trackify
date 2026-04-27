package com.example.subscriptionstracker.ui.theme.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.subscriptionstracker.R
import com.example.subscriptionstracker.navigation.ROUTE_ADD_SUBSCRIPTION
import com.example.subscriptionstracker.navigation.ROUTE_DASHBOARD
import com.example.subscriptionstracker.navigation.ROUTE_VIEW_SUBSCRIPTIONS

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController){
    val selectedItem = remember { mutableStateOf(0) }
    val context = LocalContext.current
    Scaffold(
        containerColor = Color.Black,
        topBar = {
            TopAppBar(
                title = { Text("Dashboard", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF12122A)
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.Transparent,
            ){
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Dashboard, contentDescription = stringResource(R.string.dashboard)) },
                    label = { Text(stringResource(R.string.dashboard)) },
                    selected = selectedItem.value == 0,
                    onClick = { selectedItem.value = 0 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.List, contentDescription = stringResource(R.string.subscriptions)) },
                    label = { Text(stringResource(R.string.subscriptions)) },
                    selected = selectedItem.value == 1,
                    onClick = { selectedItem.value = 1
                    navController.navigate(ROUTE_VIEW_SUBSCRIPTIONS)}
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Person, contentDescription = stringResource(R.string.profile),) },
                    label = { Text(stringResource(R.string.profile)) },
                    selected = selectedItem.value == 2,
                    onClick = { 
                        selectedItem.value = 2
                        navController.navigate(ROUTE_VIEW_SUBSCRIPTIONS)
                    }
                )
            }

        }
    ){
        padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(text = "Welcome to Dashboard",
                color = Color.White,
            )
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(8.dp),
            ) {

            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Card(
                    onClick = { navController.navigate(ROUTE_ADD_SUBSCRIPTION) },
                    modifier = Modifier
                        .weight(1f)
                        .padding(8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                ) {
                    Text(
                        text = "Add Subscription",
                        color = Color.Blue,
                        modifier = Modifier.padding(16.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
                Card(
                    onClick = { navController.navigate(ROUTE_VIEW_SUBSCRIPTIONS) },
                    modifier = Modifier
                        .weight(1f)
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp),
                ) {
                    Text(
                        text = "View Subscriptions",
                        color = Color.Blue,
                        modifier = Modifier.padding(16.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }


}


@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview(){
    DashboardScreen(rememberNavController())
}