package com.battlearena.app.data

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothServerSocket
import android.bluetooth.BluetoothSocket
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.util.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BluetoothManager {
    private val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()
    private var socket: BluetoothSocket? = null
    private var serverSocket: BluetoothServerSocket? = null
    private var outputStream: OutputStream? = null
    private var inputStream: InputStream? = null

    private val _connectionStatus = MutableStateFlow(ConnectionStatus.DISCONNECTED)
    val connectionStatus: StateFlow<ConnectionStatus> = _connectionStatus

    private val _discoveredDevices = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    val discoveredDevices: StateFlow<List<BluetoothDevice>> = _discoveredDevices

    private val uuid: UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB") // Standard SPP UUID
    private val APP_NAME = "BattleArena"

    fun isBluetoothAvailable(): Boolean {
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled
    }

    fun getPairedDevices(): List<BluetoothDevice> {
        return try {
            bluetoothAdapter?.bondedDevices?.toList() ?: emptyList()
        } catch (e: SecurityException) {
            Log.e("BluetoothManager", "Permission denied for paired devices", e)
            emptyList()
        }
    }

    fun startDiscovery() {
        try {
            if (bluetoothAdapter?.isDiscovering == true) {
                bluetoothAdapter.cancelDiscovery()
            }
            bluetoothAdapter?.startDiscovery()
            _connectionStatus.value = ConnectionStatus.SEARCHING
            
            // Add paired devices to discovered list
            val paired = getPairedDevices()
            _discoveredDevices.value = paired
        } catch (e: SecurityException) {
            Log.e("BluetoothManager", "Permission denied for discovery", e)
            _connectionStatus.value = ConnectionStatus.DISCONNECTED
        }
    }

    fun startServer(onClientConnected: () -> Unit = {}) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                serverSocket = bluetoothAdapter?.listenUsingRfcommWithServiceRecord(APP_NAME, uuid)
                _connectionStatus.value = ConnectionStatus.SEARCHING
                
                socket = serverSocket?.accept() // Blocking call
                serverSocket?.close()
                
                outputStream = socket?.outputStream
                inputStream = socket?.inputStream
                _connectionStatus.value = ConnectionStatus.CONNECTED
                onClientConnected()
            } catch (e: IOException) {
                Log.e("BluetoothManager", "Server socket failed", e)
                _connectionStatus.value = ConnectionStatus.DISCONNECTED
            } catch (e: SecurityException) {
                Log.e("BluetoothManager", "Permission denied for server", e)
                _connectionStatus.value = ConnectionStatus.DISCONNECTED
            }
        }
    }

    fun connectToDevice(device: BluetoothDevice) {
        CoroutineScope(Dispatchers.IO).launch {
            _connectionStatus.value = ConnectionStatus.CONNECTING
            try {
                bluetoothAdapter?.cancelDiscovery()
                socket = device.createRfcommSocketToServiceRecord(uuid)
                socket?.connect()
                outputStream = socket?.outputStream
                inputStream = socket?.inputStream
                _connectionStatus.value = ConnectionStatus.CONNECTED
            } catch (e: IOException) {
                Log.e("BluetoothManager", "Connection failed", e)
                _connectionStatus.value = ConnectionStatus.DISCONNECTED
            } catch (e: SecurityException) {
                Log.e("BluetoothManager", "Permission denied for connection", e)
                _connectionStatus.value = ConnectionStatus.DISCONNECTED
            }
        }
    }

    fun sendBattleAction(action: String) {
        try {
            outputStream?.write(action.toByteArray())
        } catch (e: IOException) {
            Log.e("BluetoothManager", "Send failed", e)
        }
    }

    fun receiveBattleAction(): String? {
        try {
            val buffer = ByteArray(1024)
            val bytes = inputStream?.read(buffer)
            return if (bytes != null && bytes > 0) {
                String(buffer, 0, bytes)
            } else null
        } catch (e: IOException) {
            Log.e("BluetoothManager", "Receive failed", e)
            return null
        }
    }

    fun disconnect() {
        try {
            serverSocket?.close()
            socket?.close()
            serverSocket = null
            socket = null
            outputStream = null
            inputStream = null
            _connectionStatus.value = ConnectionStatus.DISCONNECTED
        } catch (e: IOException) {
            Log.e("BluetoothManager", "Disconnect failed", e)
        }
    }
}
