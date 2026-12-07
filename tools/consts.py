#!/usr/bin/env python3
# Decode the hidden constants in libmyapplication.so (arm64-v8a).
#
#   consts.py libmyapplication.so [base.apk]
#
# Addresses are Ghidra addresses (image base 0x100000). They are mapped
# to file offsets through the ELF PT_LOAD table, not assumed.

import hashlib
import struct
import sys

GHIDRA_BASE = 0x100000

so = open(sys.argv[1], "rb").read()
assert so[:5] == b"\x7fELF\x02", "want a 64-bit ELF"

phoff, = struct.unpack_from("<Q", so, 0x20)
phentsize, phnum = struct.unpack_from("<HH", so, 0x36)
loads = []
for i in range(phnum):
    p_type, _, off, vaddr, _, filesz = struct.unpack_from("<IIQQQQ", so, phoff + i * phentsize)
    if p_type == 1:
        loads.append((vaddr, off, filesz))


def rd(addr, n):
    va = addr - GHIDRA_BASE
    for vaddr, off, filesz in loads:
        if vaddr <= va < vaddr + filesz:
            return so[off + va - vaddr: off + va - vaddr + n]
    raise ValueError(hex(addr))


# alfamartDiGangPerempatan (0x1ca7f0): 52 bytes in four .rodata chunks,
# XOR 0x5a, decoded in place until a byte decodes to NUL.
enc = rd(0x132220, 16) + rd(0x132340, 16) + rd(0x1322e0, 16) + rd(0x1325c0, 4)
url = bytes(b ^ 0x5a for b in enc).partition(b"\0")[0].rstrip(b"Z")

# makanSeblakMangKosong5k (0x1ca888): keys split between .rodata and
# immediates ('f', "at").
keys = (rd(0x132780, 4) + b"f", rd(0x1326f8, 8) + b"at", rd(0x132698, 4))

# FUN_001cb0a4: /proc/self/maps needles and expected hash of apk[:0x19000].
needles = (rd(0x132450, 16), rd(0x132548, 4))
want = rd(0x1350fc, 64).decode()

print("licence url   ", url.decode())
print("json keys     ", *(k.decode() for k in keys))
print("maps needles  ", *(n.decode() for n in needles))
print("apk sha256    ", want)

if len(sys.argv) > 2:
    got = hashlib.sha256(open(sys.argv[2], "rb").read()[:0x19000]).hexdigest()
    print("apk[:0x19000] ", got, "ok" if got == want else "MISMATCH (TAMPER=1)")
