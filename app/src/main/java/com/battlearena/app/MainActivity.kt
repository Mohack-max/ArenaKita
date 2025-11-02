package com.battlearena.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.battlearena.app.navigation.BattleArenaNavigation
import com.battlearena.app.ui.theme.BattleArenaAppTheme
import com.battlearena.app.utils.PermissionHandler

/**
 * Main Activity - Entry point of the Battle Arena App
 * This activity sets up the Jetpack Compose UI, navigation, and permission handling
 */
class MainActivity : ComponentActivity() {
    
    private lateinit var permissionHandler: PermissionHandler
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize permission handler
        permissionHandler = PermissionHandler(this)
        
        setContent {
            BattleArenaAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BattleArenaNavigation(permissionHandler = permissionHandler)
                }
            }
        }
    }
}
