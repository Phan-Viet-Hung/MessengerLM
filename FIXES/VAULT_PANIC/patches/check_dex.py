#!/usr/bin/env python3
"""Static checks for the rebuilt dex files used by the vault build.

Checks the dex header (size, SHA-1, Adler-32), that string_ids stay sorted,
that the class set is unchanged and that the 64K limits still hold. Method-id
counts may grow because new external method references were added.
"""
import hashlib
import struct
import sys
import zlib
from pathlib import Path

MARKER = b'lovemeizu'


def uleb(b, o):
    r = 0
    s = 0
    while True:
        x = b[o]
        o += 1
        r |= (x & 0x7F) << s
        if not (x & 0x80):
            return r, o
        s += 7


def raw_strings(b):
    ssz, soff = struct.unpack_from('<II', b, 0x38)
    out = []
    for i in range(ssz):
        off = struct.unpack_from('<I', b, soff + 4 * i)[0]
        n, p = uleb(b, off)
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
        out.append(b[p:end])
    return out


def sort_key(raw):
    s = raw.replace(b'\xc0\x80', b'\x00').decode('utf-8', 'surrogatepass')
    return s.encode('utf-16-be', 'surrogatepass')


def class_descriptors(b):
    strings = raw_strings(b)
    tsz, toff = struct.unpack_from('<II', b, 0x40)
    csz, coff = struct.unpack_from('<II', b, 0x60)
    types = [strings[struct.unpack_from('<I', b, toff + 4 * i)[0]] for i in range(tsz)]
    return {types[struct.unpack_from('<I', b, coff + 32 * i)[0]].decode('utf-8', 'replace')
            for i in range(csz)}


def check(orig_path, new_path):
    orig = Path(orig_path).read_bytes()
    new = Path(new_path).read_bytes()
    name = Path(new_path).name
    assert new[:4] == b'dex\n', (name, 'not a dex')
    assert struct.unpack_from('<I', new, 32)[0] == len(new), (name, 'file_size')
    assert new[12:32] == hashlib.sha1(new[32:]).digest(), (name, 'sha1')
    assert struct.unpack_from('<I', new, 8)[0] == zlib.adler32(new[12:]) & 0xFFFFFFFF, (name, 'adler')
    strings = raw_strings(new)
    assert all(MARKER not in s for s in strings), (name, 'clone artifact')
    keys = [sort_key(s) for s in strings]
    assert all(keys[i] < keys[i + 1] for i in range(len(keys) - 1)), (name, 'string_ids not sorted')
    assert class_descriptors(orig) == class_descriptors(new), (name, 'class set changed')
    methods = struct.unpack_from('<I', new, 0x58)[0]
    fields = struct.unpack_from('<I', new, 0x50)[0]
    assert methods <= 65535 and fields <= 65535, (name, '64K limit', methods, fields)
    print('  OK %-14s classes=%d methods=%d fields=%d' % (
        name, struct.unpack_from('<I', new, 0x60)[0], methods, fields))


if __name__ == '__main__':
    src = Path(sys.argv[1])
    dst = Path(sys.argv[2])
    names = ['classes.dex', 'classes9.dex', 'classes10.dex', 'classes14.dex']
    for name in names:
        check(src / name, dst / name)
