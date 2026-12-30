# PRD aplikasi Android rona.

24 Desember 2026 · diperbarui 31 Desember 2026 · kalma

Aplikasi Kotlin ini membantu remaja mengecek keluhan kesehatan reproduksi secara privat, lalu mengarahkan mereka ke bacaan, perawatan mandiri, atau tenaga medis. Daftar, masuk, dan keluar memakai backend di `https://rona.uiiruang.my.id`. Fitur akun lainnya memakai data tiruan sampai endpoint-nya siap.

Fitur mengikuti [Figma rona.](https://www.figma.com/design/3C2bUhTPqg9YGh5aLcow9a/rona.?node-id=31-10025) dan diagramnya ada di `DESAIN-SISTEM-rona.md`. Syarat teknisnya mengikuti Lembar Kerja Proyek Akhir.

## 1. Tujuan dan ruang lingkup

Versi pertama berhasil jika remaja bisa memilih keluhan, menjawab pertanyaan, dan menerima hasil dengan langkah yang sesuai tingkat risikonya. Alur itu harus bisa didemokan tanpa internet.

**Masuk versi pertama**

- Masuk, daftar, dan pulihkan kata sandi
- Cek risiko: 10 jalur keluhan, aturan RF01–RF05 dan R01–R27, serta empat tingkat risiko
- Artikel edukasi dan panduan rawat diri, terbaca saat offline
- Belajar interaktif di Edukasi: Mitos atau fakta, Kuis singkat, dan Kamus tubuh, juga bisa dipakai offline
- Tips "Kebiasaan setiap hari" dan panduan berisi langkah praktis di Rawat diri
- Pengingat dengan notifikasi berjudul netral, dibuka dari tombol lonceng di Beranda
- Profil: ubah nama panggilan dan email, privasi, bantuan, dan keluar akun
- Bantuan darurat, cari layanan kesehatan, dan panduan catatan gejala

**Tidak masuk versi pertama**

- Chatbot, konsultasi dengan pakar, dan dasbor admin
- Riwayat hasil cek dan pencatat siklus haid, karena layarnya belum ada
- Riwayat skor kuis, lencana, dan peringkat
- Mode gelap, karena desain Figma baru punya mode terang

## 2. Pengguna aplikasi

Penggunanya remaja 10–19 tahun, sesuai pilihan usia di Figma. Pengguna di luar rentang itu diarahkan ke layanan kesehatan tanpa kuesioner. Dokter atau bidan mengesahkan aturan dan artikel di luar aplikasi.

## 3. Alur layar

Urutan utamanya: Beranda → Pilih usia → Pilih jalur → Pilih keluhan → Pertanyaan → Hasil → artikel, layanan kesehatan, atau bantuan darurat. Navigasi bawah berisi Beranda, Edukasi, Rawat diri, dan Profil, sesuai urutan itu.

Pengingat bukan tab. Pengguna membukanya dari tombol lonceng di kanan atas Beranda. Mitos atau fakta, Kuis singkat, dan Kamus tubuh dibuka dari baris "Belajar interaktif" di Edukasi.

Flowchart lengkap ada di `DESAIN-SISTEM-rona.md` bagian 2.

## 4. Aturan aplikasi

1. Hasil selalu ditulis sebagai kemungkinan, bukan diagnosis.
2. Tanda bahaya diperiksa setiap ada jawaban baru. Kalau terpenuhi, kuesioner berhenti dan hasil darurat langsung tampil.
3. Nilai jawaban: Ya 1,0, Ragu-ragu 0,5, Tidak tahu 0,2, Tidak atau Lewati 0.
4. CF aturan = CF pakar × nilai jawaban terkecil dari semua premisnya. Untuk premis yang meminta jawaban "Tidak", jawaban Tidak bernilai 1,0. Ini usulan karena Figma belum menjelaskannya.
5. CF gabungan = CF1 + CF2 × (1 − CF1). Kondisi ditampilkan jika CF minimal 0,5.
6. Kalau beberapa kondisi lolos, tingkat risiko tertinggi tampil lebih dulu.
7. Tingkat risiko naik satu tingkat sesuai kotak "Tingkat dan penyesuaian" di Figma.
8. Jawaban hanya ada di memori dan hilang setelah pengguna selesai.
9. Bantuan darurat harus terbaca tanpa internet.
10. Judul notifikasi harus netral, misalnya "Jadwal kesehatan".
11. Logika mengikuti tabel Basis aturan, bukan tautan prototipe Figma.
12. Kartu mitos atau fakta dan soal kuis langsung menampilkan jawaban yang benar, penjelasan, dan sumber jurnalnya. Jawaban yang salah ditulis "Belum tepat", tanpa nada menghakimi.
13. Edukasi menjelaskan alasan, sedangkan Rawat diri berisi langkah. Panduan dan artikel yang terkait saling menautkan, dan sarannya tidak boleh bertentangan.
14. Skor kuis hanya ada di memori dan tidak memengaruhi cek risiko.
15. Isi kartu, soal, dan kamus masih data contoh untuk presentasi. Jurnalnya asli, tetapi dokter atau bidan tetap harus mengesahkan isinya sebelum rilis.

## 5. Layar dan fitur

| Fitur | Layar | Selesai jika |
|---|---|---|
| Akun | Masuk, Daftar, Privasi, Pulihkan | Kesalahan isian tampil di bawah kolomnya |
| Beranda | Beranda | Semua tombol membuka layar yang benar |
| Cek risiko | Usia, Jalur, Keluhan, Pertanyaan, Hasil | Setiap aturan punya minimal satu test yang lolos |
| Edukasi dan rawat diri | Dua daftar, Semua topik, dan satu detail | Artikel "untuk semua" muncul di setiap saringan |
| Mitos atau fakta | Kartu, jawaban, Selesai | Lima kartu bisa dijawab, dan setiap jawaban menampilkan penjelasan serta sumber |
| Kuis singkat | Soal, jawaban, Selesai | Skor akhir sesuai jawaban pengguna dan hilang setelah kuis ditutup |
| Kamus tubuh | Daftar istilah, detail istilah | Setiap istilah punya detail dan terbuka dalam mode pesawat |
| Profil | Profil, Ubah profil, Keluar akun | Nama baru tampil di Beranda, dan keluar akun menghapus sesi |
| Pengingat | Daftar, Atur, Tersimpan | Notifikasi muncul walau aplikasi ditutup |
| Tindak lanjut | Bantuan, Layanan, Catatan gejala | Bantuan tetap terbaca dalam mode pesawat |

Daftar route lengkap ada di `DESAIN-SISTEM-rona.md` bagian 2. Setiap layar yang memuat data wajib punya keadaan memuat, berhasil, kosong, dan gagal.

## 6. Struktur data

ERD dan penjelasannya ada di `DESAIN-SISTEM-rona.md` bagian 4.

| Tempat | Isi |
|---|---|
| Room di HP | jalur, gejala, pertanyaan, aturan, premis, kondisi, artikel, kartu mitos atau fakta, soal dan pilihan kuis, istilah kamus, sumber jurnal, pengingat |
| DataStore di HP | token, nama panggilan, dan email |
| Server | akun dan pemulihan kata sandi |
| Memori saja | usia, jawaban, hasil cek, serta jawaban dan skor kuis |

Rancangan backend tanggal 21 Desember menghitung cek risiko dan menyimpan pengingat di server. Di sini keduanya dipindah ke HP, supaya jawaban sensitif tidak keluar dari HP dan cek tetap jalan saat offline. Backend sekarang menyediakan daftar, masuk, dan keluar di `https://rona.uiiruang.my.id/api/v1/`. Cara menyambungkannya ada di `Api.md`.

## 7. Teknologi dan arsitektur

| Bagian | Pilihan | Alasan |
|---|---|---|
| Bahasa dan tampilan | Kotlin, Jetpack Compose, Material 3 | Diwajibkan lembar kerja |
| Arsitektur | MVVM, StateFlow, data satu arah | Diwajibkan lembar kerja |
| Navigasi | Navigation Compose | Diwajibkan lembar kerja |
| Data | Repository, Retrofit, Room, DataStore | Data tiruan bisa diganti tanpa mengubah layar |
| Tugas latar | WorkManager dan notifikasi | Mengirim pengingat pada waktunya |
| Modul | Satu modul `app`, dipisah per folder fitur | Cukup untuk tim kecil dan lebih mudah dirawat |
| Versi library | Satu file `gradle/libs.versions.toml` | Semua anggota memakai versi yang sama |
| Minimum Android | Android 8.0 (API 26) | Usulan awal, bisa diubah |

```text
app/src/main/java/com/rona/app/
├── MainActivity.kt
├── di/              AppContainer: memilih repository tiruan atau asli
├── navigation/      Rute, NavHost, navigasi bawah
├── core/ui/         tema dan komponen bersama
├── domain/          MesinInferensi, AturanPakar, HasilCek
├── data/
│   ├── model/       Artikel, KartuMitos, SoalKuis, Istilah, Pertanyaan, Kondisi, Pengingat
│   ├── repository/  interface dan implementasinya
│   ├── local/       Room, DataStore
│   └── remote/      Retrofit
└── feature/
    ├── beranda/  cekrisiko/  artikel/  belajar/
    └── pengingat/  tindaklanjut/  akun/  profil/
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

Tabel OOP untuk bagian 2.1 ada di `DESAIN-SISTEM-rona.md` bagian 3.

**Topik yang mudah terlewat (bagian 2.2)**

| Topik | Dipakai di |
|---|---|
| Room dan offline-first | Basis aturan, artikel, kuis, kamus, dan pengingat |
| Retrofit | Akun |
| DataStore | Sesi masuk |
| Fitur perangkat dan permission | Lokasi, untuk puskesmas terdekat |
| WorkManager dan notifikasi | Pengingat |
| Pengujian otomatis | `MesinInferensi`, `CekRisikoViewModel`, dan skor kuis di `BelajarViewModel` |
| Animasi Compose | Perpindahan pertanyaan, bilah keyakinan, dan kartu mitos atau fakta |

**Permission (bagian 9)**

| Permission | Alasan |
|---|---|
| `INTERNET` | Masuk, daftar, dan ubah profil |
| `ACCESS_COARSE_LOCATION` | Mencari puskesmas terdekat, cukup lokasi perkiraan |
| `POST_NOTIFICATIONS` | Menampilkan pengingat (Android 13 ke atas) |

Tombol 119 dan SAPA 129 membuka aplikasi telepon dengan nomor terisi, jadi tidak butuh izin panggilan.

## 9. Kolaborasi tim

Pembagian kerja dibuat per fitur, bukan per lapisan. Dengan begitu, setiap orang jarang mengubah file yang sama dan semuanya belajar Compose, ViewModel, dan repository.

| Anggota | Tanggung jawab | Folder utama |
|---|---|---|
| 1 | Fondasi: tema, navigasi, komponen bersama, Beranda, review PR | `core`, `navigation`, `di`, `beranda` |
| 2 | Mesin inferensi, data aturan, dan test-nya | `domain`, data aturan di `data/local` |
| 3 | Layar cek risiko dan hasil | `feature/cekrisiko` |
| 4 | Edukasi, belajar interaktif, rawat diri, dan database Room | `feature/artikel`, `feature/belajar`, `data/local` |
| 5 | Akun, profil, pengingat, bantuan, dan lokasi | `feature/akun`, `feature/profil`, `feature/pengingat`, `feature/tindaklanjut` |

Pengujian dan dokumentasi ditulis oleh pemilik fiturnya. Kalau anggota kurang dari lima, gabungkan nomor 1 dan 5.

**Aturan Git**

1. Branch `main` harus selalu bisa dijalankan. Tidak ada yang push langsung ke `main`.
2. Satu tugas memakai satu branch, misalnya `fitur/layar-pertanyaan` atau `perbaikan/filter-artikel`.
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
git commit -m "Tambah layar pertanyaan"
git push -u origin fitur/nama-tugas
# buka pull request di GitHub
```

**Persiapan setiap anggota**

1. Pasang Android Studio versi stabil terbaru. Semua anggota memakai versi yang sama.
2. Terima undangan repository di GitHub.
3. Pilih Clone Repository di Android Studio, lalu tunggu sinkronisasi Gradle selesai.
4. Jalankan aplikasi di emulator atau HP sebelum mulai mengerjakan tugas.

## 10. Privasi dan keamanan

- Jawaban dan hasil cek tidak boleh muncul di log, notifikasi, atau laporan error.
- Cadangan otomatis Android dimatikan (`allowBackup="false"`).
- Layar pertanyaan dan hasil disembunyikan dari daftar aplikasi terakhir dan tangkapan layar.
- Token masuk disimpan terenkripsi, dan semua koneksi memakai HTTPS.
- Data contoh tidak boleh memakai nama atau cerita orang sungguhan.

## 11. Tahap pengerjaan

Fondasi dikerjakan satu orang sampai masuk `main`, baru anggota lain mulai. Kalau semua mulai bersamaan, setiap orang akan membuat struktur dan navigasi versinya sendiri.

1. Buat repository dan undang semua anggota.
2. Buat proyek Android kosong, struktur folder, tema, navigasi, dan pemeriksaan build otomatis.
3. Buat satu fitur contoh sampai selesai, yaitu Edukasi dengan data tiruan. Fitur lain meniru polanya.
4. Semua anggota clone, menjalankan aplikasi, dan mencoba satu PR kecil.
5. Kerjakan mesin inferensi, layar cek risiko, belajar interaktif, akun, profil, dan pengingat secara paralel dengan data tiruan.
6. Tambahkan Room, DataStore, lokasi, dan notifikasi.
7. Sambungkan daftar, masuk, dan keluar ke backend lewat Retrofit, sesuai `Api.md`.
8. Lengkapi pengujian, animasi, dan aksesibilitas.
9. Uji alur lengkap untuk empat tingkat risiko, lalu isi lembar kerja dari kode akhir.

Kalau waktunya mepet, tahap 7 bisa dilewati. Lembar kerja membolehkan data lokal atau tiruan asalkan alasannya jelas.

## 12. Keputusan kelompok

Dibutuhkan sebelum tahap 2:

- [ ] Persetujuan Pak Ian untuk tetap memakai kuesioner sistem pakar, bukan chatbot
- [ ] Nama package. Usulan: `com.rona.app`
- [ ] Pemilik repository GitHub
- [ ] Nama anggota untuk tiap tanggung jawab

Bisa menyusul:

- [ ] Dokter atau bidan yang mengesahkan artikel, daftar risiko, serta isi kuis dan kamus
- [ ] Perbaikan Figma di `DESAIN-SISTEM-rona.md` bagian 6
- [ ] Tanggal expo dan batas pengumpulan

## 13. Sumber isi interaktif

Ide Mitos atau fakta diambil dari [Healthy Teens](https://apps.apple.com/us/app/-/id6453942069). Ide ensiklopedia, kuis, dan tips offline diambil dari [Oky Indonesia](https://unair.ac.id/inovasi-digital-edukasi-menstruasi-studi-implementasi-aplikasi-oky-di-smpn-30-surabaya/). Isinya ditulis sendiri dari 10 jurnal, dan daftarnya ada di `DESAIN-SISTEM-rona.md` bagian 7.
