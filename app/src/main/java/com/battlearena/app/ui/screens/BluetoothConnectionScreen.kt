package com.battlearena.app.ui.screens

import android.bluetooth.BluetoothDevice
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.battlearena.app.data.BluetoothManager
import com.battlearena.app.data.ConnectionStatus
import com.battlearena.app.data.GameMode
import com.battlearena.app.data.GameState
import com.battlearena.app.ui.theme.*
import kotlinx.coroutines.delay

/**
 * Bluetooth Connection Screen - Multiplayer functionality
 * Demonstrates connection states, device discovery, and user input validation
 * Features Bluetooth device scanning and connection process
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BluetoothConnectionScreen(
    gameState: GameState,
    permissionHandler: com.battlearena.app.utils.PermissionHandler,
    onConnectionEstablished: (GameState) -> Unit,
    onBackPressed: () -> Unit
) {
    val bluetoothManager = remember { BluetoothManager() }
    var connectionStatus by remember { mutableStateOf(ConnectionStatus.DISCONNECTED) }
    var isScanning by remember { mutableStateOf(false) }
    var selectedDevice by remember { mutableStateOf<BluetoothDevice?>(null) }
    var playerName by remember { mutableStateOf("") }
    var roomCode by remember { mutableStateOf("") }
    var showCreateRoom by remember { mutableStateOf(false) }
    var showJoinRoom by remember { mutableStateOf(false) }
    var nameError by remember { mutableStateOf("") }
    var roomCodeError by remember { mutableStateOf("") }
    var showPermissionDialog by remember { mutableStateOf(false) }
    
    // Observe BluetoothManager state
    val discoveredDevices by bluetoothManager.discoveredDevices.collectAsState()
    val status by bluetoothManager.connectionStatus.collectAsState()
    
    LaunchedEffect(status) {
        connectionStatus = status
    }
    
    // Start discovery when scanning
    LaunchedEffect(isScanning) {
        if (isScanning) {
            bluetoothManager.startDiscovery()
            delay(10000) // Stop after 10 seconds
            isScanning = false
        }
    }
    
    // Handle connection on device select
    LaunchedEffect(selectedDevice) {
        selectedDevice?.let { device ->
            bluetoothManager.connectToDevice(device)
            val updatedGameState = gameState.copy(
                gameMode = GameMode.BLUETOOTH_MULTIPLAYER,
                connectionStatus = ConnectionStatus.CONNECTED
            )
            onConnectionEstablished(updatedGameState)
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
                Text(
                    text = "Multiplayer Connection",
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
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Connection Status Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Black.copy(alpha = 0.6f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = when (connectionStatus) {
                            ConnectionStatus.DISCONNECTED -> Icons.Default.BluetoothDisabled
                            ConnectionStatus.SEARCHING -> Icons.Default.BluetoothSearching
                            ConnectionStatus.CONNECTING -> Icons.Default.Bluetooth
                            ConnectionStatus.CONNECTED -> Icons.Default.BluetoothConnected
                        },
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = when (connectionStatus) {
                            ConnectionStatus.DISCONNECTED -> Color.Gray
                            ConnectionStatus.SEARCHING -> BattleOrange
                            ConnectionStatus.CONNECTING -> BattleBlue
                            ConnectionStatus.CONNECTED -> BattleGreen
                        }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = when (connectionStatus) {
                            ConnectionStatus.DISCONNECTED -> "Bluetooth Disconnected"
                            ConnectionStatus.SEARCHING -> "Searching for devices..."
                            ConnectionStatus.CONNECTING -> "Connecting..."
                            ConnectionStatus.CONNECTED -> "Connected Successfully!"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = when (connectionStatus) {
                            ConnectionStatus.DISCONNECTED -> "Ready to connect with nearby players"
                            ConnectionStatus.SEARCHING -> "Looking for Battle Arena players nearby"
                            ConnectionStatus.CONNECTING -> "Establishing connection with selected device"
                            ConnectionStatus.CONNECTED -> "You can now start a multiplayer battle"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Connection Options
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { showCreateRoom = true },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BattleBlue
                    ),
                    enabled = connectionStatus != ConnectionStatus.SEARCHING
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CREATE ROOM")
                }
                
                Button(
                    onClick = { showJoinRoom = true },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BattleGreen
                    ),
                    enabled = connectionStatus != ConnectionStatus.SEARCHING
                ) {
                    Icon(Icons.Default.Login, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("JOIN ROOM")
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Device Discovery
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Black.copy(alpha = 0.4f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Nearby Devices",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        
                        Button(
                            onClick = { 
                                permissionHandler.requestBluetoothPermissions(
                                    onGranted = {
                                        isScanning = true
                                    },
                                    onDenied = {
                                        showPermissionDialog = true
                                    }
                                )
                            },
                            enabled = !isScanning,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BattleOrange
                            )
                        ) {
                            if (isScanning) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Icon(Icons.Default.Search, contentDescription = null)
                            }
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (isScanning) "SCANNING..." else "SCAN")
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    if (discoveredDevices.isEmpty() && !isScanning) {
                        Text(
                            text = "No devices found. Tap SCAN to discover nearby Battle Arena players.",
                            color = Color.Gray,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.height(200.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(discoveredDevices) { device ->
                                DeviceCard(
                                    device = device,
                                    isSelected = selectedDevice?.address == device.address,
                                    onClick = { 
                                        selectedDevice = device
                                        connectionStatus = ConnectionStatus.CONNECTING
                                    }
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Status Text
            Text(
                text = when (connectionStatus) {
                    ConnectionStatus.DISCONNECTED -> "Select a device to connect"
                    ConnectionStatus.SEARCHING -> "Searching for devices..."
                    ConnectionStatus.CONNECTING -> "Connecting..."
                    ConnectionStatus.CONNECTED -> "Connected! Ready to battle."
                },
                color = when (connectionStatus) {
                    ConnectionStatus.CONNECTED -> BattleGreen
                    ConnectionStatus.SEARCHING, ConnectionStatus.CONNECTING -> BattleOrange
                    else -> Color.Gray
                },
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
    
    // Create Room Dialog
    if (showCreateRoom) {
        AlertDialog(
            onDismissRequest = { showCreateRoom = false },
            title = {
                Text(
                    text = "Create Battle Room",
                    color = Color.White
                )
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = playerName,
                        onValueChange = { 
                            playerName = it
                            nameError = if (it.isBlank()) "Name is required" else ""
                        },
                        label = { Text("Your Name") },
                        placeholder = { Text("Enter your battle name...") },
                        singleLine = true,
                        isError = nameError.isNotEmpty(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )
                    if (nameError.isNotEmpty()) {
                        Text(
                            text = nameError,
                            color = BattleRed,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "Room Code: ${generateRoomCode()}",
                        color = BattleGreen,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Share this code with your friend to join",
                        color = Color.Gray,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (playerName.isNotBlank()) {
                            connectionStatus = ConnectionStatus.CONNECTED
                            showCreateRoom = false
                            val updatedGameState = gameState.copy(
                                gameMode = GameMode.BLUETOOTH_MULTIPLAYER,
                                connectionStatus = ConnectionStatus.CONNECTED
                            )
                            onConnectionEstablished(updatedGameState)
                        } else {
                            nameError = "Name is required"
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BattleBlue
                    )
                ) {
                    Text("CREATE ROOM")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateRoom = false }) {
                    Text("CANCEL", color = Color.Gray)
                }
            },
            containerColor = BattleDarkGray
        )
    }
    
    // Join Room Dialog
    if (showJoinRoom) {
        AlertDialog(
            onDismissRequest = { showJoinRoom = false },
            title = {
                Text(
                    text = "Join Battle Room",
                    color = Color.White
                )
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = playerName,
                        onValueChange = { 
                            playerName = it
                            nameError = if (it.isBlank()) "Name is required" else ""
                        },
                        label = { Text("Your Name") },
                        placeholder = { Text("Enter your battle name...") },
                        singleLine = true,
                        isError = nameError.isNotEmpty(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )
                    if (nameError.isNotEmpty()) {
                        Text(
                            text = nameError,
                            color = BattleRed,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    OutlinedTextField(
                        value = roomCode,
                        onValueChange = { 
                            roomCode = it.uppercase()
                            roomCodeError = if (it.length != 6) "Room code must be 6 characters" else ""
                        },
                        label = { Text("Room Code") },
                        placeholder = { Text("Enter 6-digit code...") },
                        singleLine = true,
                        isError = roomCodeError.isNotEmpty(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )
                    if (roomCodeError.isNotEmpty()) {
                        Text(
                            text = roomCodeError,
                            color = BattleRed,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        var hasError = false
                        if (playerName.isBlank()) {
                            nameError = "Name is required"
                            hasError = true
                        }
                        if (roomCode.length != 6) {
                            roomCodeError = "Room code must be 6 characters"
                            hasError = true
                        }
                        
                        if (!hasError) {
                            connectionStatus = ConnectionStatus.CONNECTED
                            showJoinRoom = false
                            val updatedGameState = gameState.copy(
                                gameMode = GameMode.BLUETOOTH_MULTIPLAYER,
                                connectionStatus = ConnectionStatus.CONNECTED
                            )
                            onConnectionEstablished(updatedGameState)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BattleGreen
                    )
                ) {
                    Text("JOIN ROOM")
                }
            },
            dismissButton = {
                TextButton(onClick = { showJoinRoom = false }) {
                    Text("CANCEL", color = Color.Gray)
                }
            },
            containerColor = BattleDarkGray
        )
    }
    
    // Permission Denied Dialog
    if (showPermissionDialog) {
        AlertDialog(
            onDismissRequest = { showPermissionDialog = false },
            title = {
                Text(
                    text = "Bluetooth Permission Required",
                    color = Color.White
                )
            },
            text = {
                Text(
                    text = "Battle Arena needs Bluetooth permissions to connect with nearby players. Please grant the permissions in your device settings.",
                    color = Color.Gray
                )
            },
            confirmButton = {
                Button(
                    onClick = { showPermissionDialog = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BattleBlue
                    )
                ) {
                    Text("OK")
                }
            },
            containerColor = BattleDarkGray
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DeviceCard(
    device: BluetoothDevice,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) BattleBlue.copy(alpha = 0.3f) 
                           else Color.Gray.copy(alpha = 0.2f)
        ),
        border = if (isSelected) CardDefaults.outlinedCardBorder() else null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Smartphone,
                contentDescription = null,
                tint = if (isSelected) BattleBlue else Color.Gray,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = device.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = device.address,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Connected",
                tint = BattleGreen,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

private fun generateRoomCode(): String {
    val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
    return (1..6).map { chars.random() }.joinToString("")
}
