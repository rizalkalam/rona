# Tahap pengerjaan

Fase 0 dan 1 dikerjakan satu orang sampai masuk `main`, baru fitur lain dikerjakan paralel.

## Fase 0: Fondasi
- [x] Proyek Android, struktur folder
- [x] Tema dan font dari Figma
- [x] Splash screen
- [x] Beranda (tampilan saja)
- [ ] Masuk ke `main` lewat PR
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

## Usulan pembagian tim

Belum disepakati. Ganti "Anggota" dengan nama.

| Anggota | Fase | Folder |
|---|---|---|
| 1 | 0, 1, review PR | `ui/theme`, `ui/component`, `ui/navigation`, `di` |
| 2 | 3 | `ui/cek` |
| 3 | 2, 7 (Room) | `ui/edukasi`, `ui/rawatdiri`, `data/local` |
| 4 | 4, 5 | `ui/bantuan`, `ui/pengingat` |
| 5 | 6, 7 (Retrofit) | `ui/akun`, `data/remote` |
