package com.example.busseatreservationmanagementapp.ui.theme.screen.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.busseatreservationmanagementapp.data.AuthViewModel
import com.example.busseatreservationmanagementapp.R
import com.example.busseatreservationmanagementapp.navigation.ROUTE_REGISTER

@Composable
fun LoginScreen(navController: NavController) {
    var username by remember { mutableStateOf(value = "") }
    var email by remember { mutableStateOf(value = "") }
    var password by remember { mutableStateOf(value = "") }
    val authViewModel: AuthViewModel = viewModel()
    val context= LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.Blue,
                        Color.Cyan
                    )
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier
                .size(104.dp)
                .clip(CircleShape)
                .border(2.dp,Color.White,CircleShape)
                .shadow(4.dp, CircleShape))
        Text(
            text = "Login Here",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Red
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(text = "Enter Email") },
            placeholder = { Text(text = "Please enter Email") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) })
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(text = "Enter Password") },
            placeholder = { Text(text = "Please enter Password") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) })
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(text = "Enter Password") },
            placeholder = { Text(text = "Please confirm Password") },
            leadingIcon = { Icon(Icons.Default.Check, contentDescription = null) }

        )
        Button(onClick = {}) { Text(text = "Login") }
        Row {
            Text(text = "Already Login?", color = Color.Red )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = "Login here",
                color = Color.Blue,
                modifier = Modifier.clickable{navController.navigate(ROUTE_REGISTER)})
        }
    }

}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen(rememberNavController())
}