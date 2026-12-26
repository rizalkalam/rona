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
- [ ] Navigation Compose, NavHost, rute
- [ ] Tab bawah berpindah layar
- [ ] Tombol Beranda membuka tujuan yang benar

## Fase 2: Edukasi dan Rawat diri (contoh pola MVVM)
- [ ] Model, `ArtikelRepository`, data tiruan
- [ ] Daftar, saring, cari, detail artikel
- [ ] Empat keadaan layar dan unit test ViewModel

## Fase 3: Cek risiko
- [ ] Basis pengetahuan tiruan dan `MesinInferensi` beserta unit test
- [ ] Pilih usia, jalur, keluhan
- [ ] Satu layar pertanyaan dan satu layar hasil

## Fase 4: Bantuan dan layanan
- [ ] Bantuan darurat (offline)
- [ ] Cari layanan, catatan gejala

## Fase 5: Pengingat
- [ ] Daftar, atur, hapus pengingat
- [ ] WorkManager dan notifikasi

## Fase 6: Akun
- [ ] Masuk, daftar, pulihkan, privasi, keluar
- [ ] Sesi di DataStore

## Fase 7: Data asli
- [ ] Room untuk artikel, aturan, pengingat
- [ ] Retrofit saat backend siap
- [ ] `allowBackup="false"` dan token terenkripsi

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

### Setelahnya

| Anggota | Fitur | Folder |
|---|---|---|
| 1 | Navigasi, Bantuan, layanan, Pengingat, review PR | `ui/navigation`, `ui/bantuan`, `ui/pengingat` |
| 2 | Cek risiko | `ui/cek` |
| 3 | Edukasi dan Rawat diri | `ui/edukasi`, `ui/rawatdiri` |
