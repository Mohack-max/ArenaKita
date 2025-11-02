#!/usr/bin/env python3
"""
Battle Arena App - Visual Screen Mockup Generator
Creates realistic PNG images of all app screens for presentation
"""

try:
    from PIL import Image, ImageDraw, ImageFont
    import os
    import math

    # Battle Arena Color Scheme
    COLORS = {
        'battle_red': '#E53E3E',
        'battle_blue': '#3182CE',
        'battle_green': '#38A169',
        'battle_orange': '#DD6B20',
        'battle_gray': '#4A5568',
        'battle_dark_gray': '#2D3748',
        'black': '#000000',
        'white': '#FFFFFF',
        'dark_bg': '#1A1A1A',
        'card_bg': '#2D2D2D'
    }

    def hex_to_rgb(hex_color):
        """Convert hex color to RGB tuple"""
        hex_color = hex_color.lstrip('#')
        return tuple(int(hex_color[i:i+2], 16) for i in (0, 2, 4))

    def create_phone_frame(width, height):
        """Create a phone frame"""
        img = Image.new('RGB', (width, height), hex_to_rgb(COLORS['dark_bg']))
        draw = ImageDraw.Draw(img)

        # Phone border
        border_color = hex_to_rgb(COLORS['battle_gray'])
        draw.rectangle([0, 0, width-1, height-1], outline=border_color, width=3)

        # Screen area (inner rectangle)
        screen_x1, screen_y1 = 10, 30
        screen_x2, screen_y2 = width-10, height-40
        draw.rectangle([screen_x1, screen_y1, screen_x2, screen_y2],
                      fill=hex_to_rgb(COLORS['black']), outline=None)

        # Status bar
        status_bar_height = 25
        draw.rectangle([screen_x1, screen_y1, screen_x2, screen_y1 + status_bar_height],
                      fill=hex_to_rgb(COLORS['battle_dark_gray']), outline=None)

        return img, draw, (screen_x1, screen_y1, screen_x2, screen_y2)

    def draw_text_centered(draw, text, x, y, font, color):
        """Draw text centered at position"""
        bbox = draw.textbbox((0, 0), text, font=font)
        text_width = bbox[2] - bbox[0]
        text_height = bbox[3] - bbox[1]
        draw.text((x - text_width//2, y - text_height//2), text, fill=color, font=font)

    def create_home_screen():
        """Create Home Screen visual"""
        width, height = 400, 700
        img, draw, screen = create_phone_frame(width, height)

        # Title area
        title_y = screen[1] + 80
        draw_text_centered(draw, "⚔️", screen[0] + 200, title_y, get_font(40, bold=True), hex_to_rgb(COLORS['battle_red']))
        draw_text_centered(draw, "BATTLE ARENA", screen[0] + 200, title_y + 50, get_font(24, bold=True), hex_to_rgb(COLORS['white']))
        draw_text_centered(draw, "Ultimate Fighting Experience", screen[0] + 200, title_y + 90, get_font(14), hex_to_rgb(COLORS['battle_gray']))

        # Game mode selection area
        mode_y = title_y + 150
        draw.rectangle([screen[0] + 20, mode_y, screen[2] - 20, mode_y + 140],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=None)

        # Mode options
        modes = [
            ("🔵 Single Player", "Practice against AI opponents"),
            ("📶 Bluetooth Multiplayer", "Connect and fight with friends nearby"),
            ("👥 Local Multiplayer", "Share device with a friend")
        ]

        for i, (title, desc) in enumerate(modes):
            y_offset = mode_y + 20 + i * 40
            # Mode icon and title
            draw.text((screen[0] + 40, y_offset), title, fill=hex_to_rgb(COLORS['battle_blue']), font=get_font(14, bold=True))
            draw.text((screen[0] + 40, y_offset + 20), desc, fill=hex_to_rgb(COLORS['battle_gray']), font=get_font(12))

        # Buttons
        button_y = mode_y + 160
        # Start Battle button
        draw.rectangle([screen[0] + 20, button_y, screen[2] - 20, button_y + 50],
                      fill=hex_to_rgb(COLORS['battle_red']), outline=None)
        draw_text_centered(draw, "▶️ START BATTLE", screen[0] + 200, button_y + 25, get_font(16, bold=True), hex_to_rgb(COLORS['white']))

        # Settings button
        settings_y = button_y + 70
        draw.rectangle([screen[0] + 20, settings_y, screen[2] - 20, settings_y + 40],
                      fill=None, outline=hex_to_rgb(COLORS['white']), width=2)
        draw_text_centered(draw, "⚙️ SETTINGS", screen[0] + 200, settings_y + 20, get_font(14), hex_to_rgb(COLORS['white']))

        return img

    def create_player_selection_screen():
        """Create Player Selection Screen visual"""
        width, height = 400, 700
        img, draw, screen = create_phone_frame(width, height)

        # Top bar
        draw_text_centered(draw, "← Choose Your Fighter", screen[0] + 200, screen[1] + 40, get_font(16, bold=True), hex_to_rgb(COLORS['white']))

        # Player 1 card (selected)
        card1_y = screen[1] + 80
        draw.rectangle([screen[0] + 20, card1_y, screen[2] - 20, card1_y + 100],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=hex_to_rgb(COLORS['battle_blue']), width=3)

        # Player icon and info
        draw.text((screen[0] + 40, card1_y + 20), "👤 SHADOW WARRIOR", fill=hex_to_rgb(COLORS['white']), font=get_font(14, bold=True))
        draw.text((screen[0] + 40, card1_y + 40), "A stealthy fighter with enhanced speed...", fill=hex_to_rgb(COLORS['battle_gray']), font=get_font(10))

        # Stats
        stats_y = card1_y + 60
        stats = [("DMG:85", COLORS['battle_red']), ("SPD:95", COLORS['battle_green']), ("HP:100", COLORS['battle_blue'])]
        for i, (stat, color) in enumerate(stats):
            x = screen[0] + 60 + i * 80
            draw.text((x, stats_y), stat.split(':')[0], fill=hex_to_rgb(color), font=get_font(10, bold=True))
            draw.text((x, stats_y + 15), stat.split(':')[1], fill=hex_to_rgb(color), font=get_font(12, bold=True))

        # Special ability
        draw.text((screen[0] + 40, stats_y + 35), "⚡ Stealth Mode - Becomes invisible for 3s", fill=hex_to_rgb(COLORS['battle_orange']), font=get_font(10))

        # Selected indicator
        draw.text((screen[2] - 80, card1_y + 80), "✓ Selected", fill=hex_to_rgb(COLORS['battle_blue']), font=get_font(12, bold=True))

        # Player 2 card
        card2_y = card1_y + 120
        draw.rectangle([screen[0] + 20, card2_y, screen[2] - 20, card2_y + 100],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=None)

        draw.text((screen[0] + 40, card2_y + 20), "🛡️ HEAVY GUNNER", fill=hex_to_rgb(COLORS['white']), font=get_font(14, bold=True))
        draw.text((screen[0] + 40, card2_y + 40), "Tank-like character with high health...", fill=hex_to_rgb(COLORS['battle_gray']), font=get_font(10))

        # Confirm button
        confirm_y = card2_y + 120
        draw.rectangle([screen[0] + 20, confirm_y, screen[2] - 20, confirm_y + 50],
                      fill=hex_to_rgb(COLORS['battle_blue']), outline=None)
        draw_text_centered(draw, "Selected: SHADOW WARRIOR", screen[0] + 200, confirm_y + 15, get_font(12, bold=True), hex_to_rgb(COLORS['white']))
        draw_text_centered(draw, "CONFIRM SELECTION", screen[0] + 200, confirm_y + 35, get_font(14, bold=True), hex_to_rgb(COLORS['white']))

        return img

    def create_weapon_selection_screen():
        """Create Weapon Selection Screen visual"""
        width, height = 400, 700
        img, draw, screen = create_phone_frame(width, height)

        # Top bar
        draw_text_centered(draw, "← Choose Your Weapon", screen[0] + 200, screen[1] + 40, get_font(16, bold=True), hex_to_rgb(COLORS['white']))

        # Filter area
        filter_y = screen[1] + 80
        draw.rectangle([screen[0] + 20, filter_y, screen[2] - 20, filter_y + 40],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=None)
        draw.text((screen[0] + 40, filter_y + 20), "Filter by Type:", fill=hex_to_rgb(COLORS['white']), font=get_font(12, bold=True))
        draw.text((screen[0] + 200, filter_y + 20), "ALL  RIFLE  PISTOL  SNIPER  SHOTGUN  MELEE", fill=hex_to_rgb(COLORS['battle_blue']), font=get_font(10))

        # Weapon card (selected)
        weapon_y = filter_y + 60
        draw.rectangle([screen[0] + 20, weapon_y, screen[2] - 20, weapon_y + 100],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=hex_to_rgb(COLORS['battle_red']), width=3)

        draw.text((screen[0] + 40, weapon_y + 20), "🔫 AK-47 ASSAULT RIFLE", fill=hex_to_rgb(COLORS['white']), font=get_font(14, bold=True))
        draw.text((screen[0] + 40, weapon_y + 40), "Reliable automatic rifle with moderate...", fill=hex_to_rgb(COLORS['battle_gray']), font=get_font(10))

        # Weapon stats
        stats_y = weapon_y + 60
        weapon_stats = [("DMG:35", COLORS['battle_red']), ("RNG:300m", COLORS['battle_blue']), ("RATE:10/s", COLORS['battle_green'])]
        for i, (stat, color) in enumerate(weapon_stats):
            x = screen[0] + 60 + i * 90
            draw.text((x, stats_y), stat.split(':')[0], fill=hex_to_rgb(color), font=get_font(9, bold=True))
            draw.text((x, stats_y + 12), stat.split(':')[1], fill=hex_to_rgb(color), font=get_font(11, bold=True))

        draw.text((screen[2] - 80, weapon_y + 80), "✓ Selected", fill=hex_to_rgb(COLORS['battle_red']), font=get_font(12, bold=True))

        # Second weapon card
        weapon2_y = weapon_y + 120
        draw.rectangle([screen[0] + 20, weapon2_y, screen[2] - 20, weapon2_y + 80],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=None)

        draw.text((screen[0] + 40, weapon2_y + 20), "🔭 AWP SNIPER RIFLE", fill=hex_to_rgb(COLORS['white']), font=get_font(14, bold=True))
        draw.text((screen[0] + 40, weapon2_y + 40), "High-damage long-range rifle", fill=hex_to_rgb(COLORS['battle_gray']), font=get_font(10))

        # Enter battle button
        battle_y = weapon2_y + 100
        draw.rectangle([screen[0] + 20, battle_y, screen[2] - 20, battle_y + 50],
                      fill=hex_to_rgb(COLORS['battle_red']), outline=None)
        draw_text_centered(draw, "▶️ ENTER BATTLE", screen[0] + 200, battle_y + 25, get_font(16, bold=True), hex_to_rgb(COLORS['white']))

        return img

    def create_battle_screen():
        """Create Battle Arena Screen visual"""
        width, height = 400, 700
        img, draw, screen = create_phone_frame(width, height)

        # Battle HUD
        hud_y = screen[1] + 40
        draw.rectangle([screen[0] + 20, hud_y, screen[2] - 20, hud_y + 50],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=None)

        # HUD elements
        draw.text((screen[0] + 60, hud_y + 15), "TIME", fill=hex_to_rgb(COLORS['battle_gray']), font=get_font(10))
        draw.text((screen[0] + 60, hud_y + 30), "2:45", fill=hex_to_rgb(COLORS['white']), font=get_font(16, bold=True))

        draw.text((screen[0] + 150, hud_y + 15), "ROUND", fill=hex_to_rgb(COLORS['battle_gray']), font=get_font(10))
        draw.text((screen[0] + 150, hud_y + 30), "1", fill=hex_to_rgb(COLORS['battle_orange']), font=get_font(16, bold=True))

        draw.text((screen[0] + 240, hud_y + 15), "SCORE", fill=hex_to_rgb(COLORS['battle_gray']), font=get_font(10))
        draw.text((screen[0] + 240, hud_y + 30), "85-45", fill=hex_to_rgb(COLORS['white']), font=get_font(14, bold=True))

        # Health bars area
        health_y = hud_y + 70
        draw.rectangle([screen[0] + 20, health_y, screen[2] - 20, health_y + 60],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=None)

        # Player health
        draw.text((screen[0] + 40, health_y + 15), "👤 PLAYER", fill=hex_to_rgb(COLORS['battle_blue']), font=get_font(12, bold=True))
        # Health bar background
        draw.rectangle([screen[0] + 40, health_y + 30, screen[0] + 160, health_y + 45],
                      fill=hex_to_rgb(COLORS['battle_gray']), outline=None)
        # Health bar fill (85%)
        draw.rectangle([screen[0] + 40, health_y + 30, screen[0] + 136, health_y + 45],
                      fill=hex_to_rgb(COLORS['battle_green']), outline=None)
        draw.text((screen[0] + 100, health_y + 50), "85/100 HP", fill=hex_to_rgb(COLORS['white']), font=get_font(10))

        # AI health
        draw.text((screen[2] - 140, health_y + 15), "🤖 AI OPPONENT", fill=hex_to_rgb(COLORS['battle_red']), font=get_font(12, bold=True))
        draw.rectangle([screen[2] - 160, health_y + 30, screen[2] - 40, health_y + 45],
                      fill=hex_to_rgb(COLORS['battle_gray']), outline=None)
        draw.rectangle([screen[2] - 160, health_y + 30, screen[2] - 88, health_y + 45],
                      fill=hex_to_rgb(COLORS['battle_red']), outline=None)
        draw.text((screen[2] - 100, health_y + 50), "45/100 HP", fill=hex_to_rgb(COLORS['white']), font=get_font(10))

        # Battle arena
        arena_y = health_y + 80
        draw.rectangle([screen[0] + 20, arena_y, screen[2] - 20, arena_y + 180],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=hex_to_rgb(COLORS['battle_gray']), width=2)

        # Battle area content
        draw_text_centered(draw, "⚔️ BATTLE ARENA", screen[0] + 200, arena_y + 30, get_font(16, bold=True), hex_to_rgb(COLORS['white']))

        # VS area
        vs_y = arena_y + 80
        draw.text((screen[0] + 80, vs_y), "👤 PLAYER", fill=hex_to_rgb(COLORS['battle_blue']), font=get_font(14, bold=True))
        draw_text_centered(draw, "⚔️ VS ⚔️", screen[0] + 200, vs_y + 20, get_font(20, bold=True), hex_to_rgb(COLORS['white']))
        draw.text((screen[2] - 140, vs_y), "🤖 AI OPPONENT", fill=hex_to_rgb(COLORS['battle_red']), font=get_font(14, bold=True))

        # Battle log
        log_y = arena_y + 200
        draw.rectangle([screen[0] + 20, log_y, screen[2] - 20, log_y + 40],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=None)
        draw.text((screen[0] + 40, log_y + 20), "⚡ Player attacks with AK-47 for 35 damage!", fill=hex_to_rgb(COLORS['battle_orange']), font=get_font(10))

        # Control buttons
        ctrl_y = log_y + 60
        # Pause button
        draw.rectangle([screen[0] + 20, ctrl_y, screen[0] + 110, ctrl_y + 35],
                      fill=hex_to_rgb(COLORS['battle_orange']), outline=None)
        draw.text((screen[0] + 75, ctrl_y + 17), "⏸️ PAUSE", fill=hex_to_rgb(COLORS['white']), font=get_font(12, bold=True))

        # Stop button
        draw.rectangle([screen[0] + 130, ctrl_y, screen[0] + 220, ctrl_y + 35],
                      fill=hex_to_rgb(COLORS['battle_red']), outline=None)
        draw.text((screen[0] + 175, ctrl_y + 17), "⏹️ STOP", fill=hex_to_rgb(COLORS['white']), font=get_font(12, bold=True))

        # Back button
        draw.rectangle([screen[0] + 240, ctrl_y, screen[2] - 20, ctrl_y + 35],
                      fill=None, outline=hex_to_rgb(COLORS['white']), width=2)
        draw.text((screen[0] + 295, ctrl_y + 17), "🔙 BACK TO MENU", fill=hex_to_rgb(COLORS['white']), font=get_font(10))

        return img

    def create_bluetooth_screen():
        """Create Bluetooth Connection Screen visual"""
        width, height = 400, 700
        img, draw, screen = create_phone_frame(width, height)

        # Top bar
        draw_text_centered(draw, "← Multiplayer Connection", screen[0] + 200, screen[1] + 40, get_font(16, bold=True), hex_to_rgb(COLORS['white']))

        # Connection status
        status_y = screen[1] + 80
        draw.rectangle([screen[0] + 20, status_y, screen[2] - 20, status_y + 60],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=None)

        draw.text((screen[0] + 40, status_y + 20), "📶 Bluetooth Connected!", fill=hex_to_rgb(COLORS['battle_green']), font=get_font(14, bold=True))
        draw.text((screen[0] + 40, status_y + 40), "Ready to connect with nearby players", fill=hex_to_rgb(COLORS['battle_gray']), font=get_font(10))

        # Action buttons
        btn_y = status_y + 80
        # Create room button
        draw.rectangle([screen[0] + 20, btn_y, screen[0] + 180, btn_y + 40],
                      fill=hex_to_rgb(COLORS['battle_blue']), outline=None)
        draw.text((screen[0] + 110, btn_y + 20), "➕ CREATE ROOM", fill=hex_to_rgb(COLORS['white']), font=get_font(12, bold=True))

        # Join room button
        draw.rectangle([screen[0] + 200, btn_y, screen[2] - 20, btn_y + 40],
                      fill=hex_to_rgb(COLORS['battle_green']), outline=None)
        draw.text((screen[0] + 290, btn_y + 20), "🔗 JOIN ROOM", fill=hex_to_rgb(COLORS['white']), font=get_font(12, bold=True))

        # Device list
        device_y = btn_y + 60
        draw.rectangle([screen[0] + 20, device_y, screen[2] - 20, device_y + 140],
                      fill=hex_to_rgb(COLORS['card_bg']), outline=None)

        draw.text((screen[0] + 40, device_y + 20), "Nearby Devices", fill=hex_to_rgb(COLORS['white']), font=get_font(14, bold=True))
        draw.text((screen[0] + 40, device_y + 40), "🔍 SCAN", fill=hex_to_rgb(COLORS['battle_blue']), font=get_font(12, bold=True))

        # Device entries
        devices = [
            ("📱 Alex's Phone", "✅ Available"),
            ("💻 Sarah's Tablet", "✅ Available"),
            ("🎮 Battle Player 1", "❌ Unavailable")
        ]

        for i, (name, status) in enumerate(devices):
            y_offset = device_y + 60 + i * 30
            draw.text((screen[0] + 60, y_offset), name, fill=hex_to_rgb(COLORS['white']), font=get_font(12))
            status_color = COLORS['battle_green'] if "Available" in status else COLORS['battle_red']
            draw.text((screen[2] - 100, y_offset), status, fill=hex_to_rgb(status_color), font=get_font(10))

        # Connect button
        connect_y = device_y + 160
        draw.rectangle([screen[0] + 20, connect_y, screen[2] - 20, connect_y + 45],
                      fill=hex_to_rgb(COLORS['battle_red']), outline=None)
        draw_text_centered(draw, "▶️ CONNECT & BATTLE", screen[0] + 200, connect_y + 22, get_font(14, bold=True), hex_to_rgb(COLORS['white']))

        return img

    def get_font(size, bold=False):
        """Get a font (fallback to default if not found)"""
        try:
            font_path = "arial.ttf" if not bold else "arialbd.ttf"
            return ImageFont.truetype(font_path, size)
        except (IOError, OSError):
            return ImageFont.load_default()

    def generate_all_screens():
        """Generate all screen images"""
        print("🎨 Generating Battle Arena app screen mockups...")

        screens = [
            ("home_screen", create_home_screen, "Home Screen - Main Menu"),
            ("player_selection", create_player_selection_screen, "Player Selection Screen"),
            ("weapon_selection", create_weapon_selection_screen, "Weapon Selection Screen"),
            ("battle_arena", create_battle_screen, "Battle Arena Screen"),
            ("bluetooth_connection", create_bluetooth_screen, "Bluetooth Connection Screen")
        ]

        generated_files = []

        for filename, create_func, description in screens:
            try:
                print(f"  Creating {description}...")
                img = create_func()
                output_path = f"{filename}.png"
                img.save(output_path)
                generated_files.append(output_path)
                print(f"    ✅ Saved: {output_path}")
            except Exception as e:
                print(f"    ❌ Error creating {filename}: {e}")

        return generated_files

    def main():
        """Main function to generate all screen images"""
        print("🚀 BATTLE ARENA APP - VISUAL SCREEN GENERATOR")
        print("=" * 60)
        print("Creating realistic PNG mockups of all app screens...")
        print()

        # Generate all screens
        generated_files = generate_all_screens()

        print()
        print("📊 GENERATION SUMMARY:")
        print("-" * 60)
        print(f"✅ Successfully generated: {len(generated_files)} screen mockups")
        print()

        if generated_files:
            print("🎯 Generated Files:")
            for file in generated_files:
                print(f"  • {file}")

            print()
            print("🎨 SCREEN DESCRIPTIONS:")
            print("-" * 60)
            print("1. HOME SCREEN - Main menu with game mode selection")
            print("2. PLAYER SELECTION - Character selection with stats")
            print("3. WEAPON SELECTION - Weapon selection with filtering")
            print("4. BATTLE ARENA - Real-time battle interface")
            print("5. BLUETOOTH CONNECTION - Multiplayer setup")
            print()
            print("🚀 Perfect for showing your teacher the complete app design!")
            print("💡 You can use these images in presentations, documentation, or reports.")
        else:
            print("❌ No images were generated. Please check the error messages above.")

    if __name__ == "__main__":
        main()

except ImportError:
    print("❌ PIL (Pillow) library not found!")
    print("Please install it with: pip install Pillow")
    print("Or: python -m pip install Pillow")
