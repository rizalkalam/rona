# rona.

Aplikasi Android untuk remaja: cek risiko keluhan kesehatan reproduksi, edukasi, kuis, kamus tubuh, rawat diri, pengingat, dan bantuan darurat.

Status: tahap fondasi. Splash screen dan tampilan Beranda sudah ada. Data masih tiruan.

## Persiapan

1. Pasang Android Studio versi stabil terbaru. Semua anggota memakai versi yang sama.
2. Minta undangan ke repository GitHub dan file Figma.
3. Clone lewat Android Studio (**Clone Repository**) atau:
   ```bash
   git clone https://github.com/rizalkalam/rona.git
   ```
4. Tunggu sinkronisasi Gradle selesai. JDK 25 untuk Gradle diunduh otomatis, jadi butuh internet.
5. Sambungkan HP (aktifkan USB debugging) atau buat emulator, lalu tekan **Run**. Minimal Android 8.0.

## Perintah

```bash
./gradlew assembleDebug        # build APK
./gradlew testDebugUnitTest    # unit test
./gradlew installDebug         # pasang ke HP atau emulator
```

Di PowerShell pakai `.\gradlew.bat`.

## Dokumen

| File | Isi |
|---|---|
| [PRD.md](docs/PRD.md) | Fitur dan aturan produk |
| [Architecture.md](docs/Architecture.md) | MVVM, struktur folder, versi |
| [Api.md](docs/Api.md) | Sambungan ke backend |
| [Design.md](docs/Design.md) | Warna, font, komponen, cara menerapkan Figma |
| [Rule.md](docs/Rule.md) | Aturan kode, Git, privasi, AI |
| [Phases.md](docs/Phases.md) | Tahap dan pembagian tugas |
| [Memory.md](docs/Memory.md) | Kondisi terakhir dan keputusan |
| [DESAIN-SISTEM-rona.md](docs/referensi/DESAIN-SISTEM-rona.md) | Diagram dan rute untuk lembar kerja |
| [PRD-rona-android.md](docs/referensi/PRD-rona-android.md) | PRD lengkap aplikasi Android |

Desain: [Figma rona.](https://www.figma.com/design/3C2bUhTPqg9YGh5aLcow9a/rona.?node-id=31-10025)

## Alur kerja harian

```bash
git switch main
git pull
git switch -c fitur/nama-tugas
# kerjakan dan coba di HP
git add <file yang diubah>
git commit -m "Tambah daftar artikel"
git push -u origin fitur/nama-tugas
# buka pull request
```

## Vibe coding dengan AI

`CLAUDE.md` membuat Claude Code membaca aturan proyek secara otomatis. Untuk AI lain, minta dulu:

> Baca docs/Memory.md, docs/Rule.md, docs/Architecture.md, dan docs/Design.md.

Contoh permintaan yang jelas:

> Kerjakan layar Edukasi sesuai docs/Phases.md fase 2. Frame Figma: (tempel link). Pakai data tiruan dan komponen yang sudah ada.

Tinjau hasil AI sebelum commit, terutama teks kesehatan dan hal yang menyangkut privasi.

## Masalah umum

- **`adb: more than one device`**: pilih perangkat dengan `adb -s <serial> ...`. Daftarnya lewat `adb devices`.
- **SDK tidak ditemukan**: buka proyek lewat Android Studio supaya `local.properties` dibuat.
- **Splash tidak muncul saat memutar HP**: memang hanya tampil saat aplikasi dibuka.
