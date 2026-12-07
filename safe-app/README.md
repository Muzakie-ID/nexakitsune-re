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

- **Beat sync (Auto JJ).** Efek dan overlay draft master disalin ke draft
  baru. Titik Kuning (beat manual) ke-n di master dipetakan ke Titik Kuning
  ke-n di draft baru, di antara dua titik waktunya diregangkan linear, di
  luar rentang hanya digeser. Keyframe ikut dipetakan. Material yang dipakai
  ikut disalin dengan ID baru. Efek yang terikat ke klip diikat ulang ke klip
  utama di bawahnya. Draft master tidak diubah.
- **Bundle efek.** Salin efek yang terikat ke satu klip (atau semua efek yang
  mulai di rentang klip) ke clipboard internal, lalu tempel ke klip lain di
  draft yang sama atau berbeda: regangkan, timing asli, atau ikuti Titik
  Kuning klip tujuan.
- **Ganti media.** Daftar `materials.videos`, ganti path ke file foto/video
  lain, crop di-reset, ukuran diperbarui, segmen dipendekkan bila video baru
  lebih pendek. Path hanya disimpan sebagai data JSON dan divalidasi.
- **Periksa draft rusak.** Mendaftar folder tanpa file timeline. Pengguna
  memilih, aplikasi memindahkan ke trash. Folder tersembunyi tidak disentuh.

Fitur NexSync/"REUP" (menjadikan template CapCut milik orang lain sebagai
draft yang bisa diedit) sengaja tidak dibuat.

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
        EffectBundle, MediaReplace, DraftScan
core/   RootCommands: semua perintah shell mode root + parser outputnya
app/    UI Android (Activity platform, tanpa AppCompat)
        DraftStore -> RootSource (su) atau SafSource (folder),
        BackupStore, RootShell, layar Pulihkan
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
