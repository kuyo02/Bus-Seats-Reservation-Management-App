package com.example.busseatreservationmanagementapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.busseatreservationmanagementapp.ui.theme.screen.dashboard.DashboardScreen
import com.example.busseatreservationmanagementapp.ui.theme.screen.login.LoginScreen
import com.example.busseatreservationmanagementapp.ui.theme.screen.passenger.AddPassengerScreen
import com.example.busseatreservationmanagementapp.ui.theme.screen.passenger.PassengerListScreen
import com.example.busseatreservationmanagementapp.ui.theme.screen.passenger.UpdatePassengerScreen
import com.example.busseatreservationmanagementapp.ui.theme.screen.register.RegisterScreen
import com.example.busseatreservationmanagementapp.ui.theme.screen.chat.ChatScreen
import com.example.busseatreservationmanagementapp.ui.theme.screen.payment.PaymentScreen

@Composable
fun AppNavHos(
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_DASHBOARD
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(ROUTE_REGISTER) {
            RegisterScreen(navController = navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController = navController)
        }
        composable(ROUTE_DASHBOARD) {
            DashboardScreen(navController = navController)
        }
        composable(ROUTE_ADD_PASSENGER) {
            AddPassengerScreen(navController = navController)
        }
        composable(ROUTE_PASSENGERS_LIST) {
            PassengerListScreen(navController = navController)
        }
        composable(ROUTE_CHAT) {
            ChatScreen(navController = navController)
        }
        composable("$ROUTE_UPDATE_PASSENGER/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            UpdatePassengerScreen(navController = navController, passengerId = id)
        }
        composable("$ROUTE_PAYMENT/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            PaymentScreen(navController = navController, passengerId = id)
        }
    }
}
