# Aturan pengerjaan

Berlaku untuk anggota tim dan AI assistant.

## Sebelum mulai

1. Baca [Memory.md](Memory.md) untuk tahu kondisi terakhir.
2. Cek fase yang sedang berjalan di [Phases.md](Phases.md).
3. Figma adalah acuan tampilan dan fitur.

## Kode

- Ikuti struktur di [Architecture.md](Architecture.md) dan token di [Design.md](Design.md).
- Jangan menulis warna atau ukuran teks langsung di layar kalau sudah ada di tema.
- Teks tampilan di `strings.xml`.
- Nama domain memakai bahasa Indonesia (`BerandaScreen`, `onBantuan`).
- Hindari `!!`.
- Komentar hanya untuk menjelaskan alasan.
- Library baru dibicarakan dulu, versinya di `libs.versions.toml`.
- Jangan menambah fitur di luar yang diminta. **Chatbot menunggu instruksi.**

## Privasi

- Jawaban dan hasil cek tidak disimpan dan tidak ditulis ke log.
- Notifikasi berjudul netral.
- Data contoh tidak memakai nama atau cerita orang sungguhan.
- Jangan commit `local.properties`, kunci API, atau keystore.

## Git

- Jangan push langsung ke `main`, dan `main` harus selalu bisa dijalankan.
- Satu tugas satu branch: `fitur/nama-tugas` atau `perbaikan/nama-masalah`.
- PR kecil, satu persetujuan anggota lain, build berhasil.
- PR yang mengubah tampilan menyertakan tangkapan layar.
- Perubahan tema, navigasi, dan `libs.versions.toml` dibuat di PR terpisah.

## Selesai berarti

- `./gradlew assembleDebug testDebugUnitTest` berhasil.
- Sudah dicoba di HP.
- [Memory.md](Memory.md) diperbarui kalau ada keputusan atau perubahan penting.

## Khusus AI assistant

- Baca file terkait sebelum mengubah.
- Kalau dokumen dan Figma bertentangan, tanyakan.
- Commit dan push hanya kalau diminta.
- Laporkan apa adanya, termasuk yang belum diuji.
