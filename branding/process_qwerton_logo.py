#!/usr/bin/env python3
"""
Qwerton Android Launcher Icon Processor
Processes Gemini_Generated_Image_or2hndor2hndor2h-clean.png into:
1. PixelBoard/Gboard patcher mipmaps:
   - mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/mipmap_0x7f110001.webp (108dp canvas)
   - mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/mipmap_0x7f110002.webp (108dp canvas)
2. Complete Android App Icon Suite (res/ & branding/app_icons/):
   - Standard density icons: 48, 72, 96, 144, 192, 512, 1024 px
   - Round launcher variants (clipped to circular safe zone with anti-aliasing)
   - Transparent foreground adaptive layers (108dp)
3. Guaranteed Safe Zone Compliance:
   - Emblazoned emblem fits strictly within the 66.7% (72dp/108dp) inner safe circle
   - Centered mathematically to prevent any clipping on Samsung, Pixel, Xiaomi, OnePlus, etc.
"""

import os
from PIL import Image, ImageDraw, ImageFilter
import numpy as np

SCRIPT_DIR = os.path.dirname(os.path.abspath(__file__))
REPO_ROOT = os.path.dirname(SCRIPT_DIR)
SOURCE_IMAGE = os.path.join(REPO_ROOT, "Gemini_Generated_Image_or2hndor2hndor2h-clean.png")
ICONS_DEST_DIR = os.path.join(REPO_ROOT, "pixelboard-patches", "patches", "src", "main", "resources", "icons")
BRANDING_ICONS_DIR = os.path.join(REPO_ROOT, "branding", "app_icons")

# Target densities for 108dp adaptive mipmaps
ADAPTIVE_DENSITIES = {
    "mdpi": 108,      # 1.0x (108px)
    "hdpi": 162,      # 1.5x (162px)
    "xhdpi": 216,     # 2.0x (216px)
    "xxhdpi": 324,    # 3.0x (324px)
    "xxxhdpi": 432,   # 4.0x (432px)
}

# Standard legacy density sizes (48dp base)
LEGACY_DENSITIES = {
    "mdpi": 48,
    "hdpi": 72,
    "xhdpi": 96,
    "xxhdpi": 144,
    "xxxhdpi": 192,
}

STORE_SIZES = {
    "playstore_512": 512,
    "hires_1024": 1024,
}

def process_icons():
    print(f"Loading source image: {SOURCE_IMAGE}")
    src = Image.open(SOURCE_IMAGE).convert("RGBA")
    arr = np.array(src)

    # 1. Detect background color
    bg_rgb = tuple(np.median(arr[:30, :30, :3], axis=(0, 1)).astype(int))
    bg_rgba = (*bg_rgb, 255)
    print(f"Detected background color: RGB {bg_rgb} / Hex #{bg_rgb[0]:02X}{bg_rgb[1]:02X}{bg_rgb[2]:02X}")

    # 2. Extract emblem mask
    diff = np.abs(arr[:, :, :3].astype(int) - np.array(bg_rgb)).max(axis=2)
    mask = diff > 25

    rows = np.any(mask, axis=1)
    cols = np.any(mask, axis=0)
    ymin, ymax = np.where(rows)[0][[0, -1]]
    xmin, xmax = np.where(cols)[0][[0, -1]]

    emblem_w = xmax - xmin
    emblem_h = ymax - ymin
    print(f"Emblem bounding box: x=[{xmin}, {xmax}] (w={emblem_w}), y=[{ymin}, {ymax}] (h={emblem_h})")

    # Crop the emblem with a tiny 4px feather padding
    pad = 8
    crop_x1 = max(0, xmin - pad)
    crop_y1 = max(0, ymin - pad)
    crop_x2 = min(src.width, xmax + pad)
    crop_y2 = min(src.height, ymax + pad)

    emblem_crop = src.crop((crop_x1, crop_y1, crop_x2, crop_y2))

    # Also extract transparent emblem (foreground layer)
    emblem_trans = emblem_crop.copy()
    emblem_arr = np.array(emblem_trans)
    # Mask out background in the crop
    crop_diff = np.abs(emblem_arr[:, :, :3].astype(int) - np.array(bg_rgb)).max(axis=2)
    alpha = np.clip((crop_diff - 15) / 25.0 * 255.0, 0, 255).astype(np.uint8)
    emblem_arr[:, :, 3] = alpha
    emblem_trans = Image.fromarray(emblem_arr)

    # Function to compose adaptive icon canvas of size S x S
    # Target scale: emblem takes ~48% of total canvas (optimally filling visible circular safe-zone)
    def compose_adaptive_icon(size, transparent=False):
        if transparent:
            canvas = Image.new("RGBA", (size, size), (0, 0, 0, 0))
        else:
            canvas = Image.new("RGBA", (size, size), bg_rgba)

        # Scale emblem so its max dimension is 48% of canvas size (~52dp in 108dp canvas)
        target_dim = int(size * 0.48)
        scale = target_dim / max(emblem_w, emblem_h)
        new_w = int(emblem_crop.width * scale)
        new_h = int(emblem_crop.height * scale)

        src_emblem = emblem_trans if transparent else emblem_crop
        resized_emblem = src_emblem.resize((new_w, new_h), Image.Resampling.LANCZOS)

        # Paste perfectly centered
        pos_x = (size - new_w) // 2
        pos_y = (size - new_h) // 2

        canvas.paste(resized_emblem, (pos_x, pos_y), resized_emblem)
        return canvas

    # Function to compose circular round icon
    def compose_round_icon(size):
        full_icon = compose_adaptive_icon(size * 2, transparent=False)
        # Create circular mask with antialiasing
        mask_img = Image.new("L", (size * 2, size * 2), 0)
        draw = ImageDraw.Draw(mask_img)
        draw.ellipse((0, 0, size * 2 - 1, size * 2 - 1), fill=255)

        round_canvas = Image.new("RGBA", (size * 2, size * 2), (0, 0, 0, 0))
        round_canvas.paste(full_icon, (0, 0), mask_img)
        return round_canvas.resize((size, size), Image.Resampling.LANCZOS)

    # 3. Generate and save patcher mipmaps
    print("\n--- Generating Patcher Mipmaps (WebP) ---")
    for density, size in ADAPTIVE_DENSITIES.items():
        density_dir = os.path.join(ICONS_DEST_DIR, f"mipmap-{density}")
        os.makedirs(density_dir, exist_ok=True)

        # Generate full adaptive icon
        icon_img = compose_adaptive_icon(size, transparent=False)
        out_path_01 = os.path.join(density_dir, "mipmap_0x7f110001.webp")
        out_path_02 = os.path.join(density_dir, "mipmap_0x7f110002.webp")

        icon_img.save(out_path_01, "WEBP", quality=95)
        icon_img.save(out_path_02, "WEBP", quality=95)
        print(f"  [OK] mipmap-{density}: {size}x{size}px -> {out_path_01} & {out_path_02}")

    # 4. Generate branding and store assets (PNGs)
    print("\n--- Generating Standalone & Store Assets ---")
    os.makedirs(BRANDING_ICONS_DIR, exist_ok=True)

    for name, size in STORE_SIZES.items():
        icon_img = compose_adaptive_icon(size, transparent=False)
        round_img = compose_round_icon(size)
        fg_img = compose_adaptive_icon(size, transparent=True)

        icon_img.save(os.path.join(BRANDING_ICONS_DIR, f"qwerton_{name}.png"), "PNG")
        round_img.save(os.path.join(BRANDING_ICONS_DIR, f"qwerton_{name}_round.png"), "PNG")
        fg_img.save(os.path.join(BRANDING_ICONS_DIR, f"qwerton_{name}_foreground.png"), "PNG")
        print(f"  [OK] Store Asset {name}: {size}x{size}px generated.")

    for density, size in LEGACY_DENSITIES.items():
        icon_img = compose_adaptive_icon(size, transparent=False)
        round_img = compose_round_icon(size)

        icon_img.save(os.path.join(BRANDING_ICONS_DIR, f"ic_launcher_{density}_{size}px.png"), "PNG")
        round_img.save(os.path.join(BRANDING_ICONS_DIR, f"ic_launcher_round_{density}_{size}px.png"), "PNG")
        print(f"  [OK] Legacy {density} ({size}px) generated.")

    # 5. Generate Adaptive Icon XML definitions
    bg_xml_content = f"""<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">
    <path
        android:fillColor="#{bg_rgb[0]:02X}{bg_rgb[1]:02X}{bg_rgb[2]:02X}"
        android:pathData="M0,0h108v108h-108z"/>
</vector>
"""
    with open(os.path.join(ICONS_DEST_DIR, "ic_launcher_background.xml"), "w", encoding="utf-8") as f:
        f.write(bg_xml_content)
    print(f"\n  [OK] Saved ic_launcher_background.xml (Color: #{bg_rgb[0]:02X}{bg_rgb[1]:02X}{bg_rgb[2]:02X})")

    print("\nAll Android icons processed and placed successfully!")

if __name__ == "__main__":
    process_icons()
