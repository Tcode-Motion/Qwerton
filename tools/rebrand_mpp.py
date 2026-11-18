#!/usr/bin/env python3
import os
import sys
import struct
import subprocess
import zipfile
import tempfile
import shutil

CLASS_REPLACEMENTS = {
    'PixelBoard Settings': 'Qwerton Settings',
    'PixelBoard settings': 'Qwerton settings',
    'PixelBoard Spell Checker Settings': 'Qwerton Spell Checker Settings',
    'PixelBoard Spell Checker': 'Qwerton Spell Checker',
    'PixelBoard updates': 'Qwerton updates',
    'PixelBoard-Updates': 'Qwerton-Updates',
    'PixelBoard-updates': 'Qwerton-updates',
    'Actualizaciones de PixelBoard': 'Actualizaciones de Qwerton',
    'Aggiornamenti PixelBoard': 'Aggiornamenti Qwerton',
    'Aktualizacje PixelBoard': 'Aktualizacje Qwerton',
    'Atualizações do PixelBoard': 'Atualizações do Qwerton',
    'Cập nhật PixelBoard': 'Cập nhật Qwerton',
    'Mises à jour de PixelBoard': 'Mises à jour de Qwerton',
    'Pembaruan PixelBoard': 'Pembaruan Qwerton',
    'PixelBoard güncellemeleri': 'Qwerton güncellemeleri',
    'PixelBoard अपडेट': 'Qwerton अपडेट',
    'PixelBoard 更新': 'Qwerton 更新',
    'PixelBoard 업데이트': 'Qwerton 업데이트',
    'PixelBoardのアップデート': 'Qwertonのアップデート',
    'Обновления PixelBoard': 'Обновления Qwerton',
    'Оновлення PixelBoard': 'Оновлення Qwerton',
    'تحديثات PixelBoard': 'تحديثات Qwerton',
    'อัปเดต PixelBoard': 'อัปเดต Qwerton',
    'https://github.com/Akshayykadam/PixelBoard': 'https://github.com/Tcode-Motion/Qwerton',
    'https://github.com/Akshayykadam': 'https://github.com/Tcode-Motion',
    '>PixelBoard Settings<': '>Qwerton Settings<',
    '>PixelBoard Spell Checker Settings<': '>Qwerton Spell Checker Settings<',
    '>PixelBoard Spell Checker<': '>Qwerton Spell Checker<',
    'PixelBoard': 'Qwerton'
}

def rewrite_class_utf8(data, replacements):
    magic, minor, major, cp_count = struct.unpack('>IHHH', data[:10])
    idx = 1
    off = 10
    new_cp = bytearray(data[:10])
    
    while idx < cp_count:
        tag = data[off]
        off += 1
        if tag == 1: # Utf8
            length, = struct.unpack('>H', data[off:off+2])
            off += 2
            val = data[off:off+length].decode('utf-8', errors='replace')
            off += length
            
            # Do NOT rewrite class / package names
            if (val.startswith('Lcom/akshaykadam/pixelboard/') or 
                val.startswith('com/akshaykadam/pixelboard/') or
                val.startswith('com.akshaykadam.pixelboard.extension')):
                new_val = val
            elif val.startswith('$i$a$') or val.startswith('$this$'):
                new_val = val
            else:
                new_val = val
                for k, v in replacements.items():
                    if k in new_val:
                        new_val = new_val.replace(k, v)
            
            new_bytes = new_val.encode('utf-8')
            new_cp.append(1)
            new_cp.extend(struct.pack('>H', len(new_bytes)))
            new_cp.extend(new_bytes)
        elif tag in (7, 8, 16, 19, 20):
            new_cp.append(tag)
            new_cp.extend(data[off:off+2])
            off += 2
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            new_cp.append(tag)
            new_cp.extend(data[off:off+4])
            off += 4
        elif tag in (5, 6):
            new_cp.append(tag)
            new_cp.extend(data[off:off+8])
            off += 8
            idx += 1
        elif tag == 15:
            new_cp.append(tag)
            new_cp.extend(data[off:off+3])
            off += 3
        else:
            raise ValueError(f'Unknown tag {tag} at offset {off-1}')
        idx += 1
        
    return bytes(new_cp) + data[off:]

def rebrand_mpp(mpp_path, repo_root):
    tools_dir = os.path.join(repo_root, 'tools')
    patcher_jar = os.path.join(tools_dir, 'patcher.jar')
    rebrand_dex_class = os.path.join(tools_dir, 'RebrandDex.class')

    if not os.path.exists(rebrand_dex_class):
        print("Compiling RebrandDex.java...")
        cmd = ['javac', '-cp', patcher_jar, os.path.join(tools_dir, 'RebrandDex.java')]
        subprocess.check_call(cmd)

    icons_src_dir = os.path.join(repo_root, 'pixelboard-patches', 'patches', 'src', 'main', 'resources', 'icons')

    temp_dir = tempfile.mkdtemp()
    temp_mpp = os.path.join(temp_dir, 'patched.mpp')

    try:
        with zipfile.ZipFile(mpp_path, 'r') as zin, zipfile.ZipFile(temp_mpp, 'w', compression=zipfile.ZIP_DEFLATED) as zout:
            for item in zin.infolist():
                data = zin.read(item.filename)

                # Inject updated 48% icons if matching
                if item.filename.startswith('icons/'):
                    rel_icon = item.filename[len('icons/'):]
                    local_icon_path = os.path.join(icons_src_dir, rel_icon)
                    if os.path.isfile(local_icon_path):
                        with open(local_icon_path, 'rb') as f:
                            data = f.read()
                        print(f"Updated icon asset in MPP: {item.filename} ({len(data)} bytes)")

                if item.filename in ('classes.dex', 'extensions/pixelboard-patches.rve'):
                    # Write to temp file and run RebrandDex
                    raw_in = os.path.join(temp_dir, 'in.dex')
                    raw_out = os.path.join(temp_dir, 'out.dex')
                    with open(raw_in, 'wb') as f:
                        f.write(data)
                    
                    cmd = ['java', '-cp', f"{patcher_jar};{tools_dir}", 'RebrandDex', raw_in, raw_out]
                    subprocess.check_call(cmd)
                    
                    with open(raw_out, 'rb') as f:
                        data = f.read()
                    print(f"Processed DEX: {item.filename} (new size: {len(data)})")

                elif item.filename.endswith('.class'):
                    if b'PixelBoard' in data:
                        data = rewrite_class_utf8(data, CLASS_REPLACEMENTS)
                        print(f"Rewrote constant pool in class: {item.filename}")

                elif item.filename.endswith('.json'):
                    text = data.decode('utf-8', errors='replace')
                    text = text.replace('PixelBoard', 'Qwerton')
                    text = text.replace('Akshayykadam/PixelBoard', 'Tcode-Motion/Qwerton')
                    text = text.replace('https://github.com/Akshayykadam', 'https://github.com/Tcode-Motion')
                    data = text.encode('utf-8')
                    print(f"Rebranded JSON: {item.filename}")

                zout.writestr(item, data)

        shutil.copy2(temp_mpp, mpp_path)
        print(f"Successfully updated: {mpp_path}")

    finally:
        shutil.rmtree(temp_dir, ignore_errors=True)

if __name__ == '__main__':
    repo_root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    mpp_path = os.path.join(repo_root, 'patches', 'PixelBoard.mpp')
    rebrand_mpp(mpp_path, repo_root)
