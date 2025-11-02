package com.battlearena.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.battlearena.app.data.GameData
import com.battlearena.app.data.GameState
import com.battlearena.app.data.Weapon
import com.battlearena.app.data.WeaponType
import com.battlearena.app.ui.theme.*


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeaponSelectionScreen(
    gameState: GameState,
    onWeaponSelected: (Weapon) -> Unit,
    onBackPressed: () -> Unit
) {
    var selectedWeapon by remember { mutableStateOf<Weapon?>(null) }
    var selectedWeaponType by remember { mutableStateOf<WeaponType?>(null) }
    var showWeaponDetails by remember { mutableStateOf(false) }
    
    // Filter weapons based on selected type
    val filteredWeapons = remember(selectedWeaponType) {
        if (selectedWeaponType != null) {
            GameData.weapons.filter { it.weaponType == selectedWeaponType }
        } else {
            GameData.weapons
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        BattleDarkGray,
                        BattleGray
                    )
                )
            )
    ) {
        // Top Bar
        TopAppBar(
            title = {
                Column {
                    Text(
                        text = "Choose Your Weapon",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    gameState.player1?.let { player ->
                        Text(
                            text = "Fighter: ${player.name}",
                            color = Color.Gray,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            },
            navigationIcon = {
                IconButton(onClick = onBackPressed) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            )
        )
        
        // Weapon Type Filter
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Black.copy(alpha = 0.4f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Filter by Type",
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        onClick = { selectedWeaponType = null },
                        label = { Text("All") },
                        selected = selectedWeaponType == null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BattleBlue,
                            selectedLabelColor = Color.White
                        )
                    )
                    FilterChip(
                        onClick = { selectedWeaponType = WeaponType.ASSAULT_RIFLE },
                        label = { Text("Rifle") },
                        selected = selectedWeaponType == WeaponType.ASSAULT_RIFLE,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BattleBlue,
                            selectedLabelColor = Color.White
                        )
                    )
                    FilterChip(
                        onClick = { selectedWeaponType = WeaponType.PISTOL },
                        label = { Text("Pistol") },
                        selected = selectedWeaponType == WeaponType.PISTOL,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BattleBlue,
                            selectedLabelColor = Color.White
                        )
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        onClick = { selectedWeaponType = WeaponType.SNIPER_RIFLE },
                        label = { Text("Sniper") },
                        selected = selectedWeaponType == WeaponType.SNIPER_RIFLE,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BattleBlue,
                            selectedLabelColor = Color.White
                        )
                    )
                    FilterChip(
                        onClick = { selectedWeaponType = WeaponType.SHOTGUN },
                        label = { Text("Shotgun") },
                        selected = selectedWeaponType == WeaponType.SHOTGUN,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BattleBlue,
                            selectedLabelColor = Color.White
                        )
                    )
                    FilterChip(
                        onClick = { selectedWeaponType = WeaponType.MELEE },
                        label = { Text("Melee") },
                        selected = selectedWeaponType == WeaponType.MELEE,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BattleBlue,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }
        
        // Weapons List
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredWeapons) { weapon ->
                WeaponCard(
                    weapon = weapon,
                    isSelected = selectedWeapon?.id == weapon.id,
                    onClick = { 
                        selectedWeapon = weapon
                        showWeaponDetails = true
                    }
                )
            }
        }
        
        // Bottom Action
        if (selectedWeapon != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BattleRed.copy(alpha = 0.2f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Selected: ${selectedWeapon!!.name}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { onWeaponSelected(selectedWeapon!!) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BattleRed
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("ENTER BATTLE")
                    }
                }
            }
        }
    }
    
    // Weapon Details Dialog
    if (showWeaponDetails && selectedWeapon != null) {
        AlertDialog(
            onDismissRequest = { showWeaponDetails = false },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = selectedWeapon!!.iconRes),
                        contentDescription = null,
                        tint = BattleOrange,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = selectedWeapon!!.name,
                        color = Color.White
                    )
                }
            },
            text = {
                Column {
                    Text(
                        text = selectedWeapon!!.description,
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    
                    WeaponStatRow("Damage", selectedWeapon!!.damage.toString(), BattleRed)
                    WeaponStatRow("Range", "${selectedWeapon!!.range}m", BattleBlue)
                    WeaponStatRow("Fire Rate", "${selectedWeapon!!.fireRate}/sec", BattleGreen)
                    WeaponStatRow("Ammo", selectedWeapon!!.ammo.toString(), BattleOrange)
                    WeaponStatRow("Type", selectedWeapon!!.weaponType.name.replace("_", " "), Color.Gray)
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onWeaponSelected(selectedWeapon!!)
                        showWeaponDetails = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BattleRed
                    )
                ) {
                    Text("SELECT & BATTLE")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showWeaponDetails = false }
                ) {
                    Text("CLOSE", color = Color.Gray)
                }
            },
            containerColor = BattleDarkGray
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun WeaponCard(
    weapon: Weapon,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) BattleRed.copy(alpha = 0.3f) 
                           else Color.Black.copy(alpha = 0.6f)
        ),
        border = if (isSelected) CardDefaults.outlinedCardBorder() else null,
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 8.dp else 4.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Weapon Icon
            Card(
                modifier = Modifier.size(80.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BattleGray
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = weapon.iconRes),
                        contentDescription = weapon.name,
                        modifier = Modifier.size(40.dp),
                        tint = if (isSelected) BattleRed else BattleOrange
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // Weapon Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = weapon.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = getWeaponTypeColor(weapon.weaponType)
                        )
                    ) {
                        Text(
                            text = weapon.weaponType.name.replace("_", " "),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                
                Text(
                    text = weapon.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                
                // Quick Stats
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    QuickStat("DMG", weapon.damage.toString(), BattleRed)
                    QuickStat("RNG", "${weapon.range}m", BattleBlue)
                    QuickStat("RATE", "${weapon.fireRate}/s", BattleGreen)
                }
            }
            
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Selected",
                    tint = BattleRed,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}

@Composable
private fun QuickStat(
    label: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium,
            color = color,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray
        )
    }
}

@Composable
private fun WeaponStatRow(
    label: String,
    value: String,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            color = Color.Gray,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = value,
            color = color,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

private fun getWeaponTypeColor(weaponType: WeaponType): Color {
    return when (weaponType) {
        WeaponType.ASSAULT_RIFLE -> BattleRed
        WeaponType.SNIPER_RIFLE -> BattleBlue
        WeaponType.PISTOL -> BattleGreen
        WeaponType.SHOTGUN -> BattleOrange
        WeaponType.GRENADE_LAUNCHER -> Color.Red
        WeaponType.MELEE -> BattleGray
    }
}
