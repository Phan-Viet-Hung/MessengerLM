#!/usr/bin/env python3
"""Validate rebuilt DEX files: checksums, sorted string ids, class parity."""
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
    ss = raw_strings(b)
    tsz, toff = struct.unpack_from('<II', b, 0x40)
    csz, coff = struct.unpack_from('<II', b, 0x60)
    types = [ss[struct.unpack_from('<I', b, toff + 4 * i)[0]] for i in range(tsz)]
    return {types[struct.unpack_from('<I', b, coff + 32 * i)[0]].decode('utf-8', 'replace')
            for i in range(csz)}


def check(orig_path, new_path):
    o = Path(orig_path).read_bytes()
    n = Path(new_path).read_bytes()
    name = Path(new_path).name
    assert n[:8] == b'dex\n035\x00', (name, n[:8])
    assert struct.unpack_from('<I', n, 32)[0] == len(n), (name, 'file_size')
    assert n[12:32] == hashlib.sha1(n[32:]).digest(), (name, 'sha1')
    assert struct.unpack_from('<I', n, 8)[0] == zlib.adler32(n[12:]) & 0xFFFFFFFF, (name, 'adler')
    ss = raw_strings(n)
    assert all(MARKER not in s for s in ss), (name, 'rename artifact left')
    ks = [sort_key(s) for s in ss]
    assert all(ks[i] < ks[i + 1] for i in range(len(ks) - 1)), (name, 'string ids not sorted')
    oc = class_descriptors(o)
    nc = class_descriptors(n)
    assert oc == nc, (name, 'class sets differ', len(oc), len(nc))
    ocls = struct.unpack_from('<I', o, 0x60)[0]
    ncls = struct.unpack_from('<I', n, 0x60)[0]
    ometh = struct.unpack_from('<I', o, 0x58)[0]
    nmeth = struct.unpack_from('<I', n, 0x58)[0]
    assert ocls == ncls and ometh == nmeth, (name, 'counts', ocls, ncls, ometh, nmeth)
    print('  OK %-14s classes=%d methods=%d strings %d -> %d size %d -> %d'
          % (name, ncls, nmeth, struct.unpack_from('<I', o, 0x38)[0], len(ss), len(o), len(n)))


if __name__ == '__main__':
    src = Path(sys.argv[1])
    dst = Path(sys.argv[2])
    names = ['classes.dex', 'classes2.dex', 'classes3.dex', 'classes5.dex', 'classes10.dex',
             'classes12.dex', 'classes13.dex', 'classes14.dex', 'classes15.dex']
    for nm in names:
        check(src / nm, dst / nm)
