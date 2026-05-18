package com.example.nammayantrashareagricultureself_employment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nammayantrashareagricultureself_employment.ui.MainViewModel
import com.example.nammayantrashareagricultureself_employment.ui.screens.*
import com.example.nammayantrashareagricultureself_employment.ui.theme.NammaYantraShareAgricultureSelfEmploymentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NammaYantraShareAgricultureSelfEmploymentTheme {
                val navController = rememberNavController()
                val viewModel: MainViewModel = viewModel()
                val isLoggedIn by viewModel.isLoggedIn.collectAsState()
                
                NavHost(
                    navController = navController, 
                    startDestination = if (isLoggedIn) "equipment_list" else "login"
                ) {
                    composable("login") {
                        LoginScreen(
                            viewModel = viewModel,
                            onLoginSuccess = {
                                navController.navigate("equipment_list") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                        )
                    }
                    composable("equipment_list") {
                        EquipmentListScreen(
                            viewModel = viewModel,
                            onEquipmentClick = { equipment ->
                                navController.navigate("equipment_detail/${equipment.id}")
                            },
                            onViewRequests = {
                                navController.navigate("requests")
                            },
                            onProfileClick = {
                                navController.navigate("profile")
                            }
                        )
                    }
                    composable("equipment_detail/{equipmentId}") { backStackEntry ->
                        val equipmentId = backStackEntry.arguments?.getString("equipmentId")
                        val equipmentList by viewModel.equipmentList.collectAsState()
                        val equipment = equipmentList.find { it.id == equipmentId }
                        
                        equipment?.let {
                            EquipmentDetailScreen(
                                equipment = it,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                    composable("requests") {
                        RequestsScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("profile") {
                        ProfileScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onLogout = {
                                navController.navigate("login") {
                                    popUpTo("equipment_list") { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
