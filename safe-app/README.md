# Nexa Safe

Versi aman dari alat draft CapCut yang dianalisa di repo ini
(`com.nexa_kitsune` 1.0). Ditulis ulang dari nol (clean-room) berdasarkan
perilaku yang didokumentasikan di `../Documentation/`. Tidak ada kode,
library native, atau aset dari APK asli yang disalin.

## Bedanya dengan aplikasi asli

| Masalah di aplikasi asli | Nexa Safe |
|---|---|
| F1: setiap crash mengirim `logcat` (termasuk log CapCut) dan info perangkat ke chat Telegram | Tidak ada izin `INTERNET`. Tidak ada kode jaringan sama sekali. |
| F2: lisensi online, `ANDROID_ID` ditulis ke Firebase tanpa autentikasi | Tanpa lisensi, tanpa ID perangkat, tanpa akun. |
| F3: `su -mm -c` dengan path tanpa escape, `chmod 666`, `rm -rf` otomatis pada folder draft setelah setiap operasi | Mode root memakai daftar perintah tetap (`core/RootCommands.kt`): setiap argumen di-single-quote, path dikunci di dalam `/data/data/<capcut>/files/`, isi file lewat stdin/stdout, tidak ada `rm -rf` atau `chmod`. File ditimpa di tempat sehingga owner dan label SELinux CapCut tetap. Folder rusak hanya dipindahkan ke `_nexa_safe_trash/` setelah konfirmasi. Mode folder (tanpa root) tetap ada. |
| F4: 300 komponen BlackBox exported tanpa permission | Tanpa BlackBox/virtual engine. Hanya activity launcher yang exported. |
| F5: anti-tamper yang diam-diam merusak fitur | Tidak ada. Sumber terbuka di folder ini. |
| Draft ditimpa langsung | Setiap tulis didahului backup ke penyimpanan privat aplikasi, ringkasan perubahan ditampilkan sebelum disimpan, hasil tulis dibaca ulang dan dibandingkan (dikembalikan otomatis bila beda), dan ada layar Pulihkan. |
| 306 izin di manifest | 0 izin (`aapt2 dump permissions` kosong). Tidak ada library `.so`. Backup Android dimatikan. |

## Fitur

Pemetaan ke fitur aplikasi asli:

| Aplikasi asli | Nexa Safe |
|---|---|
| Style / AutoJJ | **Beat sync.** Efek dan overlay draft master disalin ke draft baru; Titik Kuning ke-n master dipetakan ke Titik Kuning ke-n draft baru (linear di antaranya, digeser di luar rentang). Keyframe ikut dipetakan, material disalin dengan ID baru, efek yang terikat klip diikat ulang. Master tidak diubah. |
| TimeLine: salin/tempel wadah | **Bundle efek.** Salin efek yang terikat ke satu klip (atau semua efek yang mulai di rentang klip), tempel ke klip lain di draft mana pun: regangkan, timing asli, atau ikuti Titik Kuning. |
| TimeLine: MiniTimeline, editor efek, kurva | **Timeline & editor efek.** Gambar timeline (segmen per track, Titik Kuning, tanda keyframe; ketuk untuk memilih). Edit nilai dasar `adjust_params` efek atau transform klip (posisi, skala, rotasi, opasitas), tambah/ubah/hapus keyframe, dan kurva bezier per langkah lewat editor kurva yang bisa diseret atau 5 kurva siap pakai. Kurva ditulis ke `keyframe_graph_list` seperti CapCut. |
| TimeLine: preset beat | **Preset beat.** Pola denyut / bergantian / naik bertahap pada Titik Kuning di dalam segmen; setiap N beat, mulai dari beat ke-n, persen tahan, persen geser, kurva. Ada preset bawaan (geser horizontal/vertikal, denyut intensitas, zoom ketukan) dan preset sendiri bisa disimpan. |
| MediaHelper | **Ganti media.** Ganti path video/foto, crop di-reset, ukuran diperbarui, segmen dipendekkan bila video baru lebih pendek. |
| Xml (Alight Motion) | **Import Alight Motion, offline.** Pilih file `.xml`/`.zip` dari HP, atau **ambil langsung dari Alight Motion (root)**: setelah link share di-import di aplikasi AM, Nexa Safe menampilkan file proyek di `/data/data/com.alightcreative.motion/files` (hanya dibaca, tidak ada unduhan). Bookmark → Titik Kuning di lagu; keyframe posisi/skala/rotasi/opasitas layer → keyframe klip (dengan easing); efek AM → efek CapCut yang disalin dari "draft pustaka" lewat tabel nama yang bisa diedit. |
| DraftCleaner | **Periksa draft rusak.** Hanya atas permintaan, tampil daftar dulu, dipindahkan ke trash, tidak dihapus. |
| — | **Pulihkan backup** dan **log perintah root**. |

Yang sengaja tidak dibuat:

- **NexSync / "REUP".** Mengubah template CapCut milik kreator lain
  menjadi draft yang bisa diedit dan diunggah ulang. Itu mengambil karya
  orang lain, jadi tidak dibuat.
- **Box (BlackBox).** Sandbox ini sumber F1 (logcat CapCut terkirim) dan
  F4 (300 komponen terbuka). Dengan mode root, Nexa Safe langsung bekerja
  di folder CapCut asli, jadi sandbox tidak diperlukan.
- **Unduh proyek Alight Motion dari link.** Aplikasi asli memanggil cloud
  function `requestProjectDownload` dan storage milik Alight Motion. Itu butuh
  izin internet, dan saat dicoba (Desember 2026) server membalas
  `500 INTERNAL` untuk link yang sah, jadi jalur itu sudah tidak bekerja.
  Gantinya: import link di aplikasi AM, lalu ambil proyeknya lewat root.
- **ID efek CapCut yang ditanam di program dan template "gelombang".**
  Efek diambil dari draft pustaka Anda sendiri, sehingga setiap efek yang
  ditulis memang pernah dibuat CapCut di HP itu.

## Mode root (default)

Langsung bekerja di `/data/data/com.lemon.lvoverseas/files/newdrafts`
(nama paket bisa diganti di layar utama). Izin root diberikan lewat
Magisk/KernelSU saat pertama dipakai; manifest tetap tanpa izin apa pun.

Setiap simpan:
1. (opsional, default aktif) `am force-stop` CapCut supaya tidak menimpa
   balik draft dari memori;
2. timeline lama dibaca dan disimpan ke backup privat aplikasi;
3. file ditimpa lewat `[ -f 'path' ] && cat > 'path'` dengan isi dari stdin;
4. file dibaca ulang dan dibandingkan; bila beda, backup ditulis kembali;
5. (opsional) `mini_draft.json` dibackup lalu dihapus (hanya file itu).

Semua perintah yang dijalankan bisa dilihat di "Log perintah root".
`RootFlowTest` menjalankan urutan perintah ini dengan `sh` sungguhan pada
folder tiruan, termasuk nama folder berisi `$(...)`, kutip, dan spasi.

## Mode folder (tanpa root)

Salin folder `newdrafts` ke penyimpanan bersama, pilih folder itu,
olah, lalu salin kembali. Tutup CapCut sebelum menyalin kembali.

## Batasan

- Backup ada di penyimpanan privat aplikasi dan ikut terhapus jika
  aplikasi di-uninstall.
- Mode root diuji dengan `sh` di Linux; di HP perintahnya dijalankan
  toybox (find, stat, mv) yang mendukung opsi yang sama, tapi belum dicoba
  di perangkat.
- Format XML Alight Motion tidak terdokumentasi. Parser mengikuti nama
  elemen yang dipakai importer aslinya (`scene`, `shape`, `embedScene`,
  `bookmark t=`, `effect id=`, `kf`, `cubicBezier`) dan diuji dengan XML
  buatan sendiri, belum dengan file AM sungguhan. Satuan posisi AM (piksel)
  diubah ke satuan CapCut (setengah kanvas dari tengah, y ke atas).
  Kirim satu contoh file AM bila hasilnya meleset.
- "Ambil dari Alight Motion (root)" mencari file di bawah folder `files` AM
  yang berakhiran `.xml`/`.zip`/`.amp` atau berisi `<scene` (maks. 20 MB),
  karena letak pasti proyek AM belum dicek di perangkat. Folder AM hanya
  dibaca (`find`, `stat`, `cat`); `AmRootCommandsTest` mengujinya dengan `sh`.
- Tabel efek AM → CapCut bawaan hanya tebakan nama; sesuaikan dengan nama
  efek di draft pustaka Anda.
- Skema draft CapCut tidak terdokumentasi resmi. Logika diuji pada draft
  buatan tangan dan pada JSON format CapCut asli dari aset APK yang
  dianalisa (`res/assets/assets_wave_templates/kotak_1.json`), tetapi belum
  dicoba di perangkat dengan CapCut sungguhan. Selalu simpan backup.
- Ganti media: CapCut membuka file lewat path. Untuk file dari "Penyimpanan
  internal" path ditebak otomatis; dari sumber lain (Galeri, Drive) path
  harus dilengkapi sendiri di dialog.

## Struktur

```
core/   logika draft murni Kotlin/JVM (Gson), dites dengan JUnit
        Draft, TimeMap/BeatMap, SegmentCloner, BeatSync,
        EffectBundle, MediaReplace, DraftScan, KeyframeEditor,
        Bezier, BeatPreset, AlightMotion, AmImport
core/   RootCommands: semua perintah shell mode root + parser outputnya
        AmRootCommands: baca-saja proyek Alight Motion lewat root
app/    UI Android (Activity platform, tanpa AppCompat)
        DraftStore -> RootSource (su) atau SafSource (folder),
        BackupStore, RootShell, TimelineView, CurveView,
        layar editor, import AM, Pulihkan
```

## Build

Butuh JDK 17+ dan Android SDK (platform 36).

```bash
./gradlew :core:test
```

```bash
./gradlew :app:assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk` (debug-signed; untuk rilis
tanda tangani dengan kunci sendiri).
