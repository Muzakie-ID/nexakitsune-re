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
| F3: `su -mm -c` dengan path tanpa escape; `rm -rf` otomatis pada folder draft setelah setiap operasi | Tanpa root, tanpa shell, tanpa `system()`. Semua file lewat Storage Access Framework. Tidak ada yang dihapus permanen: pemeriksa draft hanya memindahkan ke `_nexa_safe_trash/` setelah konfirmasi. |
| F4: 300 komponen BlackBox exported tanpa permission | Tanpa BlackBox/virtual engine. Hanya activity launcher yang exported. |
| F5: anti-tamper yang diam-diam merusak fitur | Tidak ada. Sumber terbuka di folder ini. |
| Draft ditimpa langsung | Setiap tulis didahului backup ke `_nexa_safe_backups/<draft>/<waktu>/`, dan ringkasan perubahan ditampilkan sebelum disimpan. |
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

## Batasan

- Draft CapCut ada di penyimpanan internal CapCut
  (`/data/data/com.lemon.lvoverseas/files/newdrafts`), yang tidak bisa dibuka
  aplikasi lain tanpa root. Nexa Safe tidak memakai root. Alurnya: salin
  folder `newdrafts` (atau draft tertentu) ke penyimpanan bersama, pilih
  folder itu di aplikasi, olah, lalu salin kembali. Tutup CapCut sebelum
  menyalin kembali.
- Opsi "paksa CapCut memuat ulang" memindahkan
  `attachment/patch/mini_draft.json` ke folder backup, sama seperti aplikasi
  asli menghapusnya, supaya CapCut membangun ulang cache dari timeline yang
  diedit.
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
app/    UI Android (Activity platform, tanpa AppCompat),
        DraftStore = semua akses file lewat SAF + backup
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
