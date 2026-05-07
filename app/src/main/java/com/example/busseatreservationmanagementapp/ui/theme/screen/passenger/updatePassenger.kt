package com.example.busseatreservationmanagementapp.ui.theme.screen.passenger

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.busseatreservationmanagementapp.data.PassengerViewModel
import com.example.busseatreservationmanagementapp.models.Passenger
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdatePassengerScreen(navController: NavController, passengerId: String) {
    val passengerViewModel: PassengerViewModel = viewModel()
    var passenger by remember { mutableStateOf<Passenger?>(null) }
    
    val context = LocalContext.current

    LaunchedEffect(passengerId) {
        val ref = FirebaseDatabase.getInstance()
            .getReference("Passengers").child(passengerId)
        val snapshot = ref.get().await()
        passenger = snapshot.getValue(Passenger::class.java)?.apply {
            id = passengerId
        }
    }

    if (passenger == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    var name by remember(passenger) { mutableStateOf(passenger?.name ?: "") }
    var age by remember(passenger) { mutableStateOf(passenger?.age ?: "") }
    var phone by remember(passenger) { mutableStateOf(passenger?.phone ?: "") }
    var gender by remember(passenger) { mutableStateOf(passenger?.gender ?: "") }
    var nationality by remember(passenger) { mutableStateOf(passenger?.nationality ?: "") }
    var date_of_traveling by remember(passenger) { mutableStateOf(passenger?.date_of_traveling ?: "") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        imageUri = uri
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Update Passenger", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Blue)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                shape = CircleShape,
                modifier = Modifier
                    .size(140.dp)
                    .clickable { launcher.launch("image/*") }
                    .shadow(8.dp, CircleShape)
            ) {
                AsyncImage(
                    model = imageUri ?: passenger?.imageUrl,
                    contentDescription = "Passenger Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Text(
                text = "Tap to change picture",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = age,
                onValueChange = { age = it },
                label = { Text("Age") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Phone") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = gender,
                onValueChange = { gender = it },
                label = { Text("Gender") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = nationality,
                onValueChange = { nationality = it },
                label = { Text("Nationality") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = date_of_traveling,
                onValueChange = { date_of_traveling = it },
                label = { Text("Date of Traveling") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { navController.popBackStack() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text("Cancel", color = Color.White)
                }

                Button(
                    onClick = {
                        passengerViewModel.updatePassenger(
                            passengerId,
                            imageUri,
                            name,
                            gender,
                            nationality,
                            age,
                            phone,
                            date_of_traveling,
                            context,
                            navController
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                ) {
                    Text("Update", color = Color.White)
                }
            }
        }
    }
}
