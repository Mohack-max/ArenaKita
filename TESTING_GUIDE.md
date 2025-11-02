# Battle Arena - Testing Guide

## Quick Start Testing

### Prerequisites
- 2 Android devices (API 24+) OR 1 device + 1 emulator
- Bluetooth enabled on both devices
- APK installed on both devices

---

## Test Scenarios

### ✅ Test 1: Single Player Mode
**Steps:**
1. Launch the app
2. Select "Single Player" mode
3. Tap "START BATTLE"
4. Choose a fighter (e.g., "Blaze Fighter")
5. Enter a player name
6. Tap "CONFIRM SELECTION"
7. Choose a weapon (e.g., "Plasma Rifle")
8. Tap "ENTER BATTLE"
9. Watch the auto-battle simulation

**Expected Result:**
- Battle starts automatically
- Health bars decrease
- Battle log shows actions
- Winner is declared when one player reaches 0 HP

---

### ✅ Test 2: Bluetooth Permissions
**Steps:**
1. Launch the app (first time)
2. Select "Bluetooth Multiplayer"
3. Tap "SCAN" button
4. System should request Bluetooth permissions

**Expected Result:**
- Permission dialog appears
- After granting, device scan begins
- Paired devices appear in the list

---

### ✅ Test 3: Create Room (Host)
**Device A Steps:**
1. Launch the app
2. Select "Bluetooth Multiplayer"
3. Tap "CREATE ROOM"
4. Enter player name (e.g., "Player1")
5. Note the 6-digit room code
6. Tap "CREATE ROOM"

**Expected Result:**
- Connection status shows "Searching"
- Room code is displayed
- App waits for opponent

---

### ✅ Test 4: Join Room (Client)
**Device B Steps:**
1. Launch the app
2. Select "Bluetooth Multiplayer"
3. Tap "JOIN ROOM"
4. Enter player name (e.g., "Player2")
5. Enter the room code from Device A
6. Tap "JOIN ROOM"

**Expected Result:**
- Connection status shows "Connecting" then "Connected"
- Both devices navigate to player selection
- Multiplayer game begins

---

### ✅ Test 5: Device Scan & Connect
**Steps:**
1. Enable Bluetooth on both devices
2. Pair devices in system settings (optional)
3. Launch app on Device A
4. Select "Bluetooth Multiplayer"
5. Tap "SCAN"
6. Grant permissions if requested
7. Wait for Device B to appear in list
8. Tap on Device B
9. Connection should establish

**Expected Result:**
- Devices appear in the list
- Tapping a device initiates connection
- Status changes to "Connected"

---

### ✅ Test 6: Weapon Filtering
**Steps:**
1. Start any game mode
2. Select a fighter
3. On weapon selection screen, tap filter chips:
   - "All" - shows all weapons
   - "Rifle" - shows only assault rifles
   - "Pistol" - shows only pistols
   - "Sniper" - shows only sniper rifles

**Expected Result:**
- Weapon list updates based on filter
- Correct weapons are shown for each category

---

### ✅ Test 7: Input Validation
**Steps:**
1. Select a fighter
2. Try to confirm without entering a name
3. Try to join a room with invalid code

**Expected Result:**
- Error messages appear in red
- Buttons are disabled until valid input
- Clear validation feedback

---

### ✅ Test 8: Navigation
**Steps:**
1. Navigate through all screens:
   - Home → Player Selection → Back
   - Home → Bluetooth → Back
   - Complete flow: Home → Player → Weapon → Battle → Home

**Expected Result:**
- Back button works on all screens
- No crashes or navigation errors
- State is preserved during navigation

---

### ✅ Test 9: Battle Animations
**Steps:**
1. Start a battle (any mode)
2. Observe the battle arena

**Expected Result:**
- Player avatars scale when attacking
- Health bars animate smoothly
- Battle log updates in real-time
- Timer counts down
- Winner screen appears at end

---

### ✅ Test 10: Permission Denial
**Steps:**
1. Fresh install the app
2. Select "Bluetooth Multiplayer"
3. Tap "SCAN"
4. Deny Bluetooth permissions
5. Observe the behavior

**Expected Result:**
- Permission dialog appears
- If denied, a friendly error dialog shows
- User can retry or go back
- App doesn't crash

---

## Common Issues & Solutions

### Issue: "Bluetooth Permission Required" dialog keeps appearing
**Solution:** Go to device Settings → Apps → Battle Arena → Permissions → Enable all Bluetooth permissions

### Issue: Devices not appearing in scan
**Solution:** 
- Ensure Bluetooth is enabled on both devices
- Try pairing devices in system settings first
- Grant location permissions on Android 11 and below

### Issue: Connection fails
**Solution:**
- Ensure both devices are within Bluetooth range (~10 meters)
- Restart Bluetooth on both devices
- Try the "Create Room" / "Join Room" method instead

### Issue: App crashes on launch
**Solution:**
- Check Android version (must be 7.0+)
- Reinstall the APK
- Clear app data in settings

---

## Performance Testing

### Battery Usage
- Monitor battery drain during Bluetooth gameplay
- Expected: Moderate drain due to Bluetooth active scanning

### Memory Usage
- Check memory consumption in Android Studio Profiler
- Expected: ~50-100 MB RAM usage

### Bluetooth Range
- Test connection stability at various distances
- Expected: Stable up to 10 meters in open space

---

## Regression Testing Checklist

After any code changes, verify:
- [ ] App builds successfully
- [ ] APK installs without errors
- [ ] All 5 screens load correctly
- [ ] Bluetooth permissions are requested
- [ ] Device scan works
- [ ] Create/Join room works
- [ ] Battle simulation runs
- [ ] Navigation works
- [ ] No crashes or ANRs

---

## Automated Testing (Future)

### Unit Tests
```kotlin
// Example test cases to implement
- BluetoothManager connection logic
- Permission handler state management
- Game state updates
- Navigation flow
```

### UI Tests (Espresso)
```kotlin
// Example UI test cases
- Screen navigation
- Button clicks
- Text input validation
- List scrolling
```

---

## Bug Reporting Template

When reporting bugs, include:
1. **Device:** Model and Android version
2. **Steps to reproduce:** Detailed steps
3. **Expected result:** What should happen
4. **Actual result:** What actually happened
5. **Screenshots/Logs:** If available
6. **Frequency:** Always, sometimes, rarely

---

## Test Results Log

| Test Case | Status | Date | Tester | Notes |
|-----------|--------|------|--------|-------|
| Single Player | ⏳ Pending | - | - | - |
| Bluetooth Permissions | ⏳ Pending | - | - | - |
| Create Room | ⏳ Pending | - | - | - |
| Join Room | ⏳ Pending | - | - | - |
| Device Scan | ⏳ Pending | - | - | - |
| Weapon Filtering | ⏳ Pending | - | - | - |
| Input Validation | ⏳ Pending | - | - | - |
| Navigation | ⏳ Pending | - | - | - |
| Battle Animations | ⏳ Pending | - | - | - |
| Permission Denial | ⏳ Pending | - | - | - |

---

**Happy Testing! 🎮**
