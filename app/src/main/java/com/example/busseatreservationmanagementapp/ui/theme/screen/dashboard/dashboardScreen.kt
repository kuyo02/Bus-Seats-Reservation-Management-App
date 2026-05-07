package com.example.busseatreservationmanagementapp.ui.theme.screen.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.busseatreservationmanagementapp.data.AuthViewModel
import com.example.busseatreservationmanagementapp.navigation.ROUTE_ADD_PASSENGER
import com.example.busseatreservationmanagementapp.navigation.ROUTE_CHAT
import com.example.busseatreservationmanagementapp.navigation.ROUTE_PASSENGERS_LIST

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {
    val selectedItem = remember { mutableIntStateOf(0) }
    val authViewModel: AuthViewModel = viewModel()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Bus Seats Reservation") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                ),
                actions = {
                    IconButton(onClick = { authViewModel.logout(navController) }) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Logout", tint = Color.White)
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.Blue) {
                NavigationBarItem(
                    selected = selectedItem.intValue == 0,
                    onClick = { selectedItem.intValue = 0 },
                    icon = { Icon(Icons.Filled.Settings, contentDescription = "Settings", tint = if (selectedItem.intValue == 0) Color.White else Color.LightGray) },
                    label = { Text(text = "Settings", color = Color.White) }
                )
                NavigationBarItem(
                    selected = selectedItem.intValue == 1,
                    onClick = { selectedItem.intValue = 1 },
                    icon = { Icon(Icons.Filled.Email, contentDescription = "Email", tint = if (selectedItem.intValue == 1) Color.White else Color.LightGray) },
                    label = { Text(text = "Email", color = Color.White) }
                )
                NavigationBarItem(
                    selected = selectedItem.intValue == 2,
                    onClick = { selectedItem.intValue = 2 },
                    icon = { Icon(Icons.Filled.Person, contentDescription = "Person", tint = if (selectedItem.intValue == 2) Color.White else Color.LightGray) },
                    label = { Text(text = "Person", color = Color.White) }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Welcome to Bus Seats Reservation",
                fontSize = 24.sp,
                color = Color.Blue,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            DashboardCard(
                title = "Add Passengers",
                subtitle = "Register new passengers details",
                icon = Icons.Default.Person,
                onClick = { navController.navigate(ROUTE_ADD_PASSENGER) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            DashboardCard(
                title = "View Passengers",
                subtitle = "Check all registered passengers",
                icon = Icons.Default.Person,
                onClick = { navController.navigate(ROUTE_PASSENGERS_LIST) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            DashboardCard(
                title = "Passenger Chat",
                subtitle = "Communicate with other passengers",
                icon = Icons.AutoMirrored.Filled.Chat,
                onClick = { navController.navigate(ROUTE_CHAT) }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon, contentDescription = title,
                tint = Color.Blue, modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontSize = 18.sp, color = Color.Black)
                Text(subtitle, fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DashboardPreview() {
    DashboardScreen(rememberNavController())
}
