# Catatan proyek

Ingatan bersama tim dan AI. Perbarui setiap ada keputusan atau perubahan penting. Jangan isi data pribadi atau rahasia.

## Kondisi terakhir (2 Januari 2027)

- Backend online di `https://rona.uiiruang.my.id` dengan daftar, masuk, dan keluar. Aplikasi sudah tersambung di branch `fitur/sambung-backend`: sesi di DataStore dengan token terenkripsi, `allowBackup="false"`. Daftar, masuk, keluar, salah sandi, dan sesi setelah aplikasi ditutup sudah dicoba di HP. Email ganda dan mode pesawat belum.
- Profil, lupa kata sandi, hapus akun, dan konten belum tersedia di server.
- Selesai: tema, struktur folder, splash screen, Beranda, Masuk, Buat akun (PR #1, #3, #4, #5 sudah di `main`).
- Navigasi Fase 1 (Navigation Compose 2.10.2). Tab sudah Beranda, Edukasi, Rawat diri, Profil. Lonceng membuka Pengingat. Beranda mengikuti Figma 29 Des. Diuji di HP OPPO CPH2113. Sudah di `main` lewat PR #6.
- Komponen bersama `BilahJudul` dan `KartuBaris` sudah di `main` lewat PR #7.
- Cek risiko: lima layar di `ui/cek`, perhitungan di `data/pakar`, isi contoh di `data/repository/contoh`. Sudah di `main` lewat PR #8.
- Artikel edukasi (daftar, saring, cari, semua topik, detail), 14 artikel tiruan dari Figma. Belum dijalankan di HP.
- Mitos atau fakta: lima kartu di `ui/belajar`, tebakan hanya di memori. Sudah dicoba di HP.
- Kuis singkat: lima soal di `ui/belajar`, skornya dihitung dari jawaban dan tidak disimpan. Belum dijalankan di HP.
- Kamus tubuh: tujuh istilah dengan pencarian dan detail di `ui/belajar`. Belum dijalankan di HP.
- Profil, ubah profil, dan keluar akun (Figma 08, 23, 24) sudah di `main` lewat PR #12. Nama panggilan baru hanya tersimpan di HP dan email belum bisa diubah, karena endpoint `profil` belum ada. Privasi masih "Segera hadir".
- Rawat diri: saringan, tips, tiga panduan berisi empat langkah, dan bacaan terkait. Artikel dan panduan saling menautkan lewat `terkaitId`. Sudah dicoba di HP.
- Layar Pengingat, Cari layanan, dan Bantuan masih "Segera hadir".
- Berikutnya, urutan MVP: cek risiko, bantuan darurat, cari layanan, catatan gejala, edukasi, panduan rawat diri, profil. Belajar interaktif menyusul setelah artikel.
- `DaftarScreen.kt` masih memakai warna dan teks langsung, bukan tema dan `strings.xml`.

## Keputusan

| Tanggal | Keputusan | Alasan |
|---|---|---|
| 26 Des 2026 | Figma jadi acuan, bukan PRD lama berbasis chatbot | Keduanya bertentangan |
| 26 Des 2026 | Chatbot ditunda sampai ada instruksi | Fokus ke desain Figma |
| 26 Des 2026 | Semua tampilan di `ui/`, data di `data/` | Lebih mudah dipahami |
| 26 Des 2026 | API nanti memakai Retrofit | |
| 26 Des 2026 | Splash digambar di Compose | Tampilan sama di semua versi Android |
| 30 Des 2026 | Backend Laravel di home server, `https://rona.uiiruang.my.id/api/v1/` | Akun memakai server sungguhan |
| 30 Des 2026 | Cek risiko dan pengingat tetap di HP | Data sensitif tidak keluar dari HP |
| 29 Des 2026 | MVP dikerjakan dulu: cek risiko, bantuan darurat, cari layanan, catatan gejala, edukasi, rawat diri. Pengingat dan pulihkan sandi ditunda | Fokus ke alur yang bisa didemokan |
| 29 Des 2026 | Tab Pengingat diganti Profil, dan Edukasi diletakkan sebelum Rawat diri | Permintaan desain terbaru |
| 29 Des 2026 | Mitos atau fakta, kuis, dan kamus ditambahkan di Edukasi | Terinspirasi Healthy Teens dan Oky Indonesia |
| 29 Des 2026 | Edukasi berisi alasan, Rawat diri berisi langkah, dan keduanya saling menautkan | Isinya sebelumnya tumpang tindih |
| 29 Des 2026 | Isi kuis memakai jurnal asli sebagai data contoh | Untuk presentasi, belum disahkan dokter atau bidan |

## Hal yang perlu diingat

- Kuis dibuat tanpa melihat Figma 154–159. Soal, jawaban benar, dan jurnalnya sesuai `DESAIN-SISTEM-rona.md`, tetapi pilihan yang salah, penjelasan, dan layar Selesai perlu dicocokkan.
- Mitos atau fakta dibuat tanpa melihat Figma 148–153. Pernyataan, jawaban, dan jurnalnya sesuai `DESAIN-SISTEM-rona.md`, tetapi penjelasan kartu, tulisan tombol, dan layar Selesai perlu dicocokkan.
- Setiap fitur belajar punya ViewModel sendiri (`MitosFaktaViewModel`), bukan satu `BelajarViewModel`, supaya state-nya tidak bercampur. `BelajarRepository` tetap dipakai bersama.
- Rawat diri dibuat saat Figma tidak bisa dibuka, jadi perlu dicocokkan dengan layar 07, 25, 26, 30, 31, dan 32. Yang masih sementara: judul dan langkah panduan penis (disusun dari artikel 141), kalimat pembuka panduan menstruasi, isi tips, kalimat pembuka halaman, dan judul bagian.
- Panduan memakai rute `rawat-diri/{panduanId}`, bukan `artikel/{artikelId}` seperti tabel 7.5, supaya tombol kembali antara artikel dan panduan berjalan benar.
- Artikel 143 (tablet tambah darah) dan 139 (PPP 28 hari) menyebut aturan minum obat, padahal aturan produk nomor 2 melarang nama obat dan dosis. Teksnya masih mengikuti Figma. Perlu diputuskan.
- ViewModel Edukasi belum punya unit test, karena `kotlinx-coroutines-test` belum dipasang. Logika saring dan cari sudah diuji di `ArtikelUiStateTest`.
- Nama "Ais" di Beranda masih contoh.
- Tautan prototipe Figma tidak konsisten dengan basis aturan. Pakai tabel aturan.
- CF di layar 46 (82%) tidak cocok dengan aturan R01.
- Jawaban S2-Q5 (pasangan terkena IMS) tidak dipakai aturan mana pun, jadi hasilnya masih bisa "risiko tertular rendah". Perlu keputusan.
- Kenaikan tingkat karena darah di urine (R14) dan jamur pertama kali (R09) belum bisa dihitung, karena Figma belum punya pertanyaannya.
- Isi hasil menyebut tablet tambah darah dan PPP mengikuti Figma, padahal PRD melarang nama obat dan dosis. Perlu keputusan.
- Tujuh layar tidak bisa dicapai di prototipe: 05, 06, 19, 83, 84, 112, 115.
- Kamus dibuat tanpa melihat Figma 160–162. Nama yang pasti hanya Buah zakar dan Anyang-anyangan. Keputihan, Mimpi basah, Rahim, Vagina, dan Vulva masih sementara dan perlu dicocokkan.
- Figma belum punya tombol hapus pengingat. Keluar akun sudah ada di layar 24.
- Alamat API harus diakhiri garis miring, dan path di `AkunApi` tidak diawali garis miring.
- Jawaban 401 pada permintaan bertoken belum menghapus sesi. Perlu dibuat saat endpoint profil dipakai.
