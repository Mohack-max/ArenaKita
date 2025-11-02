# Battle Arena - Android Fighting Game

A modern Android fighting game built with Jetpack Compose, featuring character selection, weapon customization, and multiplayer battles.

## 🎮 Features

- **5 Interactive Screens** with smooth navigation
- **6 Unique Fighters** with special abilities
- **6 Different Weapons** with realistic stats
- **Real-time Battle System** with animations
- **Bluetooth Multiplayer** (placeholder implementation)
- **Advanced State Management** with Jetpack Compose
- **Modern UI Design** with Material Design 3

## 📱 Screenshots

The app includes:
- Home screen with game mode selection
- Player selection with character stats
- Weapon selection with filtering
- Live battle arena with animations
- Bluetooth connection interface

## 🛠️ Technical Requirements

- **Android Studio**: Arctic Fox or later
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Kotlin**: 1.9.10+
- **Compose**: 2023.10.01

## 🚀 Quick Start

1. **Clone the project**:
   ```bash
   git clone [repository-url]
   cd BattleArenaApp
   ```

2. **Open in Android Studio**:
   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the BattleArenaApp folder

3. **Sync and Build**:
   - Wait for Gradle sync to complete
   - Build the project (Build → Make Project)

4. **Run the App**:
   - Connect an Android device or start an emulator
   - Click the Run button or press Shift+F10

## 📋 Assignment Requirements Met

✅ **Four Screens with Navigation**
- Home, Player Selection, Weapon Selection, Game Arena, Bluetooth Connection

✅ **Layout Design with Composables**
- Column, Row, Box, Card, Modifier extensively used

✅ **State Management**
- remember, mutableStateOf, complex state handling

✅ **List-based Screen**
- LazyColumn with data classes (Player, Weapon)

✅ **Navigation Between Screens**
- NavController with data passing

✅ **User Input Controls and Validation**
- TextField, Button, FilterChip with validation

## 🎯 How to Play

1. **Choose Game Mode**: Select single player or multiplayer
2. **Select Fighter**: Pick from 6 unique characters
3. **Choose Weapon**: Select your preferred weapon
4. **Battle**: Engage in real-time combat
5. **Win**: Defeat your opponent to claim victory!

## 🏗️ Project Structure

```
app/src/main/java/com/battlearena/app/
├── MainActivity.kt                 # Entry point
├── data/Models.kt                 # Data classes
├── navigation/Navigation.kt       # Navigation setup
├── ui/screens/                    # All screen composables
└── ui/theme/                      # App theming
```

## 🔧 Dependencies

- Jetpack Compose UI
- Navigation Compose
- Material Design 3
- Lifecycle ViewModel Compose
- Material Icons Extended

## 📖 Documentation

For detailed documentation, code explanations, and architecture details, see:
- `BATTLE_ARENA_DOCUMENTATION.md` - Complete technical documentation

## 🎨 Design Features

- **Dark Theme**: Battle-ready dark interface
- **Custom Colors**: Red, blue, green battle palette
- **Animations**: Smooth transitions and battle effects
- **Material Design 3**: Modern Android design principles

## 🔮 Future Enhancements

- Real Bluetooth multiplayer implementation
- Sound effects and music
- More characters and weapons
- Online multiplayer with servers
- Achievement system

## 📝 Assignment Context

This app was developed as part of an Android Development course assignment focusing on:
- Jetpack Compose fundamentals
- State management techniques
- Navigation implementation
- UI/UX design principles
- Mobile app architecture

## 🤝 Contributing

This is an educational project. Feel free to:
- Report bugs or issues
- Suggest new features
- Improve documentation
- Enhance the UI/UX

## 📄 License

This project is created for educational purposes as part of an Android Development course assignment.

---

**Developed with ❤️ using Android Studio and Jetpack Compose**
