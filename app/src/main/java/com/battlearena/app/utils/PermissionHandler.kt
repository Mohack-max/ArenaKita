package com.battlearena.app.utils

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat

/**
 * Utility class to handle runtime permissions for Bluetooth functionality
 * Handles both legacy (Android 11 and below) and modern (Android 12+) permissions
 */
class PermissionHandler(private val activity: ComponentActivity) {
    
    private var onPermissionsGranted: (() -> Unit)? = null
    private var onPermissionsDenied: (() -> Unit)? = null
    
    private val permissionLauncher = activity.registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.values.all { it }
        if (allGranted) {
            onPermissionsGranted?.invoke()
        } else {
            onPermissionsDenied?.invoke()
        }
    }
    
    /**
     * Get required Bluetooth permissions based on Android version
     */
    private fun getRequiredBluetoothPermissions(): Array<String> {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // Android 12 and above
            arrayOf(
                Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.BLUETOOTH_SCAN,
                Manifest.permission.BLUETOOTH_ADVERTISE
            )
        } else {
            // Android 11 and below
            arrayOf(
                Manifest.permission.BLUETOOTH,
                Manifest.permission.BLUETOOTH_ADMIN,
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        }
    }
    
    /**
     * Check if all required Bluetooth permissions are granted
     */
    fun hasBluetoothPermissions(): Boolean {
        val permissions = getRequiredBluetoothPermissions()
        return permissions.all { permission ->
            ContextCompat.checkSelfPermission(
                activity,
                permission
            ) == PackageManager.PERMISSION_GRANTED
        }
    }
    
    /**
     * Request Bluetooth permissions with callbacks
     */
    fun requestBluetoothPermissions(
        onGranted: () -> Unit,
        onDenied: () -> Unit
    ) {
        onPermissionsGranted = onGranted
        onPermissionsDenied = onDenied
        
        if (hasBluetoothPermissions()) {
            onGranted()
        } else {
            val permissions = getRequiredBluetoothPermissions()
            permissionLauncher.launch(permissions)
        }
    }
    
    /**
     * Check if Bluetooth is supported on this device
     */
    fun isBluetoothSupported(context: Context): Boolean {
        return context.packageManager.hasSystemFeature(PackageManager.FEATURE_BLUETOOTH)
    }
}
