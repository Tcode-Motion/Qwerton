import re
import xml.etree.ElementTree as ET

r_map = {}
with open('02-MY-KEYBOARD/pixelboard-patches/extensions/extension/src/main/java/com/akshaykadam/pixelboard/extension/R.java') as f:
    for line in f:
        m = re.search(r'public static final int ([a-zA-Z0-9_]+) = (0x[0-9a-fA-F]+);', line)
        if m:
            r_map[m.group(1)] = m.group(2).lower()

tree = ET.parse('02-MY-KEYBOARD/pixelboard-patches/extensions/extension/src/main/settings-text/gboard_settings_text.xml')
root = tree.getroot()

custom_branding = {
    'gboard_patches_activity_title': 'Qwerton Settings',
    'gboard_patches_header_badge': 'Qwerton',
    'gboard_patches_header_title': 'Qwerton Settings',
    'gboard_patches_section_about': 'About Qwerton',
    'gboard_patches_section_features': 'Features & Enhancements',
    'gboard_patches_about_author_title': 'Lead Developer',
    'gboard_patches_about_patch_version_title': 'App Version',
}

lines = []
lines.append("package com.akshaykadam.pixelboard.extension.settings;")
lines.append("")
lines.append("final class GboardSettingsTextCatalog {")
lines.append("    private GboardSettingsTextCatalog() {}")
lines.append("")
lines.append("    static String template(int resId, String languageTag) {")
lines.append("        switch (resId) {")

seen_cases = set()
for str_elem in root.findall('string'):
    name = str_elem.attrib.get('name')
    if name not in r_map:
        continue
    hex_id = r_map[name]
    if hex_id in seen_cases:
        continue
    seen_cases.add(hex_id)
    translations = {}
    for trans in str_elem.findall('translation'):
        loc = trans.attrib.get('locale')
        text = trans.text or ""
        translations[loc] = text

    en_text = translations.get('en', '')
    if name in custom_branding:
        en_text = custom_branding[name]

    lines.append(f"            case {hex_id}: // {name}")
    # non-en checks
    for loc, text in translations.items():
        if loc != 'en' and text and text != en_text:
            escaped = text.replace('\\', '\\\\').replace('"', '\\"').replace('\n', '\\n')
            lines.append(f"                if (\"{loc}\".equals(languageTag)) return \"{escaped}\";")
    escaped_en = en_text.replace('\\', '\\\\').replace('"', '\\"').replace('\n', '\\n')
    lines.append(f"                return \"{escaped_en}\";")

lines.append("            default:")
lines.append("                return null;")
lines.append("        }")
lines.append("    }")
lines.append("")
lines.append("    static String quantityTemplate(int resId, String languageTag, int quantity) {")
lines.append("        return null;")
lines.append("    }")
lines.append("}")

out_path = '02-MY-KEYBOARD/pixelboard-patches/extensions/extension/src/main/java/com/akshaykadam/pixelboard/extension/settings/GboardSettingsTextCatalog.java'
with open(out_path, 'w', encoding='utf-8') as f:
    f.write('\n'.join(lines) + '\n')

print(f"Generated {out_path} successfully!")
