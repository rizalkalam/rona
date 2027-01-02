# Desain tampilan

Sumber: [Figma rona.](https://www.figma.com/design/3C2bUhTPqg9YGh5aLcow9a/rona.?node-id=31-10025). Lebar frame 390. Hanya mode terang. Warna dinamis dimatikan.

## Warna (`ui/theme/Color.kt`)

| Nama | Hex | Dipakai untuk |
|---|---|---|
| Hijau | `#1F5A48` | primary, tombol utama |
| HijauTua | `#143E34` | logo |
| HijauMuda | `#D9EFE1` | kartu cek risiko, tab aktif |
| HijauPucat | `#EDF5EE` | lencana, catatan |
| UnguMuda / UnguTua | `#EBE8FA` / `#443C73` | Rawat diri |
| JinggaMuda / CokelatTua | `#FFE9DB` / `#753D23` | Edukasi, tombol "Mitos" |
| Latar | `#F9FAF7` | background |
| TeksUtama | `#172D27` | judul dan isi |
| TeksSekunder | `#4E625A` | keterangan |
| Garis | `#DCE5DE` | tepi kartu |
| Merah | `#A8263F` | darurat |
| MerahMuda / MerahPucat | `#FCE7EB` / `#FDF1F3` | latar darurat |
| MerahGaris / MerahTua | `#F3C4CE` / `#702437` | tepi dan teks darurat |

Warna tingkat risiko kuning dan jingga belum diambil dari Figma. Tambahkan saat mengerjakan layar hasil.

## Tipografi (`ui/theme/Type.kt`)

Font **Plus Jakarta Sans** (lisensi OFL di `app/src/main/assets/licenses/`).

| Style Material | Ukuran/tinggi | Tebal | Contoh |
|---|---|---|---|
| headlineLarge | 32/36 | ExtraBold | "Hai, Ais!" |
| headlineMedium | 30/34 | ExtraBold | judul hasil |
| headlineSmall | 25/36 | ExtraBold | judul kartu cek risiko |
| titleLarge | 23/33 | ExtraBold | tulisan logo |
| titleMedium | 17/24 | ExtraBold | judul bagian |
| titleSmall | 14/20 | Bold | judul kartu |
| bodyLarge | 14/20 | Medium | paragraf |
| bodyMedium | 13/18 | Medium | isi kartu |
| bodySmall | 12/17 | Medium | keterangan |
| labelLarge | 14/20 | Bold | tombol |
| labelMedium | 11/16 | ExtraBold | label bagian |
| labelSmall | 10/14 | SemiBold | tab |

## Bentuk dan jarak

- Sudut: kecil 12, sedang 16, besar 21. Tombol utama 15, kartu jelajah 18.
- Jarak tepi layar 22, jarak antarbagian 12.
- Tombol utama minimal setinggi 50.

## Panduan Rawat diri (layar 30–32)

- Satu kartu berisi empat langkah bernomor. Nomor memakai lingkaran `#D9EFE1` dan teks `#1F5A48`.
- Kartu panduan di daftar menulis "4 langkah", bukan lama baca.
- Tombol utama "Pelajari alasannya" membuka artikel. Di artikel, tombol kecil "Lihat panduannya" membuka panduan.

## Belajar interaktif (layar 148–162)

- Kartu pernyataan ungu `#EBE8FA`, tombol Mitos jingga, tombol Fakta hijau muda.
- Jawaban tepat: kartu `#D9EFE1`. Belum tepat: kartu `#FFF0E0` dengan label `#9B421D`. Labelnya selalu berupa teks, tidak hanya warna.
- Bilah kemajuan lima ruas dan tulisan "1 dari 5" di atas soal.
- Sitasi jurnal memakai teks kecil di bawah penjelasan dan bisa diketuk.

## Komponen yang sudah ada

| Komponen | File |
|---|---|
| `LogoRona` | `ui/component/LogoRona.kt` |
| `TombolUtama` | `ui/component/TombolUtama.kt` |
| `KolomTeks`, `KolomKataSandi` | `ui/component/` |
| `BilahJudul` (tombol kembali dan judul) | `ui/component/BilahJudul.kt` |
| `KartuBaris` (ikon dan keterangan boleh kosong) | `ui/component/KartuBaris.kt` |
| `IsiBaris` (isi `KartuBaris` tanpa kartu) | `ui/component/KartuBaris.kt` |
| `KolomCari` | `ui/component/KolomCari.kt` |
| Edukasi, Semua topik, Detail artikel | `ui/edukasi/` |
| Rawat diri, Panduan | `ui/rawatdiri/` |
| Mitos atau fakta, Kuis, Kamus | `ui/belajar/` |
| `Kemajuan`, `KartuJawaban`, `TautanSumber`, `KartuRingkasan` | `ui/belajar/KomponenBelajar.kt` |
| `Kartu`, `Lencana` | `ui/component/Kartu.kt` |
| `NavigasiBawah` | `ui/navigation/NavigasiBawah.kt` |
| Splash screen (1,2 detik) | `ui/splash/SplashScreen.kt` |
| Beranda | `ui/beranda/BerandaScreen.kt` |

## Cara menerapkan layar baru

1. Buka frame di Figma dan salin link-nya (klik kanan → Copy link to selection).
2. Pakai warna, style teks, dan komponen yang sudah ada sebelum membuat baru.
3. Ikon diambil dari Figma dalam bentuk SVG, lalu dijadikan vector drawable bernama `ic_*.xml`.
4. Teks ditaruh di `res/values/strings.xml`.
5. Bandingkan hasil di HP dengan Figma.
