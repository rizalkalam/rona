# Catatan proyek

Ingatan bersama tim dan AI. Perbarui setiap ada keputusan atau perubahan penting. Jangan isi data pribadi atau rahasia.

## Kondisi terakhir (26 Desember 2026)

- Selesai: tema, struktur folder, splash screen, Beranda (tampilan saja), navigasi bawah (belum berfungsi).
- Sudah masuk `main` lewat PR #1.
- Diuji di HP Android 12. Versi Android lain dengan splash terbaru belum diuji.
- Masuk (PR #3) dan Buat akun (PR #4) sudah di `main`. Keduanya disambungkan di branch `fitur/sambung-akun` (28 Des 2026, menunggu review PR), diuji di HP OPPO CPH2113.
- Berikutnya: pulihkan kata sandi (36, 37), kebijakan privasi (38), lalu navigasi Fase 1. `DaftarScreen.kt` masih memakai warna dan teks langsung, bukan tema dan `strings.xml`.

## Keputusan

| Tanggal | Keputusan | Alasan |
|---|---|---|
| 26 Des 2026 | Figma jadi acuan, bukan PRD lama berbasis chatbot | Keduanya bertentangan |
| 26 Des 2026 | Chatbot ditunda sampai ada instruksi | Fokus ke desain Figma |
| 26 Des 2026 | Semua tampilan di `ui/`, data di `data/` | Lebih mudah dipahami |
| 26 Des 2026 | API nanti memakai Retrofit | |
| 26 Des 2026 | Splash digambar di Compose | Tampilan sama di semua versi Android |

## Hal yang perlu diingat

- Teks "Jelajahi Tumbuh" di Beranda mengikuti Figma, kemungkinan nama lama. Belum dipastikan.
- Nama "Ais" di Beranda masih contoh.
- Tautan prototipe Figma tidak konsisten dengan basis aturan. Pakai tabel aturan.
- CF di layar 46 (82%) tidak cocok dengan aturan R01.
- Delapan layar tidak bisa dicapai di prototipe: 05, 06, 19, 83, 84, 112, 115, 144.
- Figma belum punya tombol hapus pengingat dan keluar akun.
- `allowBackup` di manifest masih `true`.
