package com.example.nammayantrashareagricultureself_employment.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nammayantrashareagricultureself_employment.data.Equipment
import com.example.nammayantrashareagricultureself_employment.data.EquipmentType
import com.example.nammayantrashareagricultureself_employment.ui.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EquipmentListScreen(
    viewModel: MainViewModel,
    onEquipmentClick: (Equipment) -> Unit,
    onViewRequests: () -> Unit,
    onProfileClick: () -> Unit
) {
    val equipmentList by viewModel.equipmentList.collectAsState()
    var selectedType by remember { mutableStateOf<EquipmentType?>(null) }

    val filteredList = if (selectedType == null) {
        equipmentList
    } else {
        equipmentList.filter { it.type == selectedType }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text("Namma-Yantra Share", fontWeight = FontWeight.Bold)
                        Text("Empowering Local Farmers", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }
                },
                actions = {
                    IconButton(onClick = onProfileClick) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Profile")
                    }
                    IconButton(onClick = onViewRequests) {
                        BadgedBox(
                            badge = { 
                                val requests by viewModel.rentalRequests.collectAsState()
                                if (requests.isNotEmpty()) {
                                    Badge { Text(requests.size.toString()) }
                                }
                            }
                        ) {
                            Icon(Icons.Default.History, contentDescription = "View Requests")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Category Filter
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedType == null,
                    onClick = { selectedType = null },
                    label = { Text("All") }
                )
                EquipmentType.values().forEach { type ->
                    FilterChip(
                        selected = selectedType == type,
                        onClick = { selectedType = type },
                        label = { Text(type.name.lowercase().capitalize()) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(filteredList) { equipment ->
                    EquipmentCard(equipment = equipment, onClick = { onEquipmentClick(equipment) })
                }
            }
        }
    }
}

@Composable
fun EquipmentCard(equipment: Equipment, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = getIconForType(equipment.type),
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = equipment.name, style = MaterialTheme.typography.titleLarge)
                Text(text = "Owner: ${equipment.ownerName}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "${equipment.distanceKm} km away", style = MaterialTheme.typography.bodySmall)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = if (equipment.isAvailable) "Available" else "Busy",
                    color = if (equipment.isAvailable) Color(0xFF4CAF50) else Color.Red,
                    fontWeight = FontWeight.Bold
                )
                Text(text = "₹${equipment.hourlyRate}/hr", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

fun getIconForType(type: EquipmentType): ImageVector {
    return when (type) {
        EquipmentType.TRACTOR -> Icons.Default.Agriculture
        EquipmentType.HARVESTER -> Icons.Default.PrecisionManufacturing
        EquipmentType.SPRAYER -> Icons.Default.WaterDrop
        EquipmentType.OTHER -> Icons.Default.Build
    }
}
