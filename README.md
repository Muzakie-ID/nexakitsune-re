# NexaKitsune 1.0 reverse engineering

Static reverse engineering of `com.nexa_kitsune` 1.0 (versionCode 1,
sha256 `c53b7c14...0704a1f1528`). The app is a CapCut and Alight
Motion editing tool. It runs CapCut inside an embedded BlackBox
virtual engine and rewrites CapCut draft JSON from a C++ native
library.

This repository holds the full decompilation (Java, resources, both
native libraries), the tools we used, and the analysis in plain text
under `Documentation/`.

## Result

Not classic malware. No credential theft, no SMS, contacts, call log
or location access in app code, no dynamic code loading, no C2. The
native libraries import no socket API. All network traffic comes from
six Java call sites (see the endpoint table).

What the user is not told:

| # | Behaviour | Impact | Where |
|---|---|---|---|
| F1 | Every crash in the host or in CapCut uploads `logcat -d` plus device build info to Telegram chat `-1003719573856` through `logs-sender-api.vercel.app`. Guests share the host UID, so CapCut's log lines are included. | High | `java/top/niunaijun/blackbox/utils/{SimpleCrashFix,LogSender}.java` |
| F2 | Licence activation writes `ANDROID_ID` to a Firebase RTDB that the client reads and writes with no auth token. The URL is XOR-0x5a hidden in native code. | Medium | `WelcomeActivity`, `o2/u2.java`, native `0x1ca7f0` |
| F3 | After every sync or import the app runs a shell sweep (as root in root mode) that `rm -rf`s every CapCut draft folder lacking `<name>/<name>.json`. Paths reach the shell unescaped. | Medium | native `DraftCleaner` `0x170598` |
| F4 | 300 BlackBox proxy components are exported with no permission. Inherited attack surface, not tested. | Untested | `res/AndroidManifest.xml` |
| F5 | APK integrity check. A modified APK gets a random 0..7 s delay and every tool redirected to the sandbox screen. | Low | native `0x1cb0a4` |

The 306-entry permission list is the BlackBox manifest template. It
says nothing about what the app does. Full reasoning in
[Documentation/verdict.txt](Documentation/verdict.txt).

## How the app works

```
                      +--------------------------------------+
  WelcomeActivity --> | GET  rtdb/keys/<key>.json            |  Firebase RTDB
     licence          | PUT  rtdb/keys/<key>/hwid.json       |  keamanan-d6151
                      +--------------------------------------+
        |  verdict from native makanSeblakMangKosong5k:
        |  SEBLAK_PEDAS ok, TAMBAH_KERUPUK bind, KUAH_BASI deny
        v
  HomeActivity  tiles -> native cariAlamatTukangBakso(name) -> class
        |
        +-- Style    AutoJJActivity        re-time effects of a master
        |                                  draft onto a new song's beats
        +-- NexSync  NexSyncActivity       graft a downloaded template's
        |                                  tracks/materials into a draft
        +-- TimeLine DaftarProyek/TimeLine copy/paste effect bundles,
        |                                  keyframe and curve editor,
        |                                  beat presets
        +-- Xml      AmActivity            Alight Motion project XML ->
        |                                  CapCut effects + keyframes
        +-- Box      BoxActivity           clone/launch CapCut in the
                                           BlackBox sandbox

  every feature:  read draft JSON -> native C++ edit -> cache tmp
                  -> cp -f into CapCut storage (su or sh)
                  -> DraftCleaner sweep

  CapCut storage  root:     /data/data/com.lemon.lvoverseas/files
                  non-root: <app>/blackbox/data/user/0/com.lemon.lvoverseas/files
```

Per-feature internals, with the JSON keys each native function reads
and writes, are in [Documentation/app.txt](Documentation/app.txt).

## Network endpoints

| Endpoint | Method | Data sent | Code |
|---|---|---|---|
| `https://keamanan-d6151-default-rtdb.firebaseio.com/keys/<key>.json` | GET | licence key | `java/o2/u2.java:65` |
| `https://keamanan-d6151-default-rtdb.firebaseio.com/keys/<key>/hwid.json` | PUT | `"<ANDROID_ID>"` | `java/com/nexa_kitsune/WelcomeActivity.java:69` |
| `https://logs-sender-api.vercel.app/api/-1003719573856/upload` | POST multipart | logcat dump, device build info | `java/top/niunaijun/blackbox/utils/LogSender.java:14` |
| `https://us-central1-alight-creative.cloudfunctions.net/requestProjectDownload` | POST JSON | `uid`, `pid` of a shared AM project | `java/p2/m.java:74` |
| `https://firebasestorage.googleapis.com/v0/b/alight-creative.appspot.com/o/<path>?alt=media` | GET | storage path | `java/p2/m.java:202` |
| user-pasted Alight Motion share link | GET, manual redirects | nothing | `java/p2/m.java:282` |
| `https://www.capcut.net/imlv/thirdparty-auth-redirect` | intercepted | TikTok OAuth result handed to CapCut | `java/top/niunaijun/blackbox/fake/service/ActivityManagerCommonProxy.java:391` |

Request bodies, headers and response formats are in
[Documentation/network.txt](Documentation/network.txt).

## Native obfuscation

The licence code hides behind joke names and XOR-encoded constants.

| JNI method | Ghidra addr | Real role |
|---|---|---|
| `WelcomeActivity.alfamartDiGangPerempatan` | `0x1ca7f0` | returns the RTDB base URL (52 bytes XOR `0x5a`) |
| `WelcomeActivity.makanSeblakMangKosong5k` | `0x1ca888` | licence verdict from `{aktif, expired_at, hwid}` |
| `HomeActivity.bayarParkirDuaRibu` | `0x1cbe1c` | runs the APK SHA-256 check, returns 1 |
| `HomeActivity.cariAlamatTukangBakso` | `0x1cbe30` | maps a tile name to an activity class |

`tools/consts.py` decodes every hidden constant and verifies
the integrity hash against the APK.

## Layout

```
.
+-- README.md
+-- apk/NexaKitsune_1.0.apk          the sample
+-- java/                            jadx 1.5.7, 3461 classes
|   +-- com/nexa_kitsune/            app classes (21, ~7.5k lines)
|   +-- top/niunaijun/blackbox/      BlackBox engine fork (309)
|   +-- black/                       framework reflection stubs (1188)
|   +-- o2/ p2/ g2/ ...              R8-renamed app and library code
+-- res/                             manifest, resources, assets, lib/
+-- native/arm64-v8a/                Ghidra 12.2 output
|   +-- libmyapplication.c           1951 functions
|   +-- libblackbox.c                451 functions
|   +-- *.symbols.txt *.strings.txt
+-- tools/
|   +-- ExportDecomp.java            Ghidra headless exporter
|   +-- gfn.py                       query the .c dump: show, strings, xref
|   +-- consts.py                    decode native constants, check APK hash
+-- Documentation/
```

R8 renamed most non-Activity classes. Useful entry points in the
renamed code:

| Class | Role |
|---|---|
| `o2/o1` | `ClientConfiguration` subclass passed to BlackBox |
| `o2/u2` | licence GET worker thread |
| `o2/t2` | licence verdict handler (UI thread) |
| `o2/w0` | Home tile click handler |
| `o2/e`, `o2/s1` | AutoJJ and NexSync workers |
| `o2/g1`, `o2/m1` | MediaHelper root copy and replace |
| `p2/m` | Alight Motion network client |
| `p2/n`, `p2/q0` | Alight Motion import pipeline |
| `g2/j.J0` | Java `su -mm` helper |

## Documentation

```
00-INDEX          file list
verdict.txt       findings, non-findings, recommendations
app.txt           feature logic, Java to native, JSON keys
network.txt       every endpoint, request and response
licensing.txt     licence protocol, verdict state machine, gating,
                  APK integrity check
telemetry.txt     crash log upload path
native.txt        JNI table, constants, globals, shell commands
blackbox.txt      virtual engine, hooks, OAuth bridge, VPN, exports
permissions.txt   manifest and the permission template
sample.txt        hashes, signer, contents
ioc.txt           indicators
reproduce.txt     tools, versions, commands
```

## Limits

Static analysis only. No device was attached, so no traffic capture
and no runtime hooks. The Firebase database and the Vercel relay were
not contacted. jadx could not decompile 10 methods. Ghidra decompiled
every function, but the C++ in the AM injector and AutoJJ is large
inlined `nlohmann::json` code, so for those parts we document the
data flow (keys read and written) and mark it as such, not the exact
arithmetic.

## Safe version

[`safe-app/`](safe-app/README.md) is a clean-room Android rewrite of the
NexaKitsune tools without F1 to F5: no permissions at all (no INTERNET),
no licence, no BlackBox, a root mode with fixed quoted commands (no
`rm -rf`, no `chmod`), a backup before every write, and nothing deleted
outright.
