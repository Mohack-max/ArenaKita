package com.battlearena.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.battlearena.app.data.GameData
import com.battlearena.app.data.GameState

// Import your screen composables here. Assuming they are in the 'com.battlearena.app.ui.screens' package.
// You might need to adjust these imports based on your actual project structure.
import com.battlearena.app.ui.screens.BluetoothConnectionScreen
import com.battlearena.app.ui.screens.GameArenaScreen
import com.battlearena.app.ui.screens.ManualGameArenaScreen
import com.battlearena.app.ui.screens.HomeScreen
import com.battlearena.app.ui.screens.PlayerSelectionScreen
import com.battlearena.app.ui.screens.WeaponSelectionScreen


/**
 * Navigation routes for the app
 */
object Routes {
    const val HOME = "home"
    const val PLAYER_SELECTION = "player_selection"
    const val WEAPON_SELECTION = "weapon_selection"
    const val GAME_ARENA = "game_arena"
    const val BLUETOOTH_CONNECTION = "bluetooth_connection"
}

/**
 * Main navigation composable that handles navigation between screens
 */
@Composable
fun BattleArenaNavigation(
    navController: NavHostController = rememberNavController(),
    permissionHandler: com.battlearena.app.utils.PermissionHandler
) {
    // Shared game state across all screens
    var gameState by remember { mutableStateOf(GameState()) }

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToPlayerSelection = {
                    navController.navigate(Routes.PLAYER_SELECTION)
                },
                onNavigateToBluetoothConnection = {
                    navController.navigate(Routes.BLUETOOTH_CONNECTION)
                }
            )
        }

        composable(Routes.PLAYER_SELECTION) {
            PlayerSelectionScreen(
                gameState = gameState,
                onPlayerSelected = { selectedPlayer ->
                    gameState = gameState.copy(player1 = selectedPlayer)
                    navController.navigate(Routes.WEAPON_SELECTION)
                },
                onBackPressed = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.WEAPON_SELECTION) {
            WeaponSelectionScreen(
                gameState = gameState,
                onWeaponSelected = { selectedWeapon ->
                    gameState = gameState.copy(selectedWeapon = selectedWeapon)
                    navController.navigate(Routes.GAME_ARENA)
                },
                onBackPressed = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.GAME_ARENA) {
            ManualGameArenaScreen(
                gameState = gameState,
                onGameStateChanged = { updatedState ->
                    gameState = updatedState
                },
                onBackPressed = {
                    navController.popBackStack(Routes.HOME, inclusive = false)
                }
            )
        }

        composable(Routes.BLUETOOTH_CONNECTION) {
            BluetoothConnectionScreen(
                gameState = gameState,
                permissionHandler = permissionHandler,
                onConnectionEstablished = { updatedGameState: GameState -> // Type specified here
                    gameState = updatedGameState.copy(
                        player2 = GameData.players[1] // Set player2 to a default fighter for multiplayer
                    )
                    navController.navigate(Routes.PLAYER_SELECTION)
                },
                onBackPressed = {
                    navController.popBackStack()
                }
            )
        }

    }
}
