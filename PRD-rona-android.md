# PRD aplikasi Android rona.

24 Desember 2026 · kalma

Aplikasi Kotlin ini membantu remaja bertanya soal kesehatan reproduksi tanpa malu, lalu mengarahkan kasus berisiko tinggi ke pakar di puskesmas. Tahap ini hanya mengerjakan frontend Android. Semua data memakai data tiruan sampai backend siap.

Isi fitur mengikuti dokumen [Fitur rona. setelah diskusi dengan Pak Ian](https://claude.ai/artifact/HzWLg95KCH2fzmftrgWreK). Syarat teknisnya mengikuti Lembar Kerja Proyek Akhir.

## 1. Tujuan dan ruang lingkup

Versi pertama berhasil jika remaja bisa bertanya di chat, menerima jawaban atau rujukan sesuai tingkat risikonya, dan membaca artikel sumber. Semua alur itu harus bisa didemokan tanpa backend.

**Masuk versi pertama**

- Masuk, daftar, dan pulihkan kata sandi
- Chatbot kespro dengan tiga hasil: jawaban, tawaran pakar, atau layar darurat
- Persetujuan sebelum percakapan dikirim ke pakar, lalu status konsultasinya
- Daftar dan detail artikel edukasi, tetap terbaca saat offline
- Kontak darurat dan puskesmas terdekat
- Hapus percakapan

**Tidak masuk versi pertama**

- Dasbor admin puskesmas dan rumah sakit (berupa web, dikerjakan terpisah)
- Kuesioner sistem pakar, kuis, checklist, catatan haid, dan pengingat
- Model bahasa (LLM) di dalam aplikasi. Kalau dipakai, letaknya di server.
- Mode gelap, karena desain Figma baru punya mode terang

## 2. Pengguna aplikasi

| Pengguna | Boleh | Tidak boleh |
|---|---|---|
| Tamu | Membaca artikel, membuka kontak darurat | Chat dan konsultasi |
| Remaja (sudah masuk) | Semua fitur tamu, chat, menyetujui rujukan, melihat status, menghapus percakapan | Melihat data pengguna lain |

Kontak darurat sengaja terbuka untuk tamu, supaya orang yang butuh bantuan tidak terhalang halaman masuk. Pakar dan admin memakai dasbor web.

## 3. Alur layar

```mermaid
flowchart TD
    Beranda -->|Mulai bertanya| Chat
    Beranda -->|Pilih artikel| Detail[Detail artikel]
    Edukasi -->|Pilih artikel| Detail
    Chat -->|Rendah atau sedang: buka sumber| Detail
    Chat -->|Tinggi| Persetujuan[Persetujuan rujukan]
    Chat -->|Darurat| Bantuan
    Persetujuan -->|Setuju| Status[Status konsultasi]
    Persetujuan -->|Tidak| Chat
    Chat -->|Belum masuk| Masuk
    Masuk --> Daftar
    Masuk --> Pulihkan[Pulihkan kata sandi]
```

Navigasi bawah berisi empat tab: Beranda, Chat, Edukasi, dan Bantuan. Desain Figma masih memakai Beranda, Rawat diri, Edukasi, dan Pengingat, jadi navigasinya perlu disesuaikan.

## 4. Aturan aplikasi

1. Aplikasi tidak menampilkan diagnosis, nama obat, atau dosis.
2. Setiap jawaban chatbot menampilkan tautan ke artikel sumbernya.
3. Tingkat risiko ditentukan sumber data (nantinya server), bukan oleh layar. Layar hanya menampilkan hasilnya.
4. Hasil darurat langsung membuka layar Bantuan yang memuat 119, SAPA 129, dan IGD terdekat.
5. Percakapan baru dikirim ke pakar setelah pengguna menekan Setuju.
6. Tombol "Bicara dengan pakar" selalu terlihat di layar chat.
7. Kontak darurat harus terbaca tanpa internet, tanpa akun, dan tanpa izin lokasi.
8. Kalau izin lokasi ditolak, pengguna tetap bisa mencari puskesmas dengan mengetik nama daerah.
9. Teks notifikasi harus netral, misalnya "Ada pembaruan untukmu". Topik kesehatan tidak boleh muncul di layar kunci.
10. Artikel yang belum disahkan pakar ditandai "Isi contoh".

## 5. Layar dan fitur

| Layar | Route | Isi utama | Selesai jika |
|---|---|---|---|
| Beranda (tujuan awal) | `beranda` | Sapaan, tombol mulai bertanya, artikel pilihan, tombol bantuan | Semua tombol membuka layar yang benar |
| Chat | `chat` | Gelembung pesan, kolom ketik, tautan artikel, tombol pakar | Tiga contoh risiko menghasilkan tiga respons berbeda |
| Persetujuan rujukan | `rujukan/{sesiId}` | Ringkasan yang akan dikirim, puskesmas tujuan, Setuju atau Tidak | Tidak ada data terkirim sebelum menekan Setuju |
| Status konsultasi | `konsultasi/{konsultasiId}` | Status, balasan pakar, jam layanan | Kelima status tampil dengan benar |
| Edukasi | `edukasi` | Cari, saring Semua/Laki-laki/Perempuan, daftar artikel | Artikel "untuk semua" tetap muncul di setiap saringan |
| Detail artikel | `edukasi/{artikelId}` | Judul, isi, sumber, status pengesahan | ID yang salah menampilkan pesan, bukan crash |
| Bantuan | `bantuan` | 119, SAPA 129, puskesmas terdekat | Tetap berguna dalam mode pesawat |
| Masuk | `masuk` | Email dan kata sandi | Kesalahan isian tampil di bawah kolomnya |
| Daftar | `daftar` | Nama panggilan, email, kata sandi | Kesalahan isian tampil di bawah kolomnya |
| Pulihkan kata sandi | `pulihkan` | Email dan konfirmasi | Pesannya sama, baik email terdaftar maupun tidak |

Setiap layar yang memuat data wajib punya empat keadaan: memuat, berhasil, kosong, dan gagal dengan tombol Coba lagi. Tabel ini juga bisa disalin ke bagian 7.4 dan 7.5 lembar kerja.

## 6. Struktur data di aplikasi

| Model | Kolom | Sumber |
|---|---|---|
| `Artikel` | id, judul, isi, kategori, target, sumber, status | API, disimpan di Room |
| `Pesan` | id, sesiId, isi, dibuatPada | API |
| `Konsultasi` | id, sesiId, faskesId, topik, ringkasan, status | API |
| `Faskes` | id, nama, jenis, alamat, koordinat, telepon, jamLayanan | API |
| `Sesi` | token, namaPanggilan | DataStore |

- `TingkatRisiko`: RENDAH, SEDANG, TINGGI, DARURAT
- `StatusKonsultasi`: MENUNGGU, DITUGASKAN, DIBALAS, SELESAI, DIRUJUK_RS
- Hanya artikel yang disimpan di Room. Percakapan tidak disimpan di HP, karena HP remaja sering dipinjam atau dilihat orang lain.

**Endpoint yang dipakai nanti**

| Kebutuhan | Endpoint | Status |
|---|---|---|
| Akun | `POST /auth/...` | Ada di rancangan backend |
| Kirim pesan | `POST /chat/{sesi}/pesan` | Ada |
| Setujui rujukan | `POST /konsultasi` | Ada |
| Artikel | `GET /artikel` | Ada |
| Hapus percakapan | `DELETE /chat/{sesi}` | Ada |
| Membuat sesi chat | misalnya `POST /chat` | **Belum ada** |
| Status dan balasan pakar | misalnya `GET /konsultasi/{id}` | **Belum ada** |
| Daftar faskes | misalnya `GET /faskes` | **Belum ada** |

Tiga endpoint terakhir perlu disampaikan ke tim backend.

## 7. Teknologi dan arsitektur

| Bagian | Pilihan | Alasan |
|---|---|---|
| Bahasa dan tampilan | Kotlin, Jetpack Compose, Material 3 | Diwajibkan lembar kerja |
| Arsitektur | MVVM, StateFlow, data satu arah | Diwajibkan lembar kerja |
| Navigasi | Navigation Compose | Diwajibkan lembar kerja |
| Data | Repository, Retrofit, Room, DataStore | Data tiruan bisa diganti tanpa mengubah layar |
| Tugas latar | WorkManager dan notifikasi | Memeriksa balasan pakar secara berkala |
| Modul | Satu modul `app`, dipisah per folder fitur | Cukup untuk tim kecil dan lebih mudah dirawat |
| Versi library | Satu file `gradle/libs.versions.toml` | Semua anggota memakai versi yang sama |
| Minimum Android | Android 8.0 (API 26) | Usulan awal, bisa diubah |

```text
app/src/main/java/com/rona/app/
├── MainActivity.kt
├── di/              AppContainer: memilih repository tiruan atau asli
├── navigation/      Rute, NavHost, navigasi bawah
├── core/ui/         tema dan komponen bersama
├── data/
│   ├── model/       Artikel, Pesan, Konsultasi, Faskes
│   ├── repository/  interface dan implementasinya
│   ├── local/       Room, DataStore
│   └── remote/      Retrofit
└── feature/
    ├── beranda/  chat/  rujukan/  edukasi/  bantuan/  akun/
```

Alur datanya selalu sama: **Screen → ViewModel → Repository → sumber data**. Setiap folder fitur berisi `XxxScreen.kt` dan `XxxViewModel.kt`. Tampilan tidak boleh memanggil Retrofit atau Room langsung.

**Warna dari Figma** (diambil dari layar 03 Beranda dan 09 Edukasi)

| Peran | Warna |
|---|---|
| Utama | `#1F5A48` |
| Kartu hijau | `#D9EFE1` |
| Kartu ungu | `#EBE8FA` |
| Kartu jingga | `#FFE9DB` |
| Latar | `#F9FAF7` |
| Teks utama | `#172D27` |
| Teks sekunder | `#4E625A` |

## 8. Pemenuhan lembar kerja

**OOP (bagian 2.1)**

| Konsep | Rencana class | Alasan |
|---|---|---|
| Interface | `ArtikelRepository` | ViewModel tidak bergantung pada asal data |
| Implementasi 1 | `FakeArtikelRepository` | Layar bisa dikerjakan sebelum backend siap |
| Implementasi 2 | `OfflineFirstArtikelRepository` | Mengambil dari API dan menyimpannya di Room |
| Inheritance | `sealed class Pesan` menjadi `PesanRemaja`, `PesanBot`, `PesanPakar` | Kolomnya sama, tetapi hanya pesan bot yang punya artikel dan tingkat risiko |
| Enkapsulasi | `_uiState` private, `uiState` publik | Hanya ViewModel yang boleh mengubah state |
| Null safety | `ambilById(id): Artikel?` | Artikel yang tidak ada ditangani tanpa `!!` |

**Topik yang mudah terlewat (bagian 2.2)**

| Topik | Dipakai di |
|---|---|
| Room dan offline-first | Artikel edukasi |
| DataStore | Sesi masuk dan status perkenalan aplikasi |
| Fitur perangkat dan permission | Lokasi, untuk puskesmas terdekat |
| WorkManager dan notifikasi | Balasan pakar |
| Pengujian otomatis | `ChatViewModel` dan `EdukasiViewModel` |
| Animasi Compose | Indikator chatbot sedang mengetik |

**Permission (bagian 9)**

| Permission | Alasan |
|---|---|
| `INTERNET` | Mengambil data dari server |
| `ACCESS_COARSE_LOCATION` | Mencari puskesmas terdekat, cukup lokasi perkiraan |
| `POST_NOTIFICATIONS` | Memberi tahu ada balasan pakar (Android 13 ke atas) |

Tombol 119 dan SAPA 129 membuka aplikasi telepon dengan nomor terisi, jadi tidak butuh izin panggilan.

## 9. Kolaborasi tim

Pembagian kerja dibuat per fitur, bukan per lapisan. Dengan begitu, setiap orang jarang mengubah file yang sama dan semuanya belajar Compose, ViewModel, dan repository.

| Anggota | Tanggung jawab | Folder utama |
|---|---|---|
| 1 | Fondasi: tema, navigasi, komponen bersama, Beranda, review PR | `core`, `navigation`, `di`, `beranda` |
| 2 | Chat dan aturan tampilan tiap risiko | `feature/chat` |
| 3 | Rujukan, status konsultasi, notifikasi | `feature/rujukan` |
| 4 | Edukasi, Room, offline-first | `feature/edukasi`, `data/local` |
| 5 | Akun, Bantuan, lokasi, DataStore | `feature/akun`, `feature/bantuan` |

Pengujian dan dokumentasi ditulis oleh pemilik fiturnya. Kalau anggota kurang dari lima, gabungkan nomor 1 dan 5.

**Aturan Git**

1. Branch `main` harus selalu bisa dijalankan. Tidak ada yang push langsung ke `main`.
2. Satu tugas memakai satu branch, misalnya `fitur/chat-gelembung` atau `perbaikan/filter-artikel`.
3. Buat pull request kecil, idealnya selesai dalam satu atau dua hari.
4. Setiap PR butuh satu persetujuan anggota lain dan hasil build yang berhasil.
5. PR yang mengubah tampilan wajib menyertakan tangkapan layar.
6. Perubahan `libs.versions.toml`, navigasi, dan tema dibuat di PR terpisah, karena file itu dipakai semua orang.
7. Jangan commit `local.properties`, kunci API, atau file keystore.

**Rutinitas harian**

```bash
git switch main
git pull
git switch -c fitur/nama-tugas
# kerjakan, lalu jalankan aplikasinya
git add .
git commit -m "Tambah gelembung pesan di chat"
git push -u origin fitur/nama-tugas
# buka pull request di GitHub
```

**Persiapan setiap anggota**

1. Pasang Android Studio versi stabil terbaru. Semua anggota memakai versi yang sama.
2. Terima undangan repository di GitHub.
3. Pilih Clone Repository di Android Studio, lalu tunggu sinkronisasi Gradle selesai.
4. Jalankan aplikasi di emulator atau HP sebelum mulai mengerjakan tugas.

## 10. Privasi dan keamanan

- Isi percakapan tidak boleh muncul di log, notifikasi, atau laporan error.
- Cadangan otomatis Android dimatikan (`allowBackup="false"`).
- Layar chat dan konsultasi disembunyikan dari daftar aplikasi terakhir dan tangkapan layar.
- Token masuk disimpan terenkripsi, dan semua koneksi memakai HTTPS.
- Data contoh tidak boleh memakai nama atau cerita orang sungguhan.

## 11. Tahap pengerjaan

Fondasi dikerjakan satu orang sampai masuk `main`, baru anggota lain mulai. Kalau semua mulai bersamaan, setiap orang akan membuat struktur dan navigasi versinya sendiri.

1. Buat repository dan undang semua anggota.
2. Buat proyek Android kosong, struktur folder, tema, navigasi, dan pemeriksaan build otomatis.
3. Buat satu fitur contoh sampai selesai, yaitu Edukasi dengan data tiruan. Fitur lain meniru polanya.
4. Semua anggota clone, menjalankan aplikasi, dan mencoba satu PR kecil.
5. Kerjakan Chat, Rujukan, Akun, dan Bantuan secara paralel dengan data tiruan.
6. Tambahkan Room, DataStore, lokasi, dan notifikasi.
7. Sambungkan Retrofit saat backend siap.
8. Lengkapi pengujian, animasi, dan aksesibilitas.
9. Uji alur lengkap untuk tiga tingkat risiko, lalu isi lembar kerja dari kode akhir.

Kalau waktunya mepet, tahap 7 bisa dilewati. Lembar kerja membolehkan data lokal atau tiruan asalkan alasannya jelas.

## 12. Keputusan kelompok

Dibutuhkan sebelum tahap 2:

- [ ] Nama package. Usulan: `com.rona.app`
- [ ] Pemilik repository GitHub
- [ ] Nama anggota untuk tiap tanggung jawab

Bisa menyusul:

- [ ] Rentang usia: 13–19 tahun, atau termasuk 10–12 tahun seperti di Figma
- [ ] Jawaban Pak Ian tentang boleh tidaknya memakai LLM
- [ ] Dokter atau bidan yang mengesahkan artikel dan daftar risiko
- [ ] Desain Figma untuk chat, persetujuan rujukan, dan status konsultasi
- [ ] Tanggal expo dan batas pengumpulan
