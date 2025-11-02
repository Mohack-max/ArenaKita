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
import com.battlearena.app.data.Player
import com.battlearena.app.ui.theme.*


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerSelectionScreen(
    gameState: GameState,
    onPlayerSelected: (Player) -> Unit,
    onBackPressed: () -> Unit
) {
    var selectedPlayer by remember { mutableStateOf<Player?>(null) }
    var playerName by remember { mutableStateOf("") }
    var showNameDialog by remember { mutableStateOf(false) }
    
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
                Text(
                    text = "Choose Your Fighter",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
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
        
        // Player List
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(GameData.players) { player ->
                PlayerCard(
                    player = player,
                    isSelected = selectedPlayer?.id == player.id,
                    onClick = { 
                        selectedPlayer = player
                        showNameDialog = true
                    }
                )
            }
        }
        
        // Bottom Action
        if (selectedPlayer != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BattleBlue.copy(alpha = 0.2f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Selected: ${selectedPlayer!!.name}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { showNameDialog = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BattleBlue
                        )
                    ) {
                        Text("CONFIRM SELECTION")
                    }
                }
            }
        }
    }
    
    // Name Input Dialog
    if (showNameDialog && selectedPlayer != null) {
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            title = {
                Text(
                    text = "Enter Player Name",
                    color = Color.White
                )
            },
            text = {
                Column {
                    Text(
                        text = "Choose a name for your fighter:",
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    OutlinedTextField(
                        value = playerName,
                        onValueChange = { playerName = it },
                        label = { Text("Player Name") },
                        placeholder = { Text("Enter name...") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedLabelColor = BattleBlue,
                            unfocusedLabelColor = Color.Gray
                        )
                    )
                    if (playerName.isBlank()) {
                        Text(
                            text = "Name cannot be empty",
                            color = BattleRed,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (playerName.isNotBlank()) {
                            val customPlayer = selectedPlayer!!.copy(name = playerName)
                            onPlayerSelected(customPlayer)
                            showNameDialog = false
                        }
                    },
                    enabled = playerName.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BattleGreen
                    )
                ) {
                    Text("CONFIRM")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showNameDialog = false }
                ) {
                    Text("CANCEL", color = Color.Gray)
                }
            },
            containerColor = BattleDarkGray
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlayerCard(
    player: Player,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) BattleBlue.copy(alpha = 0.3f) 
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
            // Player Icon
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
                        painter = painterResource(id = player.iconRes),
                        contentDescription = player.name,
                        modifier = Modifier.size(40.dp),
                        tint = if (isSelected) BattleBlue else Color.White
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // Player Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = player.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = player.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                
                // Stats
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatItem("DMG", player.damage.toString(), BattleRed)
                    StatItem("SPD", player.speed.toString(), BattleGreen)
                    StatItem("HP", player.health.toString(), BattleBlue)
                }
                
                // Special Ability
                Text(
                    text = "⚡ ${player.specialAbility}",
                    style = MaterialTheme.typography.bodySmall,
                    color = BattleOrange,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Selected",
                    tint = BattleBlue,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}

@Composable
private fun StatItem(
    label: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = color,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
    }
}
