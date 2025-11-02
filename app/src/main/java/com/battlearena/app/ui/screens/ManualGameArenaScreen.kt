package com.battlearena.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import com.battlearena.app.R
import com.battlearena.app.data.BattleStats
import com.battlearena.app.data.GameData
import com.battlearena.app.data.GameMode
import com.battlearena.app.data.GameState
import com.battlearena.app.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.random.Random

/**
 * Manual Combat Game Arena - Tap to Attack!
 * Players click on screen to attack opponent
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManualGameArenaScreen(
    gameState: GameState,
    onGameStateChanged: (GameState) -> Unit = {},
    onBackPressed: () -> Unit
) {
    val player1 = gameState.player1 ?: return
    val player2 = gameState.player2 ?: GameData.players[1] // AI opponent
    val weapon = gameState.selectedWeapon
    
    // Battle state
    var battleStats by remember { mutableStateOf(BattleStats()) }
    var battleLog by remember { mutableStateOf(listOf<String>()) }
    var gameOver by remember { mutableStateOf(false) }
    var winner by remember { mutableStateOf<String?>(null) }
    
    // Animation states
    var player1Attacking by remember { mutableStateOf(false) }
    var player2Attacking by remember { mutableStateOf(false) }
    var player1Hit by remember { mutableStateOf(false) }
    var player2Hit by remember { mutableStateOf(false) }
    
    // Attack cooldown
    var canAttack by remember { mutableStateOf(true) }
    var cooldownProgress by remember { mutableStateOf(1f) }
    
    // AI attack timer
    LaunchedEffect(gameOver) {
        if (!gameOver && gameState.gameMode == GameMode.SINGLE_PLAYER) {
            while (!gameOver) {
                delay(Random.nextLong(2000, 4000)) // AI attacks every 2-4 seconds
                if (!gameOver && battleStats.player2Health > 0) {
                    // AI attacks
                    player2Attacking = true
                    delay(300)
                    player2Attacking = false
                    
                    val damage = player2.damage + (weapon?.damage ?: 0) / 2
                    val newHealth = (battleStats.player1Health - damage).coerceAtLeast(0)
                    
                    player1Hit = true
                    delay(200)
                    player1Hit = false
                    
                    battleStats = battleStats.copy(
                        player1Health = newHealth,
                        player2Score = battleStats.player2Score + damage
                    )
                    
                    battleLog = (listOf("${player2.name} attacks! -$damage HP") + battleLog).take(5)
                    
                    if (newHealth <= 0) {
                        gameOver = true
                        winner = player2.name
                    }
                }
            }
        }
    }
    
    // Cooldown timer
    LaunchedEffect(canAttack) {
        if (!canAttack) {
            val cooldownTime = 1000L // 1 second cooldown
            val steps = 20
            val stepTime = cooldownTime / steps
            
            for (i in 0..steps) {
                cooldownProgress = i.toFloat() / steps
                delay(stepTime)
            }
            canAttack = true
        }
    }
    
    // Attack scale animation
    val player1Scale by animateFloatAsState(
        targetValue = if (player1Attacking) 1.2f else 1f,
        animationSpec = tween(200)
    )
    val player2Scale by animateFloatAsState(
        targetValue = if (player2Attacking) 1.2f else 1f,
        animationSpec = tween(200)
    )
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("BATTLE ARENA", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BattleDarkGray
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(BattleDarkGray, Color.Black)
                    )
                )
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Health Bars
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Player 1 Health
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = player1.name,
                            color = Color.White,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        LinearProgressIndicator(
                            progress = battleStats.player1Health / 100f,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(20.dp)
                                .clip(RoundedCornerShape(10.dp)),
                            color = BattleBlue,
                            trackColor = Color.Gray
                        )
                        Text(
                            text = "${battleStats.player1Health} HP",
                            color = Color.White,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    // Player 2 Health
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = player2.name,
                            color = Color.White,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        LinearProgressIndicator(
                            progress = battleStats.player2Health / 100f,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(20.dp)
                                .clip(RoundedCornerShape(10.dp)),
                            color = BattleRed,
                            trackColor = Color.Gray
                        )
                        Text(
                            text = "${battleStats.player2Health} HP",
                            color = Color.White,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Battle Arena
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Player 1 Avatar (Clickable to attack)
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable(enabled = canAttack && !gameOver) {
                                if (battleStats.player2Health > 0) {
                                    canAttack = false
                                    cooldownProgress = 0f
                                    
                                    // Player attacks
                                    player1Attacking = true
                                    CoroutineScope(Dispatchers.Main).launch {
                                        delay(300)
                                        player1Attacking = false
                                        
                                        val damage = player1.damage + (weapon?.damage ?: 0) / 2
                                        val newHealth = (battleStats.player2Health - damage).coerceAtLeast(0)
                                        
                                        player2Hit = true
                                        delay(200)
                                        player2Hit = false
                                        
                                        battleStats = battleStats.copy(
                                            player2Health = newHealth,
                                            player1Score = battleStats.player1Score + damage
                                        )
                                        
                                        battleLog = (listOf("You attack! -$damage HP") + battleLog).take(5)
                                        
                                        if (newHealth <= 0) {
                                            gameOver = true
                                            winner = player1.name
                                        }
                                    }
                                }
                            }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(120.dp)
                                    .scale(player1Scale)
                                    .clip(CircleShape)
                                    .background(if (player1Hit) Color.Red.copy(alpha = 0.5f) else BattleBlue.copy(alpha = 0.3f))
                                    .border(4.dp, BattleBlue, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(id = player1.iconRes),
                                    contentDescription = player1.name,
                                    modifier = Modifier.size(100.dp),
                                    tint = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "TAP TO ATTACK",
                                color = if (canAttack) BattleBlue else Color.Gray,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        
                        // VS Text
                        Text(
                            text = "VS",
                            style = MaterialTheme.typography.headlineLarge,
                            color = BattleOrange,
                            fontWeight = FontWeight.Bold
                        )
                        
                        // Player 2 Avatar
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(120.dp)
                                    .scale(player2Scale)
                                    .clip(CircleShape)
                                    .background(if (player2Hit) Color.Red.copy(alpha = 0.5f) else BattleRed.copy(alpha = 0.3f))
                                    .border(4.dp, BattleRed, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(id = player2.iconRes),
                                    contentDescription = player2.name,
                                    modifier = Modifier.size(100.dp),
                                    tint = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (gameState.gameMode == GameMode.SINGLE_PLAYER) "AI OPPONENT" else "PLAYER 2",
                                color = BattleRed,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                
                // Cooldown Bar
                if (!canAttack) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Cooldown...",
                            color = Color.Gray,
                            style = MaterialTheme.typography.bodySmall
                        )
                        LinearProgressIndicator(
                            progress = cooldownProgress,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = BattleOrange
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Battle Log
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = BattleGray.copy(alpha = 0.5f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "BATTLE LOG",
                            style = MaterialTheme.typography.titleSmall,
                            color = BattleOrange,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        battleLog.forEach { log ->
                            Text(
                                text = "• $log",
                                color = Color.White,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        if (battleLog.isEmpty()) {
                            Text(
                                text = "Tap your fighter to attack!",
                                color = Color.Gray,
                                style = MaterialTheme.typography.bodySmall,
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                            )
                        }
                    }
                }
            }
            
            // Game Over Dialog
            if (gameOver) {
                AlertDialog(
                    onDismissRequest = { },
                    title = {
                        Text(
                            text = if (winner == player1.name) "🏆 VICTORY!" else "💀 DEFEAT!",
                            color = if (winner == player1.name) BattleGreen else BattleRed,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    text = {
                        Column {
                            Text(
                                text = "$winner wins the battle!",
                                color = Color.White,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Final Score:",
                                color = Color.Gray,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = "${player1.name}: ${battleStats.player1Score} damage dealt",
                                color = BattleBlue,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = "${player2.name}: ${battleStats.player2Score} damage dealt",
                                color = BattleRed,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    },
                    confirmButton = {
                        Button(
                            onClick = onBackPressed,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BattleBlue
                            )
                        ) {
                            Text("RETURN TO HOME")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = {
                            // Restart battle
                            battleStats = BattleStats()
                            battleLog = emptyList()
                            gameOver = false
                            winner = null
                        }) {
                            Text("REMATCH", color = BattleOrange)
                        }
                    },
                    containerColor = BattleDarkGray
                )
            }
        }
    }
}
