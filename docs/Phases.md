# Tahap pengerjaan

Fase 0 dan 1 dikerjakan satu orang sampai masuk `main`, baru fitur lain dikerjakan paralel.

## Fase 0: Fondasi
- [x] Proyek Android, struktur folder
- [x] Tema dan font dari Figma
- [x] Splash screen
- [x] Beranda (tampilan saja)
- [x] Masuk ke `main` lewat PR
- [ ] Keputusan nama package
- [ ] Ikon aplikasi (masih bawaan Android)

## Fase 1: Navigasi
- [x] Navigation Compose, NavHost, rute
- [x] Tab bawah berpindah layar
- [x] Tombol Beranda membuka tujuan yang benar
- [x] Ubah tab menjadi Beranda, Edukasi, Rawat diri, Profil
- [x] Tombol lonceng di Beranda membuka Pengingat

## Fase 2: Edukasi dan Rawat diri (contoh pola MVVM)
- [x] Model, `ArtikelRepository`, data tiruan
- [x] Daftar, saring, cari, detail artikel
- [x] Empat keadaan layar
- [ ] Unit test ViewModel (butuh `kotlinx-coroutines-test`)
- [x] Semua topik edukasi
- [x] Tips "Kebiasaan setiap hari" (teks sementara)
- [x] Panduan Rawat diri sebagai langkah bernomor, saling menautkan dengan artikel

### Belajar interaktif (di dalam Edukasi)
- [x] Model, `BelajarRepository`, data tiruan (baru 5 jurnal untuk mitos atau fakta)
- [x] Mitos atau fakta (148–153)
- [ ] Kuis singkat dengan skor (154–159) dan unit test skornya
- [ ] Kamus tubuh (160–162)

## Fase 3: Cek risiko
- [x] Basis pengetahuan tiruan dan `MesinInferensi` beserta unit test
- [x] Pilih usia, jalur, keluhan
- [x] Satu layar pertanyaan dan satu layar hasil

## Fase 4: Bantuan dan layanan
- [ ] Bantuan darurat (offline)
- [ ] Cari layanan, catatan gejala

## Fase 5: Pengingat
- [ ] Daftar, atur, hapus pengingat
- [ ] WorkManager dan notifikasi

## Fase 6: Akun
Daftar, masuk, dan keluar sudah tersedia di server, jadi bisa langsung disambungkan. Langkahnya ada di [Api](Api.md).

- [x] Izin `INTERNET`, library Retrofit, dan `API_BASE_URL`
- [x] `AkunApi`, `KlienApi`, dan `HasilApi`
- [x] `ApiAkunRepository` untuk daftar, masuk, dan keluar
- [x] Sesi di DataStore dengan token terenkripsi
- [x] `allowBackup="false"`
- [x] Pesan kesalahan di layar Masuk dan Daftar
- [ ] Unit test ViewModel dengan `FakeAkunRepository`
- [ ] Privasi
- [ ] Pulihkan, profil, dan ubah profil dengan data tiruan

## Fase 7: Data asli
- [ ] Room untuk artikel, aturan, kuis, kamus, pengingat
- [ ] Profil dan pulihkan kata sandi lewat server, saat endpoint-nya siap

## Fase 8: Penyelesaian
- [ ] Pengujian alur lengkap, aksesibilitas, animasi

## Nanti: Chatbot
Menunggu instruksi. Jangan dikerjakan dulu.

## Pembagian tim (3 orang)

Dibagi **per fitur**, bukan per layar lepas: satu orang memegang layar, ViewModel, dan datanya. Ganti "Anggota" dengan nama.

### Sekarang: Masuk dan Daftar

| Anggota | Tugas | Layar Figma | Branch |
|---|---|---|---|
| 1 | Komponen form bersama, navigasi antarlayar akun, `AkunRepository` dan data tiruan | - | `fitur/fondasi-akun` |
| 2 | Masuk, pulihkan kata sandi, periksa kotak masuk | 01, 36, 37 | `fitur/masuk` |
| 3 | Daftar, kebijakan privasi | 02, 38 | `fitur/daftar` |

Urutan:

1. Anggota 1 membuat komponen (`KolomTeks`, `KolomKataSandi`, `TombolUtama`, `BilahJudul`) di `ui/component` dan rute kosong, lalu merge.
2. Anggota 2 dan 3 mengerjakan layar masing-masing secara paralel.
3. ViewModel, validasi, dan sambungan antarlayar.

Semua file akun ada di `ui/akun/`. Satu layar satu file, supaya tidak bentrok.

### Setelahnya (disepakati 29 Des 2026)

| Anggota | Urutan tugas | Folder | Branch pertama |
|---|---|---|---|
| Rizal | Bantuan darurat, cari layanan, catatan gejala, profil dan keluar akun, review PR | `ui/bantuan`, `ui/profil` | `fitur/bantuan` |
| sitimuthiahmunawwiroh | Skrining keluhan (cek risiko): perhitungan risiko beserta test, pilih keluhan, pertanyaan, hasil | `ui/cek` | `fitur/skrining-keluhan` |
| aisyahputri-dev | Artikel edukasi, rawat diri, lalu mitos atau fakta, kuis, kamus | `ui/edukasi`, `ui/rawatdiri`, `ui/belajar` | `fitur/edukasi` |

Sebelum paralel: merge navigasi, lalu satu PR kecil untuk komponen bersama (`KartuBaris` dipindah ke `ui/component`, `BilahJudul` dibuat).

Supaya tidak bentrok:

- Di `AppNavigasi.kt`, `Rute.kt`, dan `PenyediaRepository.kt`, ubah hanya bagian fitur sendiri, dan sering tarik `main`.
- Teks per fitur di file sendiri, misalnya `strings_cek.xml` dan `strings_edukasi.xml`.
- PR kecil, misalnya perhitungan risiko beserta test lebih dulu, layarnya menyusul.
