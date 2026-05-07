package com.example.busseatreservationmanagementapp.ui.theme.screen.passenger

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.busseatreservationmanagementapp.data.PassengerViewModel
import com.example.busseatreservationmanagementapp.models.Passenger
import com.example.busseatreservationmanagementapp.navigation.ROUTE_PAYMENT
import com.example.busseatreservationmanagementapp.navigation.ROUTE_UPDATE_PASSENGER

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PassengerListScreen(navController: NavController) {
    val passengerViewModel: PassengerViewModel = viewModel()
    val passengers = passengerViewModel.passengers
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        passengerViewModel.fetchPassengers(context)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Passengers List", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Blue)
            )
        }
    ) { paddingValues ->
        if (passengers.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                Text("No passengers found")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(Color(0xFFF5F5F5)),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(passengers) { passenger ->
                    PassengerCard(
                        passenger = passenger,
                        onDelete = { passenger.id?.let { passengerViewModel.deletePassenger(it, context) } },
                        onUpdate = { passenger.id?.let { navController.navigate("$ROUTE_UPDATE_PASSENGER/$it") } },
                        onPay = { passenger.id?.let { navController.navigate("$ROUTE_PAYMENT/$it") } }
                    )
                }
            }
        }
    }
}

@Composable
fun PassengerCard(passenger: Passenger, onDelete: () -> Unit, onUpdate: () -> Unit, onPay: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = passenger.imageUrl,
                contentDescription = "Passenger Image",
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .border(1.dp, Color.Gray, CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = passenger.name ?: "Unknown",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = "Age: ${passenger.age} | ${passenger.gender}",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Text(
                    text = "Phone: ${passenger.phone}",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                
                Button(
                    onClick = onPay,
                    modifier = Modifier.padding(top = 8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Green),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text("Pay Now", color = Color.Black, fontSize = 12.sp)
                }
            }

            Row {
                IconButton(onClick = onUpdate) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.Blue)
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                }
            }
        }
    }
}
