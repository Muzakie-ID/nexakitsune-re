#!/usr/bin/env python3
# Query ExportDecomp.java output.
#
#   gfn.py lib.c show NAME|ADDR ...      print functions, minus bare locals
#   gfn.py lib.c strings NAME [-d N]     literals reachable within N calls
#   gfn.py lib.c xref SYMBOL             functions that mention SYMBOL

import argparse
import re

HDR = re.compile(r"^/\* ([0-9a-f]{8}) (\S+) \*/$", re.M)
LOCAL = re.compile(r"^\s+(?:undefined\d*|u?long|u?int|byte|char|bool|code|ushort|size_t|void|float|double)\s+\**\w+(?:\s*\[\d+\])?;$")
LIT = re.compile(r'"((?:[^"\\\n]|\\.){3,})"')
CALL = re.compile(r"\b((?:thunk_)?FUN_[0-9a-f]{8})\(")


def load(path):
    src = open(path, encoding="utf-8", errors="replace").read()
    heads = list(HDR.finditer(src))
    funcs, by_addr = {}, {}
    for i, m in enumerate(heads):
        end = heads[i + 1].start() if i + 1 < len(heads) else len(src)
        funcs[m[2]] = src[m.start():end].rstrip()
        by_addr[m[1]] = m[2]
    return funcs, by_addr


def show(funcs, by_addr, names):
    for n in names:
        body = funcs.get(by_addr.get(n.lower().removeprefix("0x").zfill(8), n))
        if body is None:
            print(f"/* {n}: not found */")
            continue
        print("\n".join(l for l in body.splitlines() if l.strip() and not LOCAL.match(l)), end="\n\n")


def strings(funcs, root, depth):
    seen, queue = set(), [(root, 0)]
    while queue:
        name, d = queue.pop(0)
        if name in seen or name not in funcs:
            continue
        seen.add(name)
        lits = sorted(set(LIT.findall(funcs[name])))
        if lits:
            print("  " * d + name)
            for s in lits:
                print("  " * d + "  | " + s[:160])
        if d < depth:
            queue += [(c, d + 1) for c in CALL.findall(funcs[name])]


def xref(funcs, sym):
    pat = re.compile(r"\b%s\b" % re.escape(sym))
    for name, body in funcs.items():
        hits = len(pat.findall(body.split("\n", 1)[1] if "\n" in body else ""))
        if hits:
            print(f"{hits:4d}  {name}")


ap = argparse.ArgumentParser()
ap.add_argument("file")
sub = ap.add_subparsers(dest="cmd", required=True)
sub.add_parser("show").add_argument("names", nargs="+")
s = sub.add_parser("strings")
s.add_argument("name")
s.add_argument("-d", "--depth", type=int, default=2)
sub.add_parser("xref").add_argument("symbol")
a = ap.parse_args()

funcs, by_addr = load(a.file)
if a.cmd == "show":
    show(funcs, by_addr, a.names)
elif a.cmd == "strings":
    strings(funcs, a.name, a.depth)
else:
    xref(funcs, a.symbol)
