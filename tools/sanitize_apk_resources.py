#!/usr/bin/env python3
"""
PixelBoard APK Resource Sanitizer
Restores pristine binary XML resources from the input APK whenever Morphe's
ResourceIdProcessor or ARSCLib corrupts attributes (e.g. expanding '?' to '?attr/'
or adding backslashes like '\\?123').
Then re-aligns with zipalign and signs with apksigner using the PixelBoard keystore.
"""

import sys
import os
import glob
import shutil
import zipfile
import subprocess

def find_sdk_tool(tool_name):
    # Support Windows executables (.exe, .bat) alongside POSIX binaries
    suffixes = ['', '.exe', '.bat', '.cmd'] if os.name == 'nt' else ['']
    
    # Check environment variables
    for env_var in ['ANDROID_HOME', 'ANDROID_SDK_ROOT']:
        val = os.environ.get(env_var)
        if val:
            for sfx in suffixes:
                candidates = sorted(glob.glob(os.path.join(val, 'build-tools', '*', tool_name + sfx)), reverse=True)
                if candidates:
                    return candidates[0]

    # Check default macOS path
    default_path = os.path.expanduser('~/Library/Android/sdk/build-tools')
    for sfx in suffixes:
        candidates = sorted(glob.glob(os.path.join(default_path, '*', tool_name + sfx)), reverse=True)
        if candidates:
            return candidates[0]

    # Check which
    for sfx in suffixes:
        which_path = shutil.which(tool_name + sfx)
        if which_path:
            return which_path

    return None

PRESERVED_XML_PATTERNS = {
    'AndroidManifest.xml',
    'res/xml/settings.xml',
    'res/xml/settings_legacy.xml',
    'res/xml/spell_checker.xml',
    'res/xml/setting_expression.xml',
    'res/xml/setting_clipboard.xml',
    'res/drawable/drawable_0x7f080516.xml',
    'res/drawable/drawable_0x7f08054d.xml',
    # Known obfuscated paths for Gboard 18.6.3
    'res/B_o.xml',
    'res/IeH.xml',
    'res/oXv.xml',
    'res/41N.xml',
    'res/Zn9.xml',
    'res/70O.xml',
    'res/cWf.xml',
}

PIXELBOARD_MARKERS = [
    b'pixelboard',
    b'qwerton',
    b'gboardpatches',
    b'gboard_patches',
    b'akshaykadam',
    b'GboardPatchesSettingsActivity',
    b'PixelBoardUpdateActivity',
]

def resolve_target_resource_paths(input_apk, aapt2_path):
    if not aapt2_path or not os.path.isfile(aapt2_path):
        return set()
    try:
        res = subprocess.run([aapt2_path, 'dump', 'resources', input_apk], capture_output=True, text=True, timeout=10)
        if res.returncode != 0:
            return set()
        patterns = [
            r'xml/settings\b',
            r'xml/settings_legacy\b',
            r'xml/settings_homepage\b',
            r'xml/settings_legacy_homepage\b',
            r'xml/spell_checker\b',
            r'xml/setting_expression\b',
            r'xml/setting_clipboard\b',
            r'0x7f080516',
            r'0x7f08054d',
        ]
        import re
        resolved = set()
        current_match = False
        for line in res.stdout.splitlines():
            if line.strip().startswith('resource '):
                current_match = any(re.search(p, line) for p in patterns)
            if current_match:
                m = re.search(r'\(file\)\s+(\S+\.xml)', line)
                if m:
                    resolved.add(m.group(1))
        return resolved
    except Exception as e:
        print(f"⚠️ Warning: Could not resolve dynamic resource paths: {e}")
        return set()

FORBIDDEN_SPLIT_NAMES = {
    'split_brella_feature_split.apk',
    'split_tenoranimation_feature_split.apk',
}

STRIP_DENSITY_PREFIXES = (
    'res/drawable-ldpi',
    'res/drawable-mdpi',
    'res/drawable-tvdpi',
    'res/mipmap-mdpi',
    'res/mipmap-ldpi',
)

STRIP_ASSET_EXACT = {
    'assets/dexopt/baseline.prof',
    'assets/interstitial_background_bubbles.gif',
    'assets/interstitial_foreground_beaker.gif',
    'assets/no_suggestions_background_ghost.gif',
    'assets/oscillating_ghost.gif',
}

def should_strip_entry(filename):
    if filename in STRIP_ASSET_EXACT:
        return True
    if any(filename.startswith(p) for p in STRIP_DENSITY_PREFIXES):
        return True
    return False

def sanitize_apk(target_apk, input_apk, keystore_path, ks_alias="qwerton", ks_pass="qwerton"):
    if not os.path.isfile(target_apk):
        print(f"Target APK does not exist: {target_apk}")
        sys.exit(1)
    if not os.path.isfile(input_apk):
        print(f"Input APK does not exist: {input_apk}")
        sys.exit(1)

    aapt2 = find_sdk_tool('aapt2')
    dynamic_paths = resolve_target_resource_paths(input_apk, aapt2)
    all_preserved_patterns = PRESERVED_XML_PATTERNS | dynamic_paths

    print(f"🔍 Checking {target_apk} against {input_apk} for stock XML restoration and split assets...")
    entries_to_restore = {}
    with zipfile.ZipFile(input_apk, 'r') as zin, zipfile.ZipFile(target_apk, 'r') as zout:
        in_names = set(zin.namelist())
        out_names = set(zout.namelist())
        for name in zout.namelist():
            if name.endswith('.xml'):
                # Always preserve newly added PixelBoard XML resources
                if name not in in_names:
                    continue

                out_data = zout.read(name)

                # Always preserve intentionally modified PixelBoard XML resources
                if name in all_preserved_patterns:
                    continue

                out_lower = out_data.lower()
                if any(m.lower() in out_lower for m in PIXELBOARD_MARKERS):
                    continue

                in_data = zin.read(name)
                # If Morphe's ARSCLib re-encoded or altered the pristine binary XML, restore it
                if out_data != in_data:
                    entries_to_restore[name] = in_data

    # Check for split APK resources (e.g. split_config.xhdpi.apk)
    split_entries_to_inject = {}
    input_dir = os.path.dirname(os.path.abspath(input_apk))
    candidate_split_dirs = [
        os.path.join(input_dir, 'splits'),
        input_dir
    ]
    split_apks = []
    for sdir in candidate_split_dirs:
        if os.path.isdir(sdir):
            split_apks.extend(glob.glob(os.path.join(sdir, '*.apk')))
    
    # Remove self, input_apk, and forbidden splits
    split_apks = [os.path.abspath(p) for p in split_apks 
                  if os.path.abspath(p) not in (os.path.abspath(input_apk), os.path.abspath(target_apk))
                  and os.path.basename(p) not in FORBIDDEN_SPLIT_NAMES
                  and os.path.basename(p).startswith('split_config.')]

    for split_path in sorted(set(split_apks)):
        try:
            with zipfile.ZipFile(split_path, 'r') as zsplit:
                for item in zsplit.infolist():
                    if item.filename.startswith('res/') and item.filename not in out_names and not should_strip_entry(item.filename):
                        split_entries_to_inject[item.filename] = zsplit.read(item.filename)
        except Exception as e:
            print(f"⚠️ Warning: Could not inspect split APK {split_path}: {e}")

    with zipfile.ZipFile(target_apk, 'r') as zout_check:
        has_items_to_strip = any(should_strip_entry(item.filename) for item in zout_check.infolist())

    if not entries_to_restore and not split_entries_to_inject and not has_items_to_strip:
        print("✅ All stock XML resources, split assets, and size optimizations are already pristine.")
        return

    print(f"🔧 Restoring {len(entries_to_restore)} XML(s), injecting {len(split_entries_to_inject)} split asset(s), stripping size waste...")
    temp_apk = target_apk + ".tmp.apk"
    aligned_apk = target_apk + ".aligned.apk"

    with zipfile.ZipFile(target_apk, 'r') as zout, zipfile.ZipFile(temp_apk, 'w') as znew:
        for item in zout.infolist():
            if should_strip_entry(item.filename):
                continue
            if item.filename.endswith('.so'):
                item.compress_type = zipfile.ZIP_STORED
            if item.filename in entries_to_restore:
                znew.writestr(item, entries_to_restore[item.filename])
            else:
                znew.writestr(item, zout.read(item.filename))

        for filename, data in split_entries_to_inject.items():
            if not should_strip_entry(filename):
                znew.writestr(filename, data)

    zipalign = find_sdk_tool('zipalign')
    apksigner = find_sdk_tool('apksigner')

    if not zipalign or not apksigner:
        print(f"⚠️ Warning: zipalign ({zipalign}) or apksigner ({apksigner}) not found. Moving temp APK in place.")
        shutil.move(temp_apk, target_apk)
        return

    use_shell = (os.name == 'nt')

    # Run zipalign
    align_cmd = [zipalign, '-f', '-p', '4', temp_apk, aligned_apk]
    res = subprocess.run(align_cmd, capture_output=True, text=True, shell=use_shell)
    if res.returncode != 0:
        print(f"❌ zipalign failed: {res.stderr}")
        shutil.move(temp_apk, target_apk)
        return

    # Run apksigner
    sign_cmd = [
        apksigner, 'sign',
        '--ks', keystore_path,
        '--ks-pass', f'pass:{ks_pass}',
        '--key-pass', f'pass:{ks_pass}',
        '--ks-key-alias', ks_alias,
        aligned_apk
    ]
    res = subprocess.run(sign_cmd, capture_output=True, text=True, shell=use_shell)
    if res.returncode != 0:
        print(f"❌ apksigner failed: {res.stderr}")
        shutil.move(temp_apk, target_apk)
        return

    # Verify signature
    res = subprocess.run([apksigner, 'verify', aligned_apk], capture_output=True, text=True, shell=use_shell)
    if res.returncode == 0:
        print("✅ Re-signed APK verified successfully!")
        shutil.move(aligned_apk, target_apk)
        if os.path.exists(temp_apk):
            os.remove(temp_apk)
    else:
        print(f"❌ Verification failed: {res.stderr}")
        shutil.move(temp_apk, target_apk)

if __name__ == '__main__':
    if len(sys.argv) < 4:
        print("Usage: python3 sanitize_apk_resources.py <target_apk> <input_apk> <keystore_path> [alias] [pass]")
        sys.exit(1)
    alias = sys.argv[4] if len(sys.argv) > 4 else "qwerton"
    pwd = sys.argv[5] if len(sys.argv) > 5 else "qwerton"
    sanitize_apk(sys.argv[1], sys.argv[2], sys.argv[3], alias, pwd)
