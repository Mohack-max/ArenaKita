package com.battlearena.app.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import com.battlearena.app.R

/**
 * Data class representing a player character in the game
 */
data class Player(
    val id: Int,
    val name: String,
    val description: String,
    val health: Int = 100,
    val damage: Int,
    val speed: Int,
    val iconRes: Int, // <-- Corrected line
    val specialAbility: String
)


/**
 * Data class representing weapons available in the game
 */
data class Weapon(
    val id: Int,
    val name: String,
    val damage: Int,
    val range: Int,
    val fireRate: Int, // shots per second
    val ammo: Int,
    val description: String,
    val iconRes: Int, // Drawable resource ID
    val weaponType: WeaponType
)

/**
 * Enum for different weapon types
 */
enum class WeaponType {
    ASSAULT_RIFLE,
    SNIPER_RIFLE,
    PISTOL,
    SHOTGUN,
    GRENADE_LAUNCHER,
    MELEE
}

/**
 * Data class representing the current game state
 */
data class GameState(
    val player1: Player? = null,
    val player2: Player? = null,
    val selectedWeapon: Weapon? = null,
    val isGameStarted: Boolean = false,
    val gameMode: GameMode = GameMode.SINGLE_PLAYER,
    val connectionStatus: ConnectionStatus = ConnectionStatus.DISCONNECTED
)

/**
 * Enum for game modes
 */
enum class GameMode {
    SINGLE_PLAYER,
    BLUETOOTH_MULTIPLAYER,
    LOCAL_MULTIPLAYER
}

/**
 * Enum for connection status
 */
enum class ConnectionStatus {
    DISCONNECTED,
    SEARCHING,
    CONNECTING,
    CONNECTED
}

/**
 * Data class for battle statistics
 */
data class BattleStats(
    val player1Health: Int = 100,
    val player2Health: Int = 100,
    val player1Score: Int = 0,
    val player2Score: Int = 0,
    val roundNumber: Int = 1,
    val timeRemaining: Int = 180 // 3 minutes in seconds
)

/**
 * Static data for players - represents the list requirement
 */
object GameData {
    val players = listOf(
        Player(
            id = 1,
            name = "Red Warrior",
            description = "Balanced fighter with sword mastery. High damage and medium speed.",
            damage = 25,
            speed = 15,
            iconRes = R.drawable.fighter_warrior,
            specialAbility = "Sword Slash"
        ),
        Player(
            id = 2,
            name = "Shadow Ninja",
            description = "Stealth assassin with katana. Fast attacks and critical hits.",
            damage = 22,
            speed = 20,
            iconRes = R.drawable.fighter_ninja,
            specialAbility = "Shadow Strike"
        ),
        Player(
            id = 3,
            name = "Mystic Mage",
            description = "Magic caster with powerful spells. High damage but slow.",
            damage = 30,
            speed = 10,
            iconRes = R.drawable.fighter_mage,
            specialAbility = "Fireball"
        ),
        Player(
            id = 4,
            name = "Forest Archer",
            description = "Ranged specialist with bow. Medium damage, high speed.",
            damage = 20,
            speed = 18,
            iconRes = R.drawable.fighter_archer,
            specialAbility = "Arrow Rain"
        )
    )

    val weapons = listOf(
        Weapon(
            id = 1,
            name = "Plasma Rifle",
            damage = 40,
            range = 250,
            fireRate = 8,
            ammo = 25,
            description = "Rapid-fire energy weapon",
            iconRes = R.drawable.weapon_plasma_rifle,
            weaponType = WeaponType.ASSAULT_RIFLE
        ),
        Weapon(
            id = 2,
            name = "Neutron Sniper",
            damage = 120,
            range = 600,
            fireRate = 1,
            ammo = 8,
            description = "Long-range precision weapon",
            iconRes = R.drawable.weapon_neutron_sniper,
            weaponType = WeaponType.SNIPER_RIFLE
        ),
        Weapon(
            id = 3,
            name = "Laser Pistol",
            damage = 55,
            range = 150,
            fireRate = 4,
            ammo = 12,
            description = "Compact high-damage sidearm",
            iconRes = R.drawable.weapon_laser_pistol,
            weaponType = WeaponType.PISTOL
        ),
        Weapon(
            id = 4,
            name = "Pulse Shotgun",
            damage = 90,
            range = 60,
            fireRate = 2,
            ammo = 6,
            description = "Close-range energy spread",
            iconRes = R.drawable.weapon_pulse_shotgun,
            weaponType = WeaponType.SHOTGUN
        ),
        Weapon(
            id = 5,
            name = "Quantum Launcher",
            damage = 140,
            range = 180,
            fireRate = 1,
            ammo = 5,
            description = "Explosive projectile weapon",
            iconRes = R.drawable.weapon_quantum_launcher,
            weaponType = WeaponType.GRENADE_LAUNCHER
        ),
        Weapon(
            id = 6,
            name = "Energy Blade",
            damage = 70,
            range = 10,
            fireRate = 6,
            ammo = 999,
            description = "Close-combat melee weapon",
            iconRes = R.drawable.weapon_energy_blade,
            weaponType = WeaponType.MELEE
        ),
        Weapon(
            id = 7,
            name = "Railgun",
            damage = 110,
            range = 400,
            fireRate = 2,
            ammo = 10,
            description = "High-velocity piercing shots",
            iconRes = R.drawable.weapon_plasma_rifle,
            weaponType = WeaponType.SNIPER_RIFLE
        ),
        Weapon(
            id = 8,
            name = "Auto Blaster",
            damage = 35,
            range = 200,
            fireRate = 12,
            ammo = 30,
            description = "Fast automatic fire",
            iconRes = R.drawable.weapon_auto_blaster,
            weaponType = WeaponType.ASSAULT_RIFLE
        )
    )
}
