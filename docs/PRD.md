# PRD rona.

Aplikasi Android yang membantu remaja mengecek risiko keluhan kesehatan reproduksi tanpa malu, membaca edukasi, dan menemukan bantuan.

**Acuan utama: [Figma rona.](https://www.figma.com/design/3C2bUhTPqg9YGh5aLcow9a/rona.?node-id=31-10025)** Kalau dokumen ini atau dokumen lama berbeda dengan Figma, ikuti Figma.

Dokumen lain: [Architecture](Architecture.md) · [Design](Design.md) · [Api](Api.md) · [Rule](Rule.md) · [Phases](Phases.md) · [Memory](Memory.md)

## Tujuan versi pertama

Remaja bisa memilih keluhan, menjawab pertanyaan, menerima hasil sesuai tingkat risiko, lalu tahu langkah berikutnya. Cek risiko, edukasi, dan bantuan berjalan tanpa internet. Daftar, masuk, dan keluar memakai backend di `https://rona.uiiruang.my.id`.

## Fitur

| Kode | Fitur | Layar Figma |
|---|---|---|
| UC01 | Daftar akun | 02, 38 |
| UC02 | Masuk | 01 |
| UC03 | Pulihkan kata sandi | 36, 37 |
| UC04 | Cek risiko keluhan | 04, 11–13 |
| UC05 | Jawab pertanyaan | 39–130 |
| UC06 | Lihat hasil cek risiko | 18, 19, 46–134 |
| UC07 | Bantuan darurat (119, SAPA 129, IGD) | 20 |
| UC08 | Cari layanan kesehatan | 21 |
| UC09 | Artikel edukasi | 09, 10, 27–29, 33–35, 135–144 |
| UC10 | Panduan rawat diri | 07, 25, 26, 30–32 |
| UC11 | Pengingat (dari tombol lonceng di Beranda) | 145–147 |
| UC12 | Catatan gejala | 22 |
| UC13 | Profil dan keluar akun | 08, 23, 24 |
| UC14 | Mitos atau fakta | 148–153 |
| UC15 | Kuis singkat | 154–159 |
| UC16 | Kamus tubuh | 160–162 |

Navigasi bawah: **Beranda, Edukasi, Rawat diri, Profil**.

Mitos atau fakta, Kuis singkat, dan Kamus tubuh dibuka dari Edukasi dan bisa dipakai offline. Rawat diri menampilkan tips "Kebiasaan setiap hari".

Edukasi menjelaskan alasan, sedangkan panduan Rawat diri berisi langkah praktis. Pasangannya saling menautkan: 30 dengan 141, 31 dengan 135, dan 32 dengan 10. Sarannya tidak boleh bertentangan.

## Belum masuk versi pertama

- **Chatbot.** Dikembangkan nanti, mungkin paralel, setelah ada instruksi. Rancangan awalnya ada di versi lama `referensi/PRD-rona-android.md` (lihat riwayat Git).
- Dasbor admin atau pakar (web, terpisah).
- Mode gelap, karena Figma hanya punya mode terang.
- Riwayat skor kuis, lencana, dan peringkat.

## Backend

| Fitur | Sumber data |
|---|---|
| Daftar, masuk, keluar | Server, lihat [Api](Api.md) |
| Profil dan pulihkan kata sandi | Data tiruan sampai endpoint-nya siap |
| Cek risiko, edukasi, rawat diri, kuis, kamus, pengingat | HP saja |

## Aturan produk

1. Hasil cek ditulis sebagai **kemungkinan**, bukan diagnosis.
2. Aplikasi tidak menampilkan nama obat atau dosis.
3. Kontak darurat terbaca tanpa internet, tanpa akun, dan tanpa izin lokasi.
4. Jawaban dan hasil cek **tidak disimpan** dan tidak dikirim ke server.
5. Teks notifikasi netral. Topik kesehatan tidak boleh muncul di layar kunci.
6. Konten yang belum disahkan dokter atau bidan ditandai sebagai contoh.
7. Logika hasil mengikuti tabel basis aturan, bukan tautan prototipe Figma.
8. Kartu mitos atau fakta dan soal kuis menampilkan jawaban, penjelasan, dan sumber jurnal. Daftar jurnalnya ada di [DESAIN-SISTEM-rona.md](referensi/DESAIN-SISTEM-rona.md) bagian 7.
9. Skor kuis tidak disimpan dan tidak memengaruhi cek risiko.

## Keputusan yang masih terbuka

- [ ] Nama package: tetap `com.example.rona` atau ganti ke `com.rona.app`
- [x] Pembagian anggota tim per fitur (lihat [Phases.md](Phases.md))
- [ ] Rentang usia pengguna
- [ ] Dokter atau bidan yang mengesahkan aturan, artikel, kuis, dan kamus (semua nilai CF masih ilustrasi)
- [ ] Tanggal expo dan batas pengumpulan
