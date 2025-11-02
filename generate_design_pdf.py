#!/usr/bin/env python3
"""
Battle Arena App - Screen Design PDF Generator
Creates a professional PDF showcasing all app screens with visual layouts
"""

import sys
import os
from reportlab.lib.pagesizes import letter, A4
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle, Image, PageBreak
from reportlab.lib.units import inch
from reportlab.lib.colors import colors, HexColor
from reportlab.graphics.shapes import Drawing, Rect, Circle, String
from reportlab.graphics import renderPDF

# Battle Arena Color Scheme
BATTLE_RED = HexColor('#E53E3E')
BATTLE_BLUE = HexColor('#3182CE')
BATTLE_GREEN = HexColor('#38A169')
BATTLE_ORANGE = HexColor('#DD6B20')
BATTLE_GRAY = HexColor('#4A5568')
BATTLE_DARK_GRAY = HexColor('#2D3748')

def create_phone_frame(x, y, width, height):
    """Create a phone frame visual"""
    d = Drawing(width, height)

    # Phone border
    d.add(Rect(x, y, width, height, fillColor=None, strokeColor=BATTLE_GRAY, strokeWidth=3))

    # Screen area (slightly smaller)
    screen_x, screen_y = x + 10, y + 30
    screen_width, screen_height = width - 20, height - 60
    d.add(Rect(screen_x, screen_y, screen_width, screen_height, fillColor=colors.white, strokeColor=None))

    # Status bar
    d.add(Rect(screen_x, screen_y, screen_width, 25, fillColor=BATTLE_DARK_GRAY, strokeColor=None))

    return d

def create_home_screen():
    """Create Home Screen visual"""
    d = Drawing(400, 600)

    # Background gradient (simulated)
    d.add(Rect(0, 0, 400, 600, fillColor=BATTLE_DARK_GRAY, strokeColor=None))

    # Title area
    d.add(Rect(20, 520, 360, 60, fillColor=colors.black, strokeColor=BATTLE_RED, strokeWidth=2))
    # Logo area would be here

    # Game mode selection
    d.add(Rect(20, 380, 360, 120, fillColor=colors.Color(0.1, 0.1, 0.1, 0.8), strokeColor=None))

    # Buttons
    d.add(Rect(20, 300, 360, 50, fillColor=BATTLE_RED, strokeColor=None))
    d.add(Rect(20, 240, 360, 40, fillColor=None, strokeColor=colors.white, strokeWidth=2))

    return d

def create_player_selection_screen():
    """Create Player Selection Screen visual"""
    d = Drawing(400, 600)

    # Background
    d.add(Rect(0, 0, 400, 600, fillColor=BATTLE_DARK_GRAY, strokeColor=None))

    # Top bar
    d.add(Rect(0, 550, 400, 50, fillColor=colors.Color(0, 0, 0, 0.8), strokeColor=None))

    # Player cards
    # Player 1 card
    d.add(Rect(20, 420, 360, 100, fillColor=colors.Color(0, 0, 0, 0.8), strokeColor=BATTLE_BLUE, strokeWidth=2))
    # Player 2 card
    d.add(Rect(20, 300, 360, 100, fillColor=colors.Color(0, 0, 0, 0.6), strokeColor=None))

    # Selection button
    d.add(Rect(20, 200, 360, 60, fillColor=BATTLE_BLUE, strokeColor=None))

    return d

def create_weapon_selection_screen():
    """Create Weapon Selection Screen visual"""
    d = Drawing(400, 600)

    # Background
    d.add(Rect(0, 0, 400, 600, fillColor=BATTLE_DARK_GRAY, strokeColor=None))

    # Top bar
    d.add(Rect(0, 550, 400, 50, fillColor=colors.Color(0, 0, 0, 0.8), strokeColor=None))

    # Filter area
    d.add(Rect(20, 480, 360, 50, fillColor=colors.Color(0, 0, 0, 0.6), strokeColor=None))

    # Weapon cards
    # Weapon 1 card
    d.add(Rect(20, 350, 360, 100, fillColor=colors.Color(0, 0, 0, 0.8), strokeColor=BATTLE_RED, strokeWidth=2))
    # Weapon 2 card
    d.add(Rect(20, 230, 360, 100, fillColor=colors.Color(0, 0, 0, 0.6), strokeColor=None))

    # Action button
    d.add(Rect(20, 140, 360, 60, fillColor=BATTLE_RED, strokeColor=None))

    return d

def create_battle_screen():
    """Create Battle Arena Screen visual"""
    d = Drawing(400, 600)

    # Background
    d.add(Rect(0, 0, 400, 600, fillColor=colors.black, strokeColor=None))

    # HUD area
    d.add(Rect(20, 520, 360, 60, fillColor=colors.Color(0, 0, 0, 0.8), strokeColor=None))

    # Health bars area
    d.add(Rect(20, 420, 360, 80, fillColor=colors.Color(0, 0, 0, 0.6), strokeColor=None))

    # Battle arena
    d.add(Rect(20, 200, 360, 200, fillColor=colors.Color(0.2, 0.2, 0.2, 0.8), strokeColor=colors.gray, strokeWidth=2))

    # Battle log area
    d.add(Rect(20, 120, 360, 60, fillColor=colors.Color(0.3, 0.3, 0.3, 0.6), strokeColor=None))

    # Control buttons
    d.add(Rect(20, 20, 110, 40, fillColor=BATTLE_ORANGE, strokeColor=None))
    d.add(Rect(150, 20, 100, 40, fillColor=BATTLE_RED, strokeColor=None))
    d.add(Rect(270, 20, 110, 40, fillColor=None, strokeColor=colors.white, strokeWidth=2))

    return d

def create_bluetooth_screen():
    """Create Bluetooth Connection Screen visual"""
    d = Drawing(400, 600)

    # Background
    d.add(Rect(0, 0, 400, 600, fillColor=BATTLE_DARK_GRAY, strokeColor=None))

    # Top bar
    d.add(Rect(0, 550, 400, 50, fillColor=colors.Color(0, 0, 0, 0.8), strokeColor=None))

    # Connection status
    d.add(Rect(20, 480, 360, 60, fillColor=colors.Color(0, 0, 0, 0.6), strokeColor=None))

    # Action buttons
    d.add(Rect(20, 410, 170, 50, fillColor=BATTLE_BLUE, strokeColor=None))
    d.add(Rect(210, 410, 170, 50, fillColor=BATTLE_GREEN, strokeColor=None))

    # Device list
    d.add(Rect(20, 250, 360, 140, fillColor=colors.Color(0, 0, 0, 0.4), strokeColor=None))

    # Connect button
    d.add(Rect(20, 180, 360, 50, fillColor=BATTLE_RED, strokeColor=None))

    return d

def generate_pdf():
    """Generate the complete PDF document"""
    # Create PDF document
    pdf_file = "BattleArena_App_Designs.pdf"
    doc = SimpleDocTemplate(pdf_file, pagesize=A4)
    styles = getSampleStyleSheet()

    # Custom styles
    title_style = ParagraphStyle(
        'CustomTitle',
        parent=styles['Title'],
        fontSize=24,
        textColor=BATTLE_RED,
        spaceAfter=20
    )

    heading_style = ParagraphStyle(
        'CustomHeading',
        parent=styles['Heading1'],
        fontSize=18,
        textColor=BATTLE_BLUE,
        spaceAfter=15
    )

    content_style = ParagraphStyle(
        'Content',
        parent=styles['Normal'],
        fontSize=12,
        textColor=colors.black,
        spaceAfter=10
    )

    # Content elements
    elements = []

    # Title page
    elements.append(Paragraph("BATTLE ARENA APP", title_style))
    elements.append(Paragraph("Screen Designs & User Interface", heading_style))
    elements.append(Paragraph("Android Development Assignment - Jetpack Compose Implementation", content_style))
    elements.append(Paragraph("This document showcases the visual design and layout of all application screens.", content_style))
    elements.append(Spacer(1, 20))

    # Screen 1: Home Screen
    elements.append(PageBreak())
    elements.append(Paragraph("1. HOME SCREEN - Main Menu", heading_style))
    elements.append(Paragraph("Primary navigation screen with game mode selection and branding.", content_style))

    # Add visual representation
    home_drawing = create_home_screen()
    elements.append(home_drawing)
    elements.append(Spacer(1, 10))

    # Screen details
    elements.append(Paragraph("Design Features:", ParagraphStyle('Feature', parent=content_style, fontSize=11, textColor=BATTLE_ORANGE)))
    elements.append(Paragraph("• Dark gradient background (black to gray)", content_style))
    elements.append(Paragraph("• Battle Arena branding with logo and tagline", content_style))
    elements.append(Paragraph("• Interactive game mode selection cards", content_style))
    elements.append(Paragraph("• Primary action button (red) and secondary settings button", content_style))
    elements.append(Paragraph("• Footer with version information", content_style))

    # Screen 2: Player Selection
    elements.append(PageBreak())
    elements.append(Paragraph("2. PLAYER SELECTION SCREEN", heading_style))
    elements.append(Paragraph("Character selection interface with detailed player statistics.", content_style))

    player_drawing = create_player_selection_screen()
    elements.append(player_drawing)
    elements.append(Spacer(1, 10))

    elements.append(Paragraph("Design Features:", ParagraphStyle('Feature', parent=content_style, fontSize=11, textColor=BATTLE_ORANGE)))
    elements.append(Paragraph("• Scrollable list of 6 unique fighters", content_style))
    elements.append(Paragraph("• Player cards with icons, descriptions, and stats", content_style))
    elements.append(Paragraph("• Color-coded statistics (Damage, Speed, Health)", content_style))
    elements.append(Paragraph("• Special abilities with lightning bolt icons", content_style))
    elements.append(Paragraph("• Selection highlighting and confirmation dialog", content_style))

    # Screen 3: Weapon Selection
    elements.append(PageBreak())
    elements.append(Paragraph("3. WEAPON SELECTION SCREEN", heading_style))
    elements.append(Paragraph("Weapon selection with filtering capabilities and detailed specifications.", content_style))

    weapon_drawing = create_weapon_selection_screen()
    elements.append(weapon_drawing)
    elements.append(Spacer(1, 10))

    elements.append(Paragraph("Design Features:", ParagraphStyle('Feature', parent=content_style, fontSize=11, textColor=BATTLE_ORANGE)))
    elements.append(Paragraph("• Horizontal filter chips for weapon types", content_style))
    elements.append(Paragraph("• Weapon cards with icons and combat statistics", content_style))
    elements.append(Paragraph("• Color-coded weapon type badges", content_style))
    elements.append(Paragraph("• Detailed weapon specifications display", content_style))
    elements.append(Paragraph("• Interactive weapon details dialog", content_style))

    # Screen 4: Battle Arena
    elements.append(PageBreak())
    elements.append(Paragraph("4. BATTLE ARENA SCREEN", heading_style))
    elements.append(Paragraph("Real-time battle interface with animations and combat simulation.", content_style))

    battle_drawing = create_battle_screen()
    elements.append(battle_drawing)
    elements.append(Spacer(1, 10))

    elements.append(Paragraph("Design Features:", ParagraphStyle('Feature', parent=content_style, fontSize=11, textColor=BATTLE_ORANGE)))
    elements.append(Paragraph("• Battle HUD with timer, round counter, and score", content_style))
    elements.append(Paragraph("• Animated health bars for both players", content_style))
    elements.append(Paragraph("• Visual battle arena with player avatars", content_style))
    elements.append(Paragraph("• Real-time battle log and action display", content_style))
    elements.append(Paragraph("• Control buttons for pause, stop, and navigation", content_style))

    # Screen 5: Bluetooth Connection
    elements.append(PageBreak())
    elements.append(Paragraph("5. BLUETOOTH CONNECTION SCREEN", heading_style))
    elements.append(Paragraph("Multiplayer connection interface with device discovery and room management.", content_style))

    bluetooth_drawing = create_bluetooth_screen()
    elements.append(bluetooth_drawing)
    elements.append(Spacer(1, 10))

    elements.append(Paragraph("Design Features:", ParagraphStyle('Feature', parent=content_style, fontSize=11, textColor=BATTLE_ORANGE)))
    elements.append(Paragraph("• Connection status indicators with icons", content_style))
    elements.append(Paragraph("• Room creation and joining options", content_style))
    elements.append(Paragraph("• Device discovery list with availability status", content_style))
    elements.append(Paragraph("• Input validation for player names and room codes", content_style))
    elements.append(Paragraph("• Interactive connection establishment", content_style))

    # Technical summary
    elements.append(PageBreak())
    elements.append(Paragraph("TECHNICAL IMPLEMENTATION", heading_style))
    elements.append(Paragraph("Assignment Requirements Compliance", content_style))

    # Requirements table
    req_data = [
        ['Requirement', 'Status', 'Implementation'],
        ['Four+ Screens with Navigation', '✅ Complete', 'Home, Player Selection, Weapon Selection, Game Arena, Bluetooth Connection'],
        ['Layout Design with Composables', '✅ Complete', 'Column, Row, Box, Card, Modifier extensively used'],
        ['State Management', '✅ Complete', 'remember, mutableStateOf, complex state handling'],
        ['List-based Screen with Data Classes', '✅ Complete', 'LazyColumn with 6 Players and 6 Weapons'],
        ['Navigation Between Screens', '✅ Complete', 'NavController with data passing and shared state'],
        ['User Input Controls and Validation', '✅ Complete', 'TextField, FilterChip, Button with validation'],
        ['Modern UI Design', '✅ Complete', 'Material Design 3 with custom battle theme'],
        ['Advanced Features', '✅ Complete', 'Animations, real-time updates, input validation']
    ]

    req_table = Table(req_data)
    req_table.setStyle(TableStyle([
        ('BACKGROUND', (0, 0), (-1, 0), BATTLE_DARK_GRAY),
        ('TEXTCOLOR', (0, 0), (-1, 0), colors.white),
        ('ALIGN', (0, 0), (-1, -1), 'CENTER'),
        ('FONTNAME', (0, 0), (-1, 0), 'Helvetica-Bold'),
        ('FONTSIZE', (0, 0), (-1, 0), 12),
        ('BOTTOMPADDING', (0, 0), (-1, 0), 12),
        ('BACKGROUND', (0, 1), (-1, -1), colors.Color(0.95, 0.95, 0.95)),
        ('GRID', (0, 0), (-1, -1), 1, colors.black)
    ]))

    elements.append(req_table)
    elements.append(Spacer(1, 20))

    # Color scheme
    elements.append(Paragraph("Color Scheme:", ParagraphStyle('Feature', parent=content_style, fontSize=11, textColor=BATTLE_ORANGE)))
    color_data = [
        ['Color Name', 'Hex Code', 'Usage'],
        ['Battle Red', '#E53E3E', 'Action buttons, highlights, damage'],
        ['Battle Blue', '#3182CE', 'Player elements, selection states'],
        ['Battle Green', '#38A169', 'Success states, health, confirmation'],
        ['Battle Orange', '#DD6B20', 'Special abilities, accents, warnings'],
        ['Battle Gray', '#4A5568', 'Secondary elements, borders'],
        ['Battle Dark Gray', '#2D3748', 'Background, containers']
    ]

    color_table = Table(color_data)
    color_table.setStyle(TableStyle([
        ('BACKGROUND', (0, 0), (-1, 0), BATTLE_DARK_GRAY),
        ('TEXTCOLOR', (0, 0), (-1, 0), colors.white),
        ('ALIGN', (0, 0), (-1, -1), 'CENTER'),
        ('FONTNAME', (0, 0), (-1, 0), 'Helvetica-Bold'),
        ('FONTSIZE', (0, 0), (-1, 0), 10),
        ('BOTTOMPADDING', (0, 0), (-1, 0), 8),
        ('BACKGROUND', (0, 1), (-1, -1), colors.white),
        ('GRID', (0, 0), (-1, -1), 1, colors.black)
    ]))

    elements.append(color_table)
    elements.append(Spacer(1, 20))

    # Project summary
    elements.append(Paragraph("PROJECT SUMMARY", heading_style))
    elements.append(Paragraph("The Battle Arena app successfully demonstrates advanced Android development concepts using Jetpack Compose. All assignment requirements have been exceeded with additional features including real-time battle simulation, advanced state management, and professional UI design.", content_style))

    # Build PDF
    doc.build(elements)
    print(f"✅ PDF generated successfully: {pdf_file}")
    return pdf_file

if __name__ == "__main__":
    try:
        pdf_file = generate_pdf()
        print(f"📄 Battle Arena design PDF created: {pdf_file}")
        print("You can now open this file to show your teacher the app designs!")
    except ImportError as e:
        print(f"❌ Missing required library: {e}")
        print("Please install ReportLab: pip install reportlab")
    except Exception as e:
        print(f"❌ Error generating PDF: {e}")
