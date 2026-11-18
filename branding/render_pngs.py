import asyncio
import os
from playwright.async_api import async_playwright

CONCEPTS_DIR = r"c:\Users\Tanmoy\OneDrive\Documents\kyeboard ai\02-MY-KEYBOARD\branding\concepts"
PNG_DIR = r"c:\Users\Tanmoy\OneDrive\Documents\kyeboard ai\02-MY-KEYBOARD\branding\png_previews"
os.makedirs(PNG_DIR, exist_ok=True)

async def render_all_pngs():
    async with async_playwright() as p:
        browser = await p.chromium.launch()
        page = await browser.new_page(viewport={"width": 800, "height": 800, "device_scale_factor": 2})

        # Render individual concept SVGs to 512x512 PNGs
        for i in range(1, 14):
            cid = f"concept_{i:02d}"
            svg_path = os.path.join(CONCEPTS_DIR, f"{cid}_combined_dark.svg")
            icon_dark_path = os.path.join(CONCEPTS_DIR, f"{cid}_icon_dark.svg")
            icon_light_path = os.path.join(CONCEPTS_DIR, f"{cid}_icon_light.svg")
            
            if os.path.exists(icon_dark_path):
                # Render standalone icon 512x512
                with open(icon_dark_path, "r", encoding="utf-8") as f:
                    svg_content = f.read()
                html = f"""<!DOCTYPE html><html><body style="margin:0;padding:0;background:transparent;display:flex;align-items:center;justify-content:center;height:100vh;">
                <div style="width:400px;height:400px;">{svg_content.replace('width="120" height="120"', 'width="400" height="400"')}</div>
                </body></html>"""
                await page.set_content(html)
                el = await page.query_selector("div")
                await el.screenshot(path=os.path.join(PNG_DIR, f"{cid}_icon.png"))

            if os.path.exists(svg_path):
                # Render combined logo
                with open(svg_path, "r", encoding="utf-8") as f:
                    svg_content = f.read()
                html = f"""<!DOCTYPE html><html><body style="margin:0;padding:0;background:transparent;display:flex;align-items:center;justify-content:center;height:100vh;">
                <div style="width:600px;height:200px;">{svg_content.replace('width="360" height="120"', 'width="600" height="200"')}</div>
                </body></html>"""
                await page.set_content(html)
                el = await page.query_selector("div")
                await el.screenshot(path=os.path.join(PNG_DIR, f"{cid}_card.png"))

        # Now render a Master Presentation Grid Sheet showing all 13 concepts on one high-res poster!
        grid_html = """<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<style>
  body {
    margin: 0;
    padding: 40px;
    background: #0B0F19;
    font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif;
    color: #F8FAFC;
  }
  .header {
    text-align: center;
    margin-bottom: 36px;
  }
  .header h1 {
    font-size: 32px;
    margin: 0 0 8px 0;
    letter-spacing: -0.5px;
  }
  .header p {
    font-size: 16px;
    color: #94A3B8;
    margin: 0;
  }
  .grid {
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 24px;
    max-width: 1200px;
    margin: 0 auto;
  }
  .card {
    background: #131B2E;
    border: 1px solid #1E293B;
    border-radius: 16px;
    padding: 20px;
    display: flex;
    flex-direction: column;
    align-items: center;
    box-shadow: 0 10px 25px rgba(0,0,0,0.3);
  }
  .card.featured {
    border: 2px solid #00D2FF;
    background: #12213D;
  }
  .badge {
    align-self: flex-start;
    font-size: 11px;
    font-weight: 700;
    text-transform: uppercase;
    letter-spacing: 1px;
    color: #38BDF8;
    margin-bottom: 12px;
  }
  .badge.ref {
    color: #F59E0B;
  }
  .icon-wrap {
    width: 140px;
    height: 140px;
    margin-bottom: 16px;
  }
  .icon-wrap svg {
    width: 100%;
    height: 100%;
  }
  .title {
    font-size: 18px;
    font-weight: 700;
    margin-bottom: 6px;
    text-align: center;
  }
  .sub {
    font-size: 13px;
    color: #94A3B8;
    text-align: center;
    line-height: 1.4;
  }
</style>
</head>
<body>
  <div class="header">
    <h1>QWERTON LOGO SELECTION MATRIX</h1>
    <p>13 Independent Brand Identity Concepts &middot; Package: com.keyboard.qwerton</p>
  </div>
  <div class="grid">
"""
        
        # Read the concepts
        from generate_concept_svgs import CONCEPTS
        for i, c in enumerate(CONCEPTS, 1):
            cid = c["id"]
            icon_file = os.path.join(CONCEPTS_DIR, f"{cid}_icon_dark.svg")
            with open(icon_file, "r", encoding="utf-8") as f:
                svg_data = f.read()
            
            is_ref = (cid == "concept_13")
            card_class = "card featured" if is_ref else "card"
            badge_text = "CONCEPT 13 (USER REFERENCE HOMAGE)" if is_ref else f"CONCEPT {i:02d}"
            badge_class = "badge ref" if is_ref else "badge"

            grid_html += f"""
    <div class="{card_class}">
      <div class="{badge_class}">{badge_text}</div>
      <div class="icon-wrap">
        {svg_data}
      </div>
      <div class="title">{c["name"]}</div>
      <div class="sub">{c["archetype"]}</div>
    </div>
"""

        grid_html += """
  </div>
</body>
</html>
"""
        # Save HTML grid for direct browser viewing
        gallery_path = r"c:\Users\Tanmoy\OneDrive\Documents\kyeboard ai\02-MY-KEYBOARD\branding\preview_gallery.html"
        with open(gallery_path, "w", encoding="utf-8") as f:
            f.write(grid_html)

        # Take high-res screenshot of the master grid
        page_grid = await browser.new_page(viewport={"width": 1300, "height": 1650, "device_scale_factor": 2})
        await page_grid.set_content(grid_html)
        await page_grid.wait_for_timeout(500)
        master_png = os.path.join(PNG_DIR, "all_concepts_grid.png")
        await page_grid.screenshot(path=master_png, full_page=True)
        print("Master grid screenshot generated at:", master_png)

        await browser.close()

asyncio.run(render_all_pngs())
