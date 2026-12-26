# PRD rona.

Aplikasi Android yang membantu remaja mengecek risiko keluhan kesehatan reproduksi tanpa malu, membaca edukasi, dan menemukan bantuan.

**Acuan utama: [Figma rona.](https://www.figma.com/design/3C2bUhTPqg9YGh5aLcow9a/rona.?node-id=31-10025)** Kalau dokumen ini atau dokumen lama berbeda dengan Figma, ikuti Figma.

Dokumen lain: [Architecture](Architecture.md) · [Design](Design.md) · [Rule](Rule.md) · [Phases](Phases.md) · [Memory](Memory.md)

## Tujuan versi pertama

Remaja bisa memilih keluhan, menjawab pertanyaan, menerima hasil sesuai tingkat risiko, lalu tahu langkah berikutnya. Semua alur bisa didemokan tanpa backend (data tiruan).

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
| UC11 | Pengingat | 08, 23, 24 |
| UC12 | Catatan gejala | 22 |

Navigasi bawah: **Beranda, Rawat diri, Edukasi, Pengingat**.

## Belum masuk versi pertama

- **Chatbot.** Dikembangkan nanti, mungkin paralel, setelah ada instruksi. Rancangan awalnya ada di [PRD-rona-android.md](referensi/PRD-rona-android.md).
- Dasbor admin atau pakar (web, terpisah).
- Mode gelap, karena Figma hanya punya mode terang.

## Aturan produk

1. Hasil cek ditulis sebagai **kemungkinan**, bukan diagnosis.
2. Aplikasi tidak menampilkan nama obat atau dosis.
3. Kontak darurat terbaca tanpa internet, tanpa akun, dan tanpa izin lokasi.
4. Jawaban dan hasil cek **tidak disimpan**.
5. Teks notifikasi netral. Topik kesehatan tidak boleh muncul di layar kunci.
6. Konten yang belum disahkan dokter atau bidan ditandai sebagai contoh.
7. Logika hasil mengikuti tabel basis aturan, bukan tautan prototipe Figma.

## Keputusan yang masih terbuka

- [ ] Nama package: tetap `com.example.rona` atau ganti ke `com.rona.app`
- [ ] Pembagian anggota tim per fitur
- [ ] Rentang usia pengguna
- [ ] Dokter atau bidan yang mengesahkan aturan dan artikel (semua nilai CF masih ilustrasi)
- [ ] Tanggal expo dan batas pengumpulan
