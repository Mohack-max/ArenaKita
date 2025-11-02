package com.battlearena.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import com.battlearena.app.R
import com.battlearena.app.data.BattleStats
import com.battlearena.app.data.BluetoothManager
import com.battlearena.app.data.GameMode
import com.battlearena.app.data.GameState
import com.battlearena.app.ui.theme.*
import kotlinx.coroutines.delay

/**
 * Game Arena Screen - Main battle interface with extensive state management
 * Features real-time battle simulation, health tracking, and interactive controls
 * Demonstrates advanced state management with remember, mutableStateOf, and effects
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameArenaScreen(
    gameState: GameState,
    onGameStateChanged: (GameState) -> Unit,
    onBackToHome: () -> Unit
) {
    // Battle state management
    var battleStats by remember { mutableStateOf(BattleStats()) }
    var isGameActive by remember { mutableStateOf(false) }
    var battleLog by remember { mutableStateOf(listOf<String>()) }
    var showGameOver by remember { mutableStateOf(false) }
    var winner by remember { mutableStateOf<String?>(null) }
    var playerAction by remember { mutableStateOf("") }
    var enemyAction by remember { mutableStateOf("") }
    
    // Animation states
    var player1Attacking by remember { mutableStateOf(false) }
    var player2Attacking by remember { mutableStateOf(false) }
    val bluetoothManager = remember { BluetoothManager() }
    val player1 = gameState.player1
    val player2 = if (gameState.gameMode == GameMode.BLUETOOTH_MULTIPLAYER) gameState.player2 else null
    
    // Listen for opponent's actions
    LaunchedEffect(Unit) {
        while (gameState.gameMode == GameMode.BLUETOOTH_MULTIPLAYER) {
            val action = bluetoothManager.receiveBattleAction()
            if (action != null && action.startsWith("ATTACK:")) {
                val damage = action.substringAfter("ATTACK:").toIntOrNull() ?: 50
                enemyAction = "attacks"
                battleLog = battleLog + "${player2?.name ?: "Opponent"} attacks for $damage damage!"
                battleStats = battleStats.copy(
                    player1Health = maxOf(0, battleStats.player1Health - damage),
                    player2Score = battleStats.player2Score + damage
                )
                if (battleStats.player1Health <= 0) {
                    winner = player2?.name ?: "Opponent"
                    isGameActive = false
                    showGameOver = true
                }
            }
        }
    }
    
    // Timer effect
    LaunchedEffect(isGameActive, battleStats.timeRemaining) {
        if (isGameActive && battleStats.timeRemaining > 0) {
            delay(1000)
            battleStats = battleStats.copy(timeRemaining = battleStats.timeRemaining - 1)
        } else if (battleStats.timeRemaining <= 0) {
            isGameActive = false
            winner = if (battleStats.player1Health > battleStats.player2Health) 
                gameState.player1?.name ?: "Player 1" 
            else "AI Opponent"
            showGameOver = true
        }
    }
    
    // Auto-battle simulation
    LaunchedEffect(isGameActive) {
        if (isGameActive) {
            while (isGameActive && battleStats.player1Health > 0 && battleStats.player2Health > 0) {
                delay(2000) // Battle action every 2 seconds
                
                // Simulate battle actions
                val player1Damage = (gameState.selectedWeapon?.damage ?: 50) + (0..20).random()
                val player2Damage = (40..60).random()
                
                // Player 1 attacks
                player1Attacking = true
                playerAction = "attacks with ${gameState.selectedWeapon?.name ?: "weapon"}"
                battleLog = battleLog + "${gameState.player1?.name ?: "Player"} $playerAction for $player1Damage damage!"
                
                delay(500)
                battleStats = battleStats.copy(
                    player2Health = maxOf(0, battleStats.player2Health - player1Damage),
                    player1Score = battleStats.player1Score + player1Damage
                )
                player1Attacking = false
                
                if (battleStats.player2Health <= 0) {
                    winner = gameState.player1?.name ?: "Player 1"
                    isGameActive = false
                    showGameOver = true
                    break
                }
                
                delay(1000)
                
                // AI attacks back
                player2Attacking = true
                enemyAction = "counterattacks with assault rifle"
                battleLog = battleLog + "AI Opponent $enemyAction for $player2Damage damage!"
                
                delay(500)
                battleStats = battleStats.copy(
                    player1Health = maxOf(0, battleStats.player1Health - player2Damage),
                    player2Score = battleStats.player2Score + player2Damage
                )
                player2Attacking = false
                
                if (battleStats.player1Health <= 0) {
                    winner = "AI Opponent"
                    isGameActive = false
                    showGameOver = true
                    break
                }
            }
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.Black,
                        BattleDarkGray,
                        BattleGray
                    )
                )
            )
    ) {
        // Top HUD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Black.copy(alpha = 0.8f)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Timer
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "TIME",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                    Text(
                        text = "${battleStats.timeRemaining / 60}:${String.format("%02d", battleStats.timeRemaining % 60)}",
                        style = MaterialTheme.typography.titleLarge,
                        color = if (battleStats.timeRemaining < 30) BattleRed else Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                // Round
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "ROUND",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                    Text(
                        text = battleStats.roundNumber.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        color = BattleOrange,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                // Score
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "SCORE",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                    Text(
                        text = "${battleStats.player1Score} - ${battleStats.player2Score}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        
        // Battle Arena
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Black.copy(alpha = 0.6f)
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Player Health Bars
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    PlayerHealthBar(
                        playerName = gameState.player1?.name ?: "Player",
                        health = battleStats.player1Health,
                        maxHealth = 100,
                        isAttacking = player1Attacking,
                        color = BattleBlue
                    )
                    
                    PlayerHealthBar(
                        playerName = player2?.name ?: "AI Opponent",
                        health = battleStats.player2Health,
                        maxHealth = 100,
                        isAttacking = player2Attacking,
                        color = BattleRed
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Battle Visualization
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .background(
                            Color.Gray.copy(alpha = 0.2f),
                            RoundedCornerShape(12.dp)
                        )
                        .border(
                            2.dp,
                            Color.Gray.copy(alpha = 0.5f),
                            RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Player 1 Avatar
                        PlayerAvatar(
                            iconRes = gameState.player1?.iconRes ?: R.drawable.ic_launcher_foreground,
                            isAttacking = player1Attacking,
                            color = BattleBlue
                        )
                        
                        // VS Text
                        Text(
                            text = "VS",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        
                        // Player 2 Avatar (AI or Multiplayer)
                        PlayerAvatar(
                            iconRes = if (player2 != null) player2.iconRes else R.drawable.ic_launcher_foreground,
                            isAttacking = player2Attacking,
                            color = BattleRed
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Action Display
                if (playerAction.isNotEmpty() || enemyAction.isNotEmpty()) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = BattleGray.copy(alpha = 0.3f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            if (playerAction.isNotEmpty()) {
                                Text(
                                    text = "${gameState.player1?.name ?: "Player"} $playerAction",
                                    color = BattleBlue,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            if (enemyAction.isNotEmpty()) {
                                Text(
                                    text = "AI Opponent $enemyAction",
                                    color = BattleRed,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }
        }
        
        // Control Panel
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Black.copy(alpha = 0.8f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                if (!isGameActive && !showGameOver) {
                    Button(
                        onClick = { 
                            isGameActive = true
                            battleLog = listOf("Battle Started!")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BattleGreen
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("START BATTLE")
                    }
                } else if (isGameActive) {
                    if (gameState.gameMode == GameMode.BLUETOOTH_MULTIPLAYER) {
                        Button(
                            onClick = {
                                val damage = (player1?.damage ?: 50) + (0..20).random()
                                bluetoothManager.sendBattleAction("ATTACK:$damage")
                                battleStats = battleStats.copy(
                                    player2Health = maxOf(0, battleStats.player2Health - damage),
                                    player1Score = battleStats.player1Score + damage
                                )
                                battleLog = battleLog + "${player1?.name ?: "Player"} attacks for $damage damage!"
                                if (battleStats.player2Health <= 0) {
                                    winner = player1?.name ?: "Player 1"
                                    isGameActive = false
                                    showGameOver = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BattleRed
                            )
                        ) {
                            Icon(Icons.Default.FlashOn, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("ATTACK!")
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Button(
                                onClick = { 
                                    isGameActive = false
                                    battleStats = battleStats.copy(
                                        player1Health = 100,
                                        player2Health = 100,
                                        timeRemaining = 180
                                    )
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BattleOrange
                                )
                            ) {
                                Icon(Icons.Default.Pause, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("PAUSE")
                            }
                            
                            Button(
                                onClick = { 
                                    isGameActive = false
                                    battleStats = BattleStats()
                                    battleLog = emptyList()
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BattleRed
                                )
                            ) {
                                Icon(Icons.Default.Stop, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("STOP")
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                OutlinedButton(
                    onClick = onBackToHome,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Home, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("BACK TO MENU")
                }
            }
        }
    }
    
    // Game Over Dialog
    if (showGameOver) {
        AlertDialog(
            onDismissRequest = { },
            title = {
                Text(
                    text = "BATTLE OVER!",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        text = "🏆 Winner: $winner",
                        color = BattleGreen,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Final Score: ${battleStats.player1Score} - ${battleStats.player2Score}",
                        color = Color.Gray
                    )
                    Text(
                        text = "Time: ${(180 - battleStats.timeRemaining) / 60}:${String.format("%02d", (180 - battleStats.timeRemaining) % 60)}",
                        color = Color.Gray
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showGameOver = false
                        isGameActive = false
                        battleStats = BattleStats()
                        battleLog = emptyList()
                        winner = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BattleGreen
                    )
                ) {
                    Text("PLAY AGAIN")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = onBackToHome
                ) {
                    Text("MAIN MENU", color = Color.Gray)
                }
            },
            containerColor = BattleDarkGray
        )
    }
}

@Composable
private fun PlayerHealthBar(
    playerName: String,
    health: Int,
    maxHealth: Int,
    isAttacking: Boolean,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = playerName,
            style = MaterialTheme.typography.titleSmall,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        
        Box(
            modifier = Modifier
                .width(120.dp)
                .height(20.dp)
                .background(Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(health / maxHealth.toFloat())
                    .background(
                        if (health < 30) BattleRed else color,
                        RoundedCornerShape(10.dp)
                    )
            )
        }
        
        Text(
            text = "$health/$maxHealth",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White
        )
        
        if (isAttacking) {
            Text(
                text = "⚡ ATTACKING",
                style = MaterialTheme.typography.labelSmall,
                color = BattleOrange
            )
        }
    }
}

@Composable
private fun PlayerAvatar(
    iconRes: Int,
    isAttacking: Boolean,
    color: Color
) {
    val scale by animateFloatAsState(
        targetValue = if (isAttacking) 1.2f else 1f,
        animationSpec = tween(300)
    )
    
    Box(
        modifier = Modifier
            .size((80 * scale).dp)
            .clip(CircleShape)
            .background(
                if (isAttacking) color.copy(alpha = 0.8f) else color.copy(alpha = 0.3f)
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size((40 * scale).dp),
            tint = Color.White
        )
    }
}
