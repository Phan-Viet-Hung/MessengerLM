#!/usr/bin/env python3
"""Build a non-clone MessengerLM APK from the modded clone.

Reverts the package rename `com.messenger.lovemeizu` -> `com.facebook.orca` in:
  * AndroidManifest.xml (binary AXML string pool)
  * every classes*.dex (in-place string data, checksums recomputed)

Class names never carried the clone package (Hush keeps DEX class names), so a
plain substring replace restores exactly the stock identity.
"""
import hashlib
import io
import os
import struct
import sys
import zipfile
import zlib

# The mod carries two rename artifacts:
#   com.messenger.lovemeizu  the clone's own identity -> stock package
#   com.facebook.lovemeizu   the modder's custom Facebook hand-off package -> stock literals
# The manifest's self-query goes back to Messenger; the added query that kept the
# custom Facebook hand-off package visible goes back to the stock Facebook app.
AXML_MAP = [
    (b'com.messenger.lovemeizu', b'com.facebook.orca'),
    (b'com.facebook.lovemeizu', b'com.facebook.katana'),
]
# In DEX, com.facebook.lovemeizu came from FacebookHandOff rewriting com.facebook.katana.
DEX_MAP = [
    (b'com.messenger.lovemeizu', b'com.facebook.orca'),
    (b'com.facebook.lovemeizu', b'com.facebook.katana'),
]
SRC = os.environ.get('SRC_APK')
DST = os.environ.get('DST_APK')

# ---------------------------------------------------------------- AXML


def uleb_read(b, o):
    r = 0
    s = 0
    while True:
        x = b[o]
        o += 1
        r |= (x & 0x7F) << s
        if not (x & 0x80):
            return r, o
        s += 7


def uleb_write(n):
    out = bytearray()
    while True:
        x = n & 0x7F
        n >>= 7
        out.append(x | 0x80 if n else x)
        if not n:
            return bytes(out)


def axml_decode(b, p, utf8):
    if utf8:
        _, p = uleb_read(b, p)
        n, p = uleb_read(b, p)
        return b[p:p + n].decode('utf-8', 'replace')
    n = struct.unpack_from('<H', b, p)[0]
    return b[p + 2:p + 2 + 2 * n].decode('utf-16le', 'replace')


def axml_encode(s, utf8):
    if utf8:
        raw = s.encode('utf-8')
        return uleb_write(len(raw)) + raw + b'\x00'
    raw = s.encode('utf-16le')
    return struct.pack('<H', len(raw) // 2) + raw + b'\x00\x00'


def patch_axml(src, mapping):
    b = bytearray(src)
    o = 8
    typ, hs, sz = struct.unpack_from('<HHI', b, o)
    assert typ == 0x0001, 'AXML does not start with a string pool'
    cnt, style_cnt, flags, strings_start, styles_start = struct.unpack_from('<IIIII', b, o + 8)
    utf8 = bool(flags & 0x100)
    offs = list(struct.unpack_from('<%dI' % cnt, b, o + hs))
    styles = b[o + styles_start:o + sz] if style_cnt else b''
    new_offsets = []
    data = bytearray()
    changed = 0
    for off in offs:
        s = axml_decode(b, o + strings_start + off, utf8)
        for old, new in mapping:
            if old in s:
                s = s.replace(old, new)
                changed += 1
        new_offsets.append(len(data))
        data += axml_encode(s, utf8)
    while len(data) % 4:
        data.append(0)
    new_strings_start = hs + 4 * (cnt + style_cnt)
    body = struct.pack('<%dI' % cnt, *new_offsets)
    if style_cnt:
        body += struct.pack('<%dI' % style_cnt,
                            *struct.unpack_from('<%dI' % style_cnt, b, o + hs + 4 * cnt))
    pool = bytearray()
    pool += struct.pack('<HHI', 0x0001, hs, 0)
    pool += struct.pack('<IIIII', cnt, style_cnt, flags, new_strings_start,
                        new_strings_start + len(data))
    pool += body
    assert len(pool) == new_strings_start, (len(pool), new_strings_start)
    pool += data
    pool += styles
    while len(pool) % 4:
        pool.append(0)
    struct.pack_into('<I', pool, 4, len(pool))
    out = bytearray(b[:o]) + pool + b[o + sz:]
    struct.pack_into('<I', out, 4, len(out))
    print('  AXML pool: %d strings, %d replacements, %d -> %d bytes'
          % (cnt, changed, len(b), len(out)))
    return bytes(out)

# ---------------------------------------------------------------- DEX


def read_mutf8_item(b, off):
    n, p = uleb_read(b, off)
    start = p
    cnt = 0
    end = p
    while cnt < n:
        c = b[end]
        if c < 0x80:
            end += 1
            cnt += 1
        elif c < 0xC0:
            end += 1
            cnt += 1
        elif c < 0xE0:
            end += 2
            cnt += 1
        elif c < 0xF0:
            end += 3
            cnt += 1
        else:
            end += 4
            cnt += 2
    return n, b[start:end], end, end + 1  # count, raw, raw_start, terminator


def patch_dex(src, name):
    b = bytearray(src)
    assert b[:4] == b'dex\n', 'not a dex: ' + name
    ssz, soff = struct.unpack_from('<II', b, 0x38)
    patched = set()
    total = 0
    for i in range(ssz):
        off = struct.unpack_from('<I', b, soff + 4 * i)[0]
        n, raw, raw_start, term = read_mutf8_item(b, off)
        if off in patched:
            continue
        new_raw = raw
        for old, new in DEX_MAP:
            if old in new_raw:
                new_raw = new_raw.replace(old, new)
        if new_raw == raw:
            continue
        if any(c >= 0x80 for c in raw):
            print('  SKIP non-ASCII string in %s at %d' % (name, off))
            continue
        if len(new_raw) > len(raw):
            raise SystemExit('replacement longer than original: ' + raw.decode())
        new_n = len(new_raw)  # ASCII: UTF-16 units == bytes
        # string_data_item: uleb(utf16_len), bytes, 0x00; pad the rest with zeros.
        item_start = off
        item_end = term
        enc = uleb_write(new_n) + new_raw + b'\x00'
        if len(enc) > item_end - item_start:
            raise SystemExit('encoded item overflows original in ' + name)
        b[item_start:item_end] = enc + b'\x00' * (item_end - item_start - len(enc))
        patched.add(off)
        total += 1
    if total:
        b[12:32] = hashlib.sha1(b[32:]).digest()
        struct.pack_into('<I', b, 8, zlib.adler32(b[12:]) & 0xFFFFFFFF)
        # verify every string item still decodes
        for i in range(ssz):
            off = struct.unpack_from('<I', b, soff + 4 * i)[0]
            read_mutf8_item(b, off)
    print('  %-12s %d string(s) rewritten, %d bytes' % (name, total, len(b)))
    return bytes(b)

# ---------------------------------------------------------------- zip

SIG_EXT = ('.sf', '.rsa', '.dsa', '.ec')


def is_signature(name):
    if not name.startswith('META-INF/'):
        return False
    base = name[len('META-INF/'):]
    if '/' in base:
        return False
    low = base.lower()
    return base == 'MANIFEST.MF' or low.endswith(SIG_EXT) or low.startswith('sig-')

# ---------------------------------------------------------------- main


def main():
    if not SRC or not DST:
        raise SystemExit('set SRC_APK and DST_APK')
    src = zipfile.ZipFile(SRC)
    out = zipfile.ZipFile(DST, 'w', zipfile.ZIP_DEFLATED, allowZip64=True)
    written = 0
    for info in src.infolist():
        if is_signature(info.filename):
            continue
        data = src.read(info.filename)
        if info.filename == 'AndroidManifest.xml':
            print('AndroidManifest.xml')
            data = patch_axml(data, [(a.decode(), b.decode()) for a, b in AXML_MAP])
        elif info.filename.startswith('classes') and info.filename.endswith('.dex'):
            nd = os.path.join(os.environ.get('NEWDEX_DIR', '/nonexistent'), info.filename)
            if os.path.exists(nd):
                data = open(nd, 'rb').read()
                print('  %-12s using rebuilt DEX (%d bytes)' % (info.filename, len(data)))
            else:
                data = patch_dex(data, info.filename)
        zi = zipfile.ZipInfo(info.filename, info.date_time)
        zi.compress_type = info.compress_type
        zi.external_attr = info.external_attr
        zi.internal_attr = info.internal_attr
        zi.create_system = info.create_system
        zi.extra = info.extra
        out.writestr(zi, data)
        written += 1
    out.close()
    src.close()
    print('entries written:', written)


if __name__ == '__main__':
    main()
