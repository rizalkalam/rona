# Arsitektur

Kotlin, Jetpack Compose, Material 3, pola **MVVM** dengan data satu arah.

```
Screen  →  ViewModel  →  Repository  →  sumber data (tiruan / Room / Retrofit)
   ↑___________ uiState (StateFlow) ___________|
```

## Struktur folder

`app/src/main/java/com/example/rona/`

```text
├── MainActivity.kt
├── ui/
│   ├── theme/          warna, tipografi, bentuk
│   ├── component/      komponen bersama (LogoRona)
│   ├── navigation/     navigasi bawah, nanti NavHost dan rute
│   ├── splash/         SplashScreen
│   ├── beranda/        BerandaScreen
│   └── cek/  edukasi/  belajar/  rawatdiri/  profil/  pengingat/  bantuan/  akun/
├── data/
│   ├── model/          data class
│   ├── repository/     interface dan implementasinya
│   ├── local/          Room, DataStore
│   └── remote/         Retrofit
└── di/                 memilih repository tiruan atau asli
```

Saat ini `data/`, `di/`, dan sebagian folder `ui/` masih kosong.

## Aturan lapisan

- Satu fitur berisi `XxxScreen.kt`, `XxxViewModel.kt`, dan `XxxUiState`.
- Screen tidak memanggil Retrofit atau Room langsung.
- `_uiState` private, `uiState` publik.
- Screen menerima data dan lambda sebagai parameter, supaya bisa di-preview.
- Repository selalu berupa interface. Implementasi tiruan dibuat lebih dulu.
- Setiap layar yang memuat data punya empat keadaan: memuat, berhasil, kosong, gagal (dengan Coba lagi).

## Cek risiko

Sistem pakar dengan forward chaining dan Certainty Factor, berjalan di HP.

- Tanda bahaya terpenuhi → kuesioner berhenti, hasil darurat.
- `CF gabungan = CF1 + CF2 × (1 − CF1)`, kondisi ditampilkan jika CF ≥ 0,5.
- Jawaban hanya disimpan di memori.

Rute, class diagram, ERD, dan sequence diagram ada di [DESAIN-SISTEM-rona.md](referensi/DESAIN-SISTEM-rona.md). Nama folder di kode mengikuti dokumen ini.

## Belajar interaktif

Mitos atau fakta, kuis, dan kamus memakai `BelajarRepository`, dengan satu ViewModel per layar di `ui/belajar/`. Isinya ada di HP, jadi bisa dipakai offline. Jawaban dan skor kuis hanya ada di memori.

## API (Retrofit)

Dipakai untuk daftar, masuk, dan keluar, lihat [Api.md](Api.md). Polanya: interface API di `data/remote/`, implementasi repository di `data/repository/`, lalu dipilih di `di/`. Sesi disimpan di `data/local/`.

## Versi

| Alat | Versi |
|---|---|
| Android Gradle Plugin | 9.4.1 |
| Gradle | 9.6.0 |
| Kotlin | 2.2.10 |
| Compose BOM | 2026.02.01 |
| JDK untuk Gradle daemon | 25 |
| compileSdk / targetSdk | 37 |
| minSdk | 26 (Android 8.0) |

Versi library hanya diatur di `gradle/libs.versions.toml`.
