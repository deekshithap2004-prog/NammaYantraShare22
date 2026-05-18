package com.example.nammayantrashareagricultureself_employment.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nammayantrashareagricultureself_employment.ui.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onLogout: () -> Unit
) {
    val user by viewModel.currentUser.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Dashboard") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            user?.let {
                // Profile Header
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(it.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(it.phone, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.secondary)
                Text(it.location, style = MaterialTheme.typography.bodyMedium)

                Spacer(modifier = Modifier.height(32.dp))

                // Stats Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "Rentals",
                        value = "${it.totalRentals}",
                        icon = Icons.Default.History
                    )
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "My Machines",
                        value = "${it.machinesOwned}",
                        icon = Icons.Default.Agriculture
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Menu Options
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column {
                        ProfileMenuItem(icon = Icons.Default.Settings, label = "App Settings")
                        Divider()
                        ProfileMenuItem(icon = Icons.Default.Help, label = "Help & Support")
                        Divider()
                        ProfileMenuItem(
                            icon = Icons.Default.Logout, 
                            label = "Logout", 
                            onClick = {
                                viewModel.logout()
                                onLogout()
                            },
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(modifier: Modifier, title: String, value: String, icon: ImageVector) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(title, style = MaterialTheme.typography.labelMedium)
        }
    }
}

@Composable
fun ProfileMenuItem(
    icon: ImageVector, 
    label: String, 
    onClick: () -> Unit = {},
    color: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface
) {
    ListItem(
        modifier = Modifier.clickable { onClick() },
        headlineContent = { Text(label, color = color) },
        leadingContent = { Icon(icon, contentDescription = null, tint = color) },
        trailingContent = { Icon(Icons.Default.ChevronRight, contentDescription = null, tint = color) }
    )
}
