#!/usr/bin/env python3
"""
Qwerton Brand Identity - 12 Distinct Vector Logo Concept Generator
Generates standalone vector SVGs for all 12 diverse design concepts.
Each concept includes:
  - Dark Theme Icon
  - Light Theme Icon
  - Monochrome Icon
  - Combined Logo (Icon + Wordmark)
"""

import os

CONCEPTS = [
    {
        "id": "concept_01",
        "name": "The Mechanical Keystem",
        "archetype": "Switch Cross-Stem & Precision Keycap Frame",
        "desc": "Inspired by the physical cross-stem (+) of a mechanical keyboard switch, seamlessly integrated into a rounded keycap perimeter where the lower-right branch extends into a confident diagonal Q-tail.",
        "colors": {"dark_bg": "#0D0F14", "light_bg": "#F8FAFC", "primary": "#3B82F6", "secondary": "#60A5FA", "accent": "#00F2FE", "dark_fg": "#0F172A", "light_fg": "#FFFFFF"},
        "path_glyph": """
            <!-- Outer Keycap Contour -->
            <rect x="20" y="20" width="80" height="80" rx="22" fill="none" stroke="currentColor" stroke-width="7" stroke-linecap="round"/>
            <!-- Center Switch Stem Cross forming Q -->
            <path d="M60 38 V62 M48 50 H72" stroke="currentColor" stroke-width="6.5" stroke-linecap="round"/>
            <!-- Q Tail Extension -->
            <path d="M68 68 L84 84" stroke="currentColor" stroke-width="7.5" stroke-linecap="round"/>
        """,
        "svg_inner": lambda fg, acc: f"""
            <rect x="18" y="18" width="84" height="84" rx="24" fill="none" stroke="{fg}" stroke-width="8" stroke-linecap="round"/>
            <!-- Tactile cross stem inside keycap -->
            <path d="M60 38 V62 M48 50 H72" stroke="{acc}" stroke-width="7" stroke-linecap="round"/>
            <!-- Stem diagonal actuator forming Q tail -->
            <path d="M66 66 L86 86" stroke="{fg}" stroke-width="8.5" stroke-linecap="round"/>
        """
    },
    {
        "id": "concept_02",
        "name": "The Horizon Hex-Cluster",
        "archetype": "QWERTY Ergonomic Topology",
        "desc": "Constructed from three staggered hexagonal key planes representing the spatial topology of the Q-W-E key row, interlocking to create a dynamic forward-moving Q emblem.",
        "colors": {"dark_bg": "#0B0E17", "light_bg": "#F1F5F9", "primary": "#6366F1", "secondary": "#818CF8", "accent": "#38BDF8", "dark_fg": "#1E1B4B", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Hexagonal Key 1 (Top Left) -->
            <path d="M42 22 L62 22 L72 39 L62 56 L42 56 L32 39 Z" fill="none" stroke="{fg}" stroke-width="6.5" stroke-linejoin="round"/>
            <!-- Hexagonal Key 2 (Lower Right Key forming Q body) -->
            <path d="M58 48 L78 48 L88 65 L78 82 L58 82 L48 65 Z" fill="none" stroke="{acc}" stroke-width="6.5" stroke-linejoin="round"/>
            <!-- Connecting Velocity Stroke / Q-Tail -->
            <path d="M74 78 L92 92" stroke="{fg}" stroke-width="8" stroke-linecap="round"/>
        """
    },
    {
        "id": "concept_03",
        "name": "The Modular Matrix",
        "archetype": "Isometric Tactile Keycap Grid",
        "desc": "A 2x2 grid of minimalist sculpted keycaps viewed at an orthographic angle, where the bottom-right keycap is actuated forward by 45 degrees to establish the definitive Q tail.",
        "colors": {"dark_bg": "#121316", "light_bg": "#F8F9FA", "primary": "#10B981", "secondary": "#34D399", "accent": "#059669", "dark_fg": "#18181B", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Key 1 (Top-Left) -->
            <rect x="22" y="22" width="32" height="32" rx="9" fill="{fg}" fill-opacity="0.15" stroke="{fg}" stroke-width="5"/>
            <!-- Key 2 (Top-Right) -->
            <rect x="66" y="22" width="32" height="32" rx="9" fill="{fg}" fill-opacity="0.15" stroke="{fg}" stroke-width="5"/>
            <!-- Key 3 (Bottom-Left) -->
            <rect x="22" y="66" width="32" height="32" rx="9" fill="{fg}" fill-opacity="0.15" stroke="{fg}" stroke-width="5"/>
            <!-- Actuated Key 4 (Rotated Accent forming Q tail) -->
            <g transform="translate(82, 82) rotate(45) translate(-16, -16)">
                <rect x="0" y="0" width="32" height="32" rx="9" fill="{acc}" stroke="{acc}" stroke-width="3"/>
            </g>
        """
    },
    {
        "id": "concept_04",
        "name": "The Terminal Cursor",
        "archetype": "Precision Keycap + Active Text Caret",
        "desc": "A clean, rounded keycap container fused with an active vertical text insertion cursor (|) that boldly pierces the baseline to form the tail of the Q. Blends physical hardware with digital typing.",
        "colors": {"dark_bg": "#09090B", "light_bg": "#FAFAFA", "primary": "#8B5CF6", "secondary": "#A78BFA", "accent": "#C4B5FD", "dark_fg": "#18181B", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Keycap Loop -->
            <rect x="20" y="20" width="76" height="76" rx="24" fill="none" stroke="{fg}" stroke-width="8"/>
            <!-- Vertical Text Insertion Caret -->
            <rect x="55" y="34" width="8" height="32" rx="4" fill="{acc}"/>
            <!-- Terminal Beam extending to form Q-tail -->
            <path d="M68 68 L88 88" stroke="{acc}" stroke-width="8.5" stroke-linecap="round"/>
            <circle cx="88" cy="88" r="4" fill="{fg}"/>
        """
    },
    {
        "id": "concept_05",
        "name": "The Glide Path",
        "archetype": "Continuous Swipe Typing Trajectory",
        "desc": "Captures the fluid, lightning-fast motion of glide typing. A single unbroken aerodynamic vector traces a complete loop before sweeping outward in a sharp precision apex.",
        "colors": {"dark_bg": "#080C14", "light_bg": "#F0F4F8", "primary": "#00D2FF", "secondary": "#3A7BD5", "accent": "#00F2FE", "dark_fg": "#0F172A", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Fluid Swipe Motion Loop -->
            <path d="M60 22 C38 22 22 38 22 60 C22 82 38 98 60 98 C72 98 83 92 90 82 C94 77 98 69 98 60 C98 38 82 22 60 22 Z" 
                  fill="none" stroke="{fg}" stroke-width="8" stroke-linecap="round"/>
            <!-- Kinetic Egress Strike -->
            <path d="M52 52 L88 88" stroke="{acc}" stroke-width="8.5" stroke-linecap="round"/>
            <!-- Speed Accent Dots representing key touchpoints -->
            <circle cx="40" cy="38" r="3.5" fill="{acc}"/>
            <circle cx="78" cy="38" r="3.5" fill="{acc}"/>
        """
    },
    {
        "id": "concept_06",
        "name": "The Tactile Dish",
        "archetype": "Sculpted Keycap Concave Geometry",
        "desc": "Inspired by the ergonomic spherical scoop of high-end mechanical keycaps. Uses concentric circular geometry to sculpt a tactile finger resting zone with an angled strike.",
        "colors": {"dark_bg": "#121418", "light_bg": "#F8FAFC", "primary": "#38BDF8", "secondary": "#0284C7", "accent": "#F59E0B", "dark_fg": "#1E293B", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Outer Keycap Contour -->
            <rect x="18" y="18" width="84" height="84" rx="20" fill="none" stroke="{fg}" stroke-width="7"/>
            <!-- Inner Spherical Concave Dish -->
            <circle cx="58" cy="58" r="24" fill="none" stroke="{fg}" stroke-width="6" stroke-dasharray="120 20"/>
            <!-- Tactile Ridge Tail -->
            <path d="M72 72 L90 90" stroke="{acc}" stroke-width="8" stroke-linecap="round"/>
        """
    },
    {
        "id": "concept_07",
        "name": "The Shift Matrix",
        "archetype": "Modifier Key Proportions & Actuator",
        "desc": "Draws inspiration from the wide, confident proportions of modifier keys (Shift/Enter). A solid horizontal key silhouette integrated with an upward directional shift vector.",
        "colors": {"dark_bg": "#0E1118", "light_bg": "#F3F4F6", "primary": "#0EA5E9", "secondary": "#38BDF8", "accent": "#E0F2FE", "dark_fg": "#111827", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Wide Key Profile Base -->
            <path d="M22 36 C22 26 30 20 40 20 H80 C90 20 98 26 98 36 V64 C98 74 90 80 80 80 H40 C30 80 22 74 22 64 Z" 
                  fill="none" stroke="{fg}" stroke-width="7"/>
            <!-- Shift Arrow Glyphic Counter -->
            <path d="M46 54 L60 40 L74 54 M60 40 V66" fill="none" stroke="{acc}" stroke-width="6.5" stroke-linecap="round" stroke-linejoin="round"/>
            <!-- Distinctive Return Tail -->
            <path d="M78 78 L92 92" stroke="{fg}" stroke-width="8" stroke-linecap="round"/>
        """
    },
    {
        "id": "concept_08",
        "name": "The Haptic Pulse",
        "archetype": "Acoustic Keystroke Waveform",
        "desc": "Visualizes the instantaneous acoustic click and vibration waveform produced when typing. Concentric geometric sound pulses wrap into a circular Q that releases into a sharp forward strike.",
        "colors": {"dark_bg": "#090D16", "light_bg": "#F8FAFC", "primary": "#EC4899", "secondary": "#F472B6", "accent": "#8B5CF6", "dark_fg": "#1E293B", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Inner Pulse Core -->
            <circle cx="56" cy="56" r="14" fill="{acc}"/>
            <!-- Intermediate Waveform Arc -->
            <path d="M34 56 A22 22 0 1 1 78 56" fill="none" stroke="{fg}" stroke-width="6" stroke-linecap="round"/>
            <!-- Outer Acoustic Wave Arc with Q Egress -->
            <path d="M22 56 A34 34 0 1 1 90 56 A34 34 0 0 1 76 82" fill="none" stroke="{fg}" stroke-width="7" stroke-linecap="round"/>
            <!-- Wave Discharge Tail -->
            <path d="M74 74 L90 90" stroke="{acc}" stroke-width="8" stroke-linecap="round"/>
        """
    },
    {
        "id": "concept_09",
        "name": "Negative Space Interlock",
        "archetype": "Q + W Dual Monogram",
        "desc": "A clever optical dual-identity: the positive silhouette forms a bold modern Q, while the interior negative space forms the sharp triple-vertices of a keyboard W. Iconic and witty.",
        "colors": {"dark_bg": "#0A0A0C", "light_bg": "#FFFFFF", "primary": "#3B82F6", "secondary": "#60A5FA", "accent": "#2563EB", "dark_fg": "#09090B", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Outer Solid Q Bowl with cutaway -->
            <rect x="20" y="20" width="80" height="80" rx="22" fill="{fg}"/>
            <!-- Negative Space W inscribed in center -->
            <path d="M38 38 L46 68 L56 46 L66 68 L74 38" fill="none" stroke="{acc}" stroke-width="6.5" stroke-linecap="round" stroke-linejoin="round"/>
            <!-- Positive Tail Cutout -->
            <path d="M72 72 L94 94" stroke="{acc}" stroke-width="8" stroke-linecap="round"/>
        """
    },
    {
        "id": "concept_10",
        "name": "Geometric Typecraft",
        "archetype": "Engineered Neo-Grotesque Glyph",
        "desc": "A bespoke typographic mark designed on a strict 8-point geometric grid. Perfect circular proportions combined with a decoupled 45-degree wedge tail optimized for subpixel clarity.",
        "colors": {"dark_bg": "#111215", "light_bg": "#F4F4F5", "primary": "#2563EB", "secondary": "#3B82F6", "accent": "#60A5FA", "dark_fg": "#18181B", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Perfect Geometric Ring -->
            <circle cx="58" cy="54" r="32" fill="none" stroke="{fg}" stroke-width="8"/>
            <!-- Decoupled Precision Tail Block -->
            <path d="M68 64 L86 82 H72 L58 68 Z" fill="{acc}"/>
        """
    },
    {
        "id": "concept_11",
        "name": "Optical Switch Matrix",
        "archetype": "Infrared Light-Beam Actuation",
        "desc": "Symbolizes next-generation optical switches where keystrokes break a beam of light. A clean hexagonal key perimeter with an intense diagonal laser beam cutting through the base.",
        "colors": {"dark_bg": "#050811", "light_bg": "#F8FAFC", "primary": "#00E5FF", "secondary": "#18FFFF", "accent": "#00B0FF", "dark_fg": "#0F172A", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Optical Switch Chasis -->
            <rect x="22" y="22" width="76" height="76" rx="20" fill="none" stroke="{fg}" stroke-width="7"/>
            <!-- Light Beam Emitter & Receiver Pins -->
            <circle cx="34" cy="50" r="4" fill="{acc}"/>
            <circle cx="86" cy="50" r="4" fill="{acc}"/>
            <!-- Actuation Laser Beam cutting through as Q Tail -->
            <path d="M34 50 H52 L76 74 L92 90" fill="none" stroke="{acc}" stroke-width="6.5" stroke-linecap="round"/>
        """
    },
    {
        "id": "concept_12",
        "name": "The Obsidian Prism",
        "archetype": "Architectural Beveled Keycap",
        "desc": "An ultra-premium, dark-mode-first architectural keycap with clean geometric facets. A dual-tone chamfer catches light on the bottom-right corner, sculpting a refined, luxurious Q.",
        "colors": {"dark_bg": "#0D0E12", "light_bg": "#F5F5F7", "primary": "#4F46E5", "secondary": "#818CF8", "accent": "#C7D2FE", "dark_fg": "#111827", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Top Keycap Facet -->
            <path d="M32 24 H78 C84 24 90 30 90 36 V72 C90 80 82 86 74 86 H32 C24 86 18 80 18 72 V36 C18 30 24 24 32 24 Z" 
                  fill="none" stroke="{fg}" stroke-width="7"/>
            <!-- Prism Light Edge Refraction -->
            <path d="M48 40 H68 C72 40 76 44 76 48 V64 C76 68 72 72 68 72 H48 C44 72 40 68 40 64 V48 C40 44 44 40 48 40 Z" 
                  fill="{acc}" fill-opacity="0.25" stroke="{acc}" stroke-width="4.5"/>
            <!-- Prismatic Tail Ray -->
            <path d="M70 70 L90 90" stroke="{acc}" stroke-width="8" stroke-linecap="round"/>
        """
    },
    {
        "id": "concept_13",
        "name": "The Illuminated Hyper-Keycap",
        "archetype": "User Reference Homage: 3D Tactile Keycap + Cyan Wedge Tail",
        "desc": "Direct vector translation of the user's uploaded reference imagery: a floating sculpted keycap bearing a bold circular Q glyph with an electric cyan wedge tail, hovering above subtle ambient keyboard matrix accents.",
        "colors": {"dark_bg": "#080D1A", "light_bg": "#F0F5FA", "primary": "#00C2FF", "secondary": "#0077FF", "accent": "#00D2FF", "dark_fg": "#0F172A", "light_fg": "#FFFFFF"},
        "svg_inner": lambda fg, acc: f"""
            <!-- Subtle keyboard baseline keys in background -->
            <rect x="14" y="94" width="18" height="12" rx="3" fill="none" stroke="{acc}" stroke-width="1.5" stroke-opacity="0.35"/>
            <rect x="36" y="94" width="18" height="12" rx="3" fill="none" stroke="{fg}" stroke-width="1.5" stroke-opacity="0.25"/>
            <rect x="58" y="94" width="26" height="12" rx="3" fill="none" stroke="{fg}" stroke-width="1.5" stroke-opacity="0.25"/>
            <rect x="88" y="94" width="18" height="12" rx="3" fill="none" stroke="{fg}" stroke-width="1.5" stroke-opacity="0.25"/>
            <!-- 3D Keycap Shadow / Depth Bevel -->
            <rect x="24" y="24" width="72" height="68" rx="20" fill="#0077FF" fill-opacity="0.7"/>
            <!-- Main Elevated Keycap Face -->
            <rect x="24" y="16" width="72" height="68" rx="20" fill="{fg}"/>
            <!-- Bold Q Bowl Inside Keycap -->
            <circle cx="58" cy="48" r="18" fill="none" stroke="#0F172A" stroke-width="8.5"/>
            <!-- Electric Cyan Angled Wedge Tail -->
            <polygon points="62,54 82,74 69,74 54,59" fill="{acc}"/>
        """
    }
]

def generate_svg_icon(concept, theme="dark", size=120):
    bg = concept["colors"]["dark_bg"] if theme == "dark" else concept["colors"]["light_bg"]
    fg = concept["colors"]["light_fg"] if theme == "dark" else concept["colors"]["dark_fg"]
    acc = concept["colors"]["accent"]
    
    if theme == "mono_dark":
        bg = "#000000"
        fg = "#FFFFFF"
        acc = "#FFFFFF"
    elif theme == "mono_light":
        bg = "#FFFFFF"
        fg = "#000000"
        acc = "#000000"
        
    inner = concept["svg_inner"](fg, acc)
    
    return f'''<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 120 120" width="{size}" height="{size}">
  <rect width="120" height="120" rx="28" fill="{bg}"/>
  {inner}
</svg>'''

def generate_combined_logo(concept, theme="dark", width=360, height=120):
    bg = concept["colors"]["dark_bg"] if theme == "dark" else concept["colors"]["light_bg"]
    fg = concept["colors"]["light_fg"] if theme == "dark" else concept["colors"]["dark_fg"]
    acc = concept["colors"]["accent"]
    
    if theme == "mono_dark":
        bg = "#000000"
        fg = "#FFFFFF"
        acc = "#FFFFFF"
    elif theme == "mono_light":
        bg = "#FFFFFF"
        fg = "#000000"
        acc = "#000000"
        
    inner = concept["svg_inner"](fg, acc)
    
    return f'''<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 360 120" width="{width}" height="{height}">
  <rect width="360" height="120" rx="24" fill="{bg}"/>
  <g transform="translate(16, 8) scale(0.85)">
    {inner}
  </g>
  <text x="124" y="74" font-family="-apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif" 
        font-size="44" font-weight="700" letter-spacing="-0.5" fill="{fg}">Qwerton</text>
  <text x="126" y="94" font-family="-apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif" 
        font-size="13" font-weight="500" letter-spacing="1.5" fill="{acc}" text-transform="uppercase">Android Keyboard</text>
</svg>'''

out_dir = "02-MY-KEYBOARD/branding/concepts"
os.makedirs(out_dir, exist_ok=True)

for c in CONCEPTS:
    cid = c["id"]
    # Save standalone dark icon
    with open(os.path.join(out_dir, f"{cid}_icon_dark.svg"), "w", encoding="utf-8") as f:
        f.write(generate_svg_icon(c, "dark"))
    # Save standalone light icon
    with open(os.path.join(out_dir, f"{cid}_icon_light.svg"), "w", encoding="utf-8") as f:
        f.write(generate_svg_icon(c, "light"))
    # Save monochrome icon
    with open(os.path.join(out_dir, f"{cid}_icon_mono.svg"), "w", encoding="utf-8") as f:
        f.write(generate_svg_icon(c, "mono_dark"))
    # Save combined dark logo
    with open(os.path.join(out_dir, f"{cid}_combined_dark.svg"), "w", encoding="utf-8") as f:
        f.write(generate_combined_logo(c, "dark"))
    # Save combined light logo
    with open(os.path.join(out_dir, f"{cid}_combined_light.svg"), "w", encoding="utf-8") as f:
        f.write(generate_combined_logo(c, "light"))

print(f"Successfully generated all SVG assets for {len(CONCEPTS)} concepts in {out_dir}")
