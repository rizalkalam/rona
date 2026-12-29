# Desain sistem rona.

24 Desember 2026 · diperbarui 29 Desember 2026 · kalma

Dokumen ini mengisi bagian 7 lembar kerja, berdasarkan 158 layar bernomor dan tautan prototipe di [Figma rona.](https://www.figma.com/design/3C2bUhTPqg9YGh5aLcow9a/rona.?node-id=31-10025) Fitur intinya adalah cek risiko dengan sistem pakar (forward chaining dan Certainty Factor), didukung edukasi, belajar interaktif, rawat diri, pengingat, profil, dan bantuan darurat.

Gambar siap tempel ada di folder `desain-sistem/`.

## 1. Use case diagram (7.1)

![Use case diagram](desain-sistem/01-use-case.png)

| Kode | Use case | Layar Figma |
|---|---|---|
| UC01 | Daftar akun | 02, 38 |
| UC02 | Masuk | 01 |
| UC03 | Pulihkan kata sandi | 36, 37 |
| UC04 | Cek risiko keluhan | 04, 11–13 |
| UC05 | Jawab pertanyaan | 39–130 |
| UC06 | Lihat hasil cek risiko | 18, 19, 46–134 |
| UC07 | Buka bantuan darurat (119, SAPA 129, IGD) | 20 |
| UC08 | Cari layanan kesehatan | 21 |
| UC09 | Baca artikel edukasi | 09, 10, 27–29, 33–35, 135–144 |
| UC10 | Baca panduan rawat diri | 07, 25, 26, 30–32 |
| UC11 | Kelola pengingat | 145–147 |
| UC12 | Siapkan catatan gejala | 22 |
| UC13 | Kelola profil dan keluar akun | 08, 23, 24 |
| UC14 | Tebak mitos atau fakta | 148–153 |
| UC15 | Kerjakan kuis singkat | 154–159 |
| UC16 | Buka kamus tubuh | 160–162 |

Layar 148–152 dan 154–158 masing-masing punya dua tampilan jawaban: "a" untuk jawaban tepat dan "b" untuk belum tepat.

Dokter atau bidan tidak menjadi aktor, karena Figma belum punya layar untuk mereka. Peran mereka saat ini adalah mengesahkan aturan di luar aplikasi.

## 2. Flowchart navigasi layar (7.3)

```mermaid
flowchart TD
    subgraph AKUN["Akun"]
        Masuk["Masuk (01)"]
        Daftar["Daftar (02)"]
        Privasi["Privasi (38)"]
        Pulihkan["Pulihkan kata sandi (36)"]
        Terkirim["Periksa kotak masuk (37)"]
    end
    subgraph TAB["Navigasi bawah"]
        Beranda["Beranda (03)"]
        Edukasi["Edukasi (09, 27–29)"]
        Rawat["Rawat diri (07, 25, 26)"]
        Profil["Profil (08)"]
    end
    subgraph CEK["Cek risiko"]
        Usia["Pilih usia (04)"]
        Jalur["Pilih jalur (11)"]
        Keluhan["Pilih keluhan (12, 13)"]
        Tanya["Pertanyaan (39–130)"]
        Hasil["Hasil cek (18, 19, 46–134)"]
    end
    subgraph BELAJAR["Belajar interaktif"]
        Mitos["Mitos atau fakta (148–153)"]
        Kuis["Kuis singkat (154–159)"]
        Kamus["Kamus tubuh (160)"]
        Istilah["Detail istilah (161, 162)"]
    end
    subgraph PENGINGAT["Pengingat"]
        Pengingat["Pengingat (145)"]
        Atur["Atur pengingat (146)"]
        Tersimpan["Pengingat tersimpan (147)"]
    end
    subgraph PROFIL["Kelola profil"]
        Ubah["Ubah profil (23)"]
        Keluar["Keluar akun (24)"]
    end
    subgraph LANJUT["Bacaan dan tindak lanjut"]
        Detail["Detail artikel (10, 30–35, 135–144)"]
        Bantuan["Bantuan darurat (20)"]
        Layanan["Cari layanan (21)"]
        Catatan["Catatan gejala (22)"]
    end
    Masuk -->|Daftar| Daftar
    Masuk -->|Lupa kata sandi| Pulihkan
    Pulihkan -->|Kirim tautan| Terkirim
    Terkirim -->|Kembali ke masuk| Masuk
    Daftar -->|Baca kebijakan| Privasi
    Masuk -->|Masuk| Beranda
    Daftar -->|Buat akun| Beranda
    Beranda -->|Mulai cek risiko| Usia
    Beranda -->|Butuh bantuan| Bantuan
    Beranda -->|Tombol lonceng| Pengingat
    Beranda -->|Cari layanan| Layanan
    Usia -->|Pilih kelompok usia| Jalur
    Usia -->|Di luar rentang| Hasil
    Jalur -->|Laki-laki / Perempuan| Keluhan
    Jalur -->|Tidak yakin| Hasil
    Keluhan -->|Pilih keluhan| Tanya
    Tanya -->|Jawab, masih ada pertanyaan| Tanya
    Tanya -->|Tanda bahaya atau selesai| Hasil
    Hasil -->|Baca artikel| Detail
    Hasil -->|Darurat| Bantuan
    Hasil -->|Cari Puskesmas| Layanan
    Rawat -->|Pilih panduan| Detail
    Edukasi -->|Pilih artikel| Detail
    Edukasi -->|Mitos atau fakta?| Mitos
    Edukasi -->|Kuis singkat| Kuis
    Edukasi -->|Kamus tubuh| Kamus
    Mitos -->|Baca artikelnya| Detail
    Kuis -->|Baca artikelnya| Detail
    Kamus -->|Pilih istilah| Istilah
    Istilah -->|Baca artikel| Detail
    Profil -->|Ubah profil| Ubah
    Profil -->|Keluar akun| Keluar
    Keluar -->|Ya, keluar| Masuk
    Detail -->|Cek keluhan ini| Usia
    Pengingat -->|Tambah / Ubah| Atur
    Atur -->|Simpan| Tersimpan
    Tersimpan -->|Lihat daftar| Pengingat
    Layanan -->|Siapkan catatan| Catatan
    classDef darurat fill:#FDF1F3,stroke:#B3261E,color:#172D27
    class Bantuan darurat
```

Angka dalam kurung adalah nomor layar Figma. Agar mudah dibaca, enam hal tidak digambar:

- Keempat tab di navigasi bawah bisa saling berpindah.
- Tombol "Panduan bantuan darurat" ada di semua layar pertanyaan, layar pilih usia, layar Pengingat, dan sebagian layar hasil.
- Selain keempat tab dan layar Masuk, semua layar punya tombol kembali.
- Profil juga membuka Privasi (38), Cari layanan (21), dan Bantuan darurat (20).
- Layar Selesai pada Mitos atau fakta membuka Kuis singkat.
- Panduan Rawat diri dan artikel Edukasi saling menautkan: 30 dengan 141, 31 dengan 135, dan 32 dengan 10. Tombolnya "Pelajari alasannya" dan "Lihat panduannya".

### Tabel route (7.5)

Sebanyak 158 layar Figma cukup dibuat menjadi 28 layar Compose. Semua pertanyaan memakai satu layar, begitu juga semua hasil, kartu mitos atau fakta, dan soal kuis. Jawaban tepat, belum tepat, dan Selesai adalah keadaan (state) di layar yang sama, bukan route baru.

| Route | Composable | Argument | Start |
|---|---|---|---|
| `masuk` | `MasukScreen` | – | Y |
| `daftar` | `DaftarScreen` | – | T |
| `privasi` | `PrivasiScreen` | – | T |
| `pulihkan` | `PulihkanScreen` | – | T |
| `pulihkan/terkirim` | `PulihkanTerkirimScreen` | – | T |
| `beranda` | `BerandaScreen` | – | T |
| `cek/usia?jalurId={jalurId}` | `PilihUsiaScreen` | `jalurId` (opsional) | T |
| `cek/jalur` | `PilihJalurScreen` | – | T |
| `cek/keluhan/{untuk}` | `PilihKeluhanScreen` | `untuk` | T |
| `cek/pertanyaan` | `PertanyaanScreen` | – | T |
| `cek/hasil` | `HasilScreen` | – | T |
| `edukasi` | `EdukasiScreen` | – | T |
| `edukasi/semua` | `SemuaTopikScreen` | – | T |
| `edukasi/mitos-fakta` | `MitosFaktaScreen` | – | T |
| `edukasi/kuis` | `KuisScreen` | – | T |
| `edukasi/kamus` | `KamusScreen` | – | T |
| `edukasi/kamus/{istilahId}` | `DetailIstilahScreen` | `istilahId` | T |
| `rawat-diri` | `RawatDiriScreen` | – | T |
| `artikel/{artikelId}` | `DetailArtikelScreen` | `artikelId` | T |
| `profil` | `ProfilScreen` | – | T |
| `profil/ubah` | `UbahProfilScreen` | – | T |
| `profil/keluar` | `KeluarAkunScreen` | – | T |
| `pengingat` | `PengingatScreen` | – | T |
| `pengingat/atur?id={id}` | `AturPengingatScreen` | `id` (opsional) | T |
| `pengingat/tersimpan/{id}` | `PengingatTersimpanScreen` | `id` | T |
| `bantuan` | `BantuanScreen` | – | T |
| `layanan` | `LayananScreen` | – | T |
| `catatan-gejala` | `CatatanGejalaScreen` | – | T |

Layar `cek/...` berada dalam satu nested graph dan berbagi `CekRisikoViewModel`. Jawaban kesehatan tidak dikirim lewat argument. Kalau pengguna sudah masuk, aplikasi langsung membuka `beranda`. Navigasi bawah hanya memuat `beranda`, `edukasi`, `rawat-diri`, dan `profil`.

## 3. Class diagram (7.6)

### 3a. Cek risiko

```mermaid
classDiagram
    direction TB
    class PertanyaanScreen { <<Composable>> }
    class HasilScreen { <<Composable>> }
    class BaseViewModel~S~ {
        <<abstract>>
        -_uiState MutableStateFlow~S~
        +uiState StateFlow~S~
        #ubahState(ubah)
    }
    class CekRisikoViewModel {
        -repository
        -mesin
        -fakta Map~String, Jawaban~
        +pilihUsia(usia)
        +pilihKeluhan(jalurId)
        +jawab(jawaban)
        +kembali()
    }
    class CekRisikoUiState {
        <<data class>>
        +usia KelompokUsia?
        +pertanyaan Pertanyaan?
        +nomor Int
        +total Int
        +hasil HasilCek?
    }
    class MesinInferensi {
        +periksaBahaya() Kondisi?
        +simpulkan() HasilCek
        -gabungkanCf() Double
        -sesuaikanTingkat()
    }
    class BasisPengetahuanRepository {
        <<interface>>
        +ambilPertanyaan(jalurId) List~Pertanyaan~
        +ambilAturan() List~AturanPakar~
    }
    class FakeBasisPengetahuanRepository
    class RoomBasisPengetahuanRepository { -dao BasisPengetahuanDao }
    class BasisPengetahuanDao { <<interface>> }
    class AturanPakar {
        <<abstract>>
        +id String
        +kondisi Kondisi
        +hitungCf(fakta)* Double
    }
    class AturanBahaya { +hitungCf(fakta) Double }
    class AturanDiagnosis {
        +cfPakar Double
        +hitungCf(fakta) Double
    }
    class HasilCek { <<sealed>> }
    class Darurat { +kondisi Kondisi }
    class Terdeteksi { +daftar List~KondisiTerdeteksi~ }
    class InformasiKurang { <<object>> }
    class TidakTerdeteksi { <<object>> }
    class Kondisi {
        <<data class>>
        +id String
        +nama String
        +tingkat TingkatRisiko
        +artikelId String?
    }
    class Pertanyaan {
        <<data class>>
        +id String
        +gejalaId String
        +teks String
        +bolehDilewati Boolean
    }
    class Jawaban {
        <<enum>>
        YA 1.0
        RAGU 0.5
        TIDAK_TAHU 0.2
        TIDAK 0.0
        LEWATI 0.0
    }
    class TingkatRisiko {
        <<enum>>
        RENDAH
        SEDANG
        TINGGI
        DARURAT
    }
    PertanyaanScreen ..> CekRisikoViewModel : mengamati
    HasilScreen ..> CekRisikoViewModel : mengamati
    BaseViewModel <|-- CekRisikoViewModel
    CekRisikoViewModel --> CekRisikoUiState
    CekRisikoViewModel --> MesinInferensi
    CekRisikoViewModel --> BasisPengetahuanRepository
    CekRisikoUiState --> Pertanyaan
    CekRisikoUiState --> HasilCek
    CekRisikoViewModel ..> Jawaban
    BasisPengetahuanRepository <|.. FakeBasisPengetahuanRepository
    BasisPengetahuanRepository <|.. RoomBasisPengetahuanRepository
    RoomBasisPengetahuanRepository --> BasisPengetahuanDao
    MesinInferensi ..> AturanPakar
    MesinInferensi ..> HasilCek
    AturanPakar <|-- AturanBahaya
    AturanPakar <|-- AturanDiagnosis
    AturanPakar --> Kondisi
    HasilCek <|-- Darurat
    HasilCek <|-- Terdeteksi
    HasilCek <|-- InformasiKurang
    HasilCek <|-- TidakTerdeteksi
    Kondisi --> TingkatRisiko
```

### 3b. Edukasi, belajar interaktif, pengingat, dan akun

```mermaid
classDiagram
    direction TB
    class BaseViewModel~S~ {
        <<abstract>>
        -_uiState MutableStateFlow~S~
        +uiState StateFlow~S~
        #ubahState(ubah)
    }
    class ArtikelViewModel {
        +pilihTarget(target)
        +cari(kata)
        +muat()
    }
    class BelajarViewModel {
        -skor Int
        +tebak(kartuId, jawaban)
        +pilih(soalId, pilihanId)
        +lanjut()
        +ulangi()
        +cariIstilah(kata)
    }
    class PengingatViewModel {
        +simpan(pengingat)
        +hapus(id)
    }
    class AkunViewModel {
        +masuk(email, sandi)
        +daftar(nama, email, sandi)
        +pulihkan(email)
        +ubahProfil(nama, email)
        +keluar()
    }
    class ArtikelRepository {
        <<interface>>
        +amatiSemua(kategori) Flow~List~Artikel~~
        +ambilById(id) Artikel?
    }
    class BelajarRepository {
        <<interface>>
        +ambilKartuMitos() List~KartuMitos~
        +ambilSoalKuis() List~SoalKuis~
        +ambilIstilah() List~Istilah~
    }
    class PengingatRepository {
        <<interface>>
        +amatiSemua() Flow~List~Pengingat~~
        +simpan(pengingat)
        +hapus(id)
    }
    class AkunRepository {
        <<interface>>
        +sesi Flow~Sesi?~
        +masuk(email, sandi)
        +daftar(nama, email, sandi)
        +pulihkan(email)
        +ubahProfil(nama, email)
        +keluar()
    }
    class FakeArtikelRepository
    class RoomArtikelRepository { -dao ArtikelDao }
    class FakeBelajarRepository
    class RoomBelajarRepository { -dao BelajarDao }
    class FakePengingatRepository
    class RoomPengingatRepository {
        -dao PengingatDao
        -penjadwal PenjadwalPengingat
    }
    class FakeAkunRepository
    class ApiAkunRepository {
        -api AkunApi
        -sesi SesiDataStore
    }
    class PenjadwalPengingat {
        +jadwalkan(pengingat)
        +batalkan(id)
    }
    class CoroutineWorker { <<WorkManager>> }
    class PengingatWorker { +doWork() Result }
    class Artikel {
        <<data class>>
        +id String
        +judul String
        +kategori KategoriArtikel
        +target TargetPembaca
        +jalurId String?
        +terkaitId String?
    }
    class KartuMitos {
        <<data class>>
        +id String
        +pernyataan String
        +fakta Boolean
        +penjelasan String
        +sumber Sumber
        +artikelId String?
    }
    class SoalKuis {
        <<data class>>
        +id String
        +pertanyaan String
        +pilihan List~PilihanKuis~
        +penjelasan String
        +sumber Sumber
        +artikelId String?
    }
    class Istilah {
        <<data class>>
        +id String
        +nama String
        +penjelasan String
        +artikelId String?
    }
    class Sumber {
        <<data class>>
        +id String
        +sitasi String
        +url String
    }
    class Pengingat {
        <<data class>>
        +id Long
        +judul String
        +waktu Instant
        +jenis JenisPengingat
        +aktif Boolean
    }
    class Sesi {
        <<data class>>
        +token String
        +namaPanggilan String
        +email String
    }
    BaseViewModel <|-- ArtikelViewModel
    BaseViewModel <|-- BelajarViewModel
    BaseViewModel <|-- PengingatViewModel
    BaseViewModel <|-- AkunViewModel
    ArtikelViewModel --> ArtikelRepository
    BelajarViewModel --> BelajarRepository
    PengingatViewModel --> PengingatRepository
    AkunViewModel --> AkunRepository
    ArtikelRepository <|.. FakeArtikelRepository
    ArtikelRepository <|.. RoomArtikelRepository
    BelajarRepository <|.. FakeBelajarRepository
    BelajarRepository <|.. RoomBelajarRepository
    PengingatRepository <|.. FakePengingatRepository
    PengingatRepository <|.. RoomPengingatRepository
    AkunRepository <|.. FakeAkunRepository
    AkunRepository <|.. ApiAkunRepository
    RoomPengingatRepository --> PenjadwalPengingat
    PenjadwalPengingat ..> PengingatWorker : menjadwalkan
    CoroutineWorker <|-- PengingatWorker
    ArtikelRepository ..> Artikel
    BelajarRepository ..> KartuMitos
    BelajarRepository ..> SoalKuis
    BelajarRepository ..> Istilah
    KartuMitos --> Sumber
    SoalKuis --> Sumber
    PengingatRepository ..> Pengingat
    AkunRepository ..> Sesi
```

Nama berikut bisa langsung dipakai di bagian 2.1 lembar kerja:

| Konsep OOP | Class | Alasan |
|---|---|---|
| Interface | `BasisPengetahuanRepository` | ViewModel tidak bergantung pada asal data |
| Implementasi 1 | `FakeBasisPengetahuanRepository` | Tampilan dan test berjalan tanpa database |
| Implementasi 2 | `RoomBasisPengetahuanRepository` | Aturan tersedia saat offline |
| Inheritance | `AturanPakar` ke `AturanBahaya` dan `AturanDiagnosis` | Keduanya punya kondisi, tetapi cara menghitung CF-nya berbeda |
| Inheritance | `BaseViewModel` ke lima ViewModel | Pengelolaan `uiState` ditulis sekali |
| Enkapsulasi | `_uiState` private di `BaseViewModel` | Layar hanya bisa membaca state |

## 4. ERD (7.7)

```mermaid
erDiagram
    jalur ||--|{ pertanyaan : "berisi"
    gejala ||--o{ pertanyaan : "ditanyakan lewat"
    gejala |o--o{ jalur : "keluhan utama"
    gejala ||--o{ premis : "dicek oleh"
    aturan ||--|{ premis : "punya"
    kondisi ||--|{ aturan : "disimpulkan oleh"
    artikel |o--o{ kondisi : "menjelaskan"
    jalur |o--o{ artikel : "tombol cek keluhan"
    artikel |o--o| artikel : "pasangan panduan"
    artikel |o--o{ kartu_mitos : "dibaca lanjut"
    artikel |o--o{ soal_kuis : "dibaca lanjut"
    artikel |o--o{ istilah : "dibaca lanjut"
    soal_kuis ||--|{ pilihan_kuis : "punya"
    sumber ||--o{ kartu_mitos : "mendasari"
    sumber ||--o{ soal_kuis : "mendasari"
    jalur {
        text id PK "L1-L4, P1-P4, S1-S2"
        text nama
        text untuk "LAKI_LAKI, PEREMPUAN, SEMUA"
        text gejala_utama_id FK "boleh kosong"
    }
    gejala {
        text id PK
        text nama
    }
    pertanyaan {
        text id PK "misalnya L1-Q1"
        text jalur_id FK
        text gejala_id FK
        int urutan
        text teks
        text penjelasan
        boolean tanda_bahaya
        boolean boleh_dilewati
    }
    aturan {
        text id PK "RF01-RF05, R01-R27"
        text kondisi_id FK
        text jenis "BAHAYA, DIAGNOSIS"
        real cf_pakar
        text sumber
        text disahkan_oleh "kosong = draf"
    }
    premis {
        int id PK
        text aturan_id FK
        text gejala_id FK
        int grup "grup sama = ATAU, beda = DAN"
        text jawaban "YA, TIDAK"
        real cf_penguat "kosong = premis wajib"
    }
    kondisi {
        text id PK
        text nama
        text tingkat "RENDAH sampai DARURAT"
        text penjelasan
        text langkah
        text tanda_igd
        int cek_ulang_hari "boleh kosong"
        text artikel_id FK "boleh kosong"
    }
    artikel {
        text id PK
        text judul
        text kategori "EDUKASI, RAWAT_DIRI"
        text target "SEMUA, LAKI_LAKI, PEREMPUAN"
        int durasi_menit "kosong untuk panduan"
        text isi "panduan: satu langkah per baris"
        text sumber
        text jalur_id FK "boleh kosong"
        text terkait_id FK "panduan atau artikel pasangannya"
    }
    kartu_mitos {
        text id PK
        int urutan
        text pernyataan
        boolean fakta "false = mitos"
        text penjelasan
        text sumber_id FK
        text artikel_id FK "boleh kosong"
    }
    soal_kuis {
        text id PK
        int urutan
        text pertanyaan
        text penjelasan
        text sumber_id FK
        text artikel_id FK "boleh kosong"
    }
    pilihan_kuis {
        text id PK
        text soal_id FK
        int urutan
        text teks
        boolean benar "satu per soal"
    }
    istilah {
        text id PK
        text nama
        text penjelasan
        text artikel_id FK "boleh kosong"
    }
    sumber {
        text id PK
        text sitasi
        text url
        text disahkan_oleh "kosong = draf"
    }
    pengingat {
        int id PK
        text judul "netral"
        int waktu
        text jenis
        boolean aktif
    }
```

- **Database ini ada di HP (Room).** Aturan, artikel, kartu, soal, dan istilah diisi saat aplikasi pertama kali dibuka.
- **`gejala` memisahkan pertanyaan dari aturan.** Satu gejala, misalnya nyeri saat buang air kecil, bisa ditanyakan di jalur L1 dan P2 tetapi tetap memakai aturan yang sama.
- **`premis` menyimpan bagian JIKA.** Contoh R03: cairan dari penis (grup 1) DAN perih saat BAK (grup 2), dengan penguat 0,4 jika pernah berhubungan seksual.
- **`pengingat` sengaja tidak punya relasi ke `kondisi`,** supaya daftar pengingat tidak membocorkan hasil cek.
- **`artikel` juga menyimpan panduan Rawat diri** (`kategori` RAWAT_DIRI). Panduan berisi langkah praktis, sedangkan alasannya ada di artikel Edukasi pasangannya lewat `terkait_id`.
- **`sumber` dipisah dari kartu dan soal,** supaya satu jurnal bisa dipakai beberapa kali dan status pengesahannya tercatat.
- **Skor kuis tidak disimpan.** Skor hanya ada di memori selama kuis dibuka.
- **Jawaban dan hasil cek tidak disimpan,** karena Figma tidak punya layar riwayat dan datanya sangat sensitif.
- **Akun ada di server** (`users` dan `password_resets`). HP hanya menyimpan sesi di DataStore, jadi keduanya tidak masuk ERD ini.

## 5. Sequence diagram (7.8)

### 5a. Cek risiko

```mermaid
sequenceDiagram
    actor R as Remaja
    participant S as PertanyaanScreen
    participant V as CekRisikoViewModel
    participant P as BasisPengetahuanRepository
    participant D as Room
    participant M as MesinInferensi
    R->>S: Pilih usia, jalur, lalu keluhan
    S->>V: pilihKeluhan(jalurId)
    V->>P: ambilPertanyaan(jalurId), ambilAturan()
    P->>D: query lewat DAO
    D-->>P: pertanyaan dan aturan
    P-->>V: List Pertanyaan, List AturanPakar
    V-->>S: uiState: pertanyaan 1
    loop Setiap pertanyaan
        R->>S: Ya, Ragu-ragu, Tidak tahu, Tidak, atau Lewati
        S->>V: jawab(jawaban)
        V->>M: periksaBahaya(aturan, fakta)
        M-->>V: Kondisi? (null jika tidak ada bahaya)
        break Tanda bahaya terpenuhi
            V-->>S: hasil = Darurat
            S-->>R: Buka HasilScreen, kuesioner berhenti
        end
        V-->>S: uiState: pertanyaan berikutnya
    end
    V->>M: simpulkan(aturan, fakta, usia)
    M->>M: hitung CF, saring CF ≥ 0,5
    M->>M: sesuaikan dan urutkan tingkat
    M-->>V: HasilCek
    V-->>S: uiState.hasil
    S-->>R: Buka HasilScreen
    Note over V: Jawaban hanya di memori
```

Contoh hitungan CF: `CF gabungan = CF1 + CF2 × (1 − CF1)`, jadi 0,70 dan 0,40 menghasilkan 0,82.

Kalau tidak ada kondisi dengan CF minimal 0,5, hasilnya ditentukan begini. Aturan ini usulan saya, karena Figma belum menjelaskannya:

- Semua jawaban "Tidak": layar 19, tidak terdeteksi.
- Ada jawaban lain: layar 18, informasi belum cukup.

### 5b. Pengingat

```mermaid
sequenceDiagram
    actor R as Remaja
    participant S as AturPengingatScreen
    participant V as PengingatViewModel
    participant P as RoomPengingatRepository
    participant D as PengingatDao
    participant J as PenjadwalPengingat
    participant W as PengingatWorker
    R->>S: Pilih jadwal, tekan Simpan
    S->>R: Minta izin notifikasi (Android 13+)
    R-->>S: Izinkan atau tolak
    S->>V: simpan(pengingat)
    V->>P: simpan(pengingat)
    P->>D: upsert(pengingat)
    D-->>P: id
    P->>J: jadwalkan(pengingat)
    J->>W: enqueue dengan jeda sampai waktu
    P-->>V: berhasil
    V-->>S: Buka Pengingat tersimpan
    Note over J,W: Menunggu sampai waktunya
    W->>D: ambil pengingat berdasarkan id
    D-->>W: pengingat
    alt Aktif dan izin diberikan
        W-->>R: Notifikasi berjudul netral
    else Nonaktif atau izin ditolak
        W->>W: selesai tanpa notifikasi
    end
```

Di Figma, pengingat masih simulasi. Di aplikasi, notifikasinya dikirim sungguhan supaya syarat WorkManager dan Notification di lembar kerja terpenuhi.

## 6. Yang perlu diperbaiki di Figma

1. **Tautan prototipe tidak boleh dijadikan logika aplikasi.** Di jalur Luka atau kutil, menjawab "Tidak" untuk semua pertanyaan tetap berakhir di "Kemungkinan sifilis". Di jalur Nyeri saat BAK laki-laki, hasilnya tetap ISK. Aplikasi harus memakai tabel Basis aturan.
2. **CF di layar 46 tidak cocok dengan aturannya.** Layar menampilkan 82%, tetapi R01 di tabel hanya punya CF 0,7 tanpa penguat 0,4.
3. **Tujuh layar tidak bisa dicapai di prototipe:** 05, 06, 19, 83, 84, 112, dan 115.
4. **Tombol cek keluhan di artikel melewati pilihan usia.** Usia dibutuhkan untuk menyesuaikan tingkat risiko, jadi di desain ini pengguna memilih usia dulu.
5. **Belum ada tombol hapus pengingat.**
6. **Skor kuis di layar 159 masih contoh.** Tulisannya selalu "4 dari 5 tepat". Aplikasi harus menghitungnya dari jawaban pengguna.
7. **Baru dua dari tujuh istilah kamus yang punya layar detail,** yaitu Buah zakar (161) dan Anyang-anyangan (162).

Semua nilai CF masih ilustrasi. Dokter atau bidan harus mengesahkannya sebelum aplikasi dipakai orang sungguhan.

## 7. Sumber jurnal isi interaktif

Isi berikut adalah data contoh untuk presentasi. Jurnalnya asli, tetapi kalimatnya belum disahkan dokter atau bidan.

**Mitos atau fakta**

| Layar | Pernyataan | Jawaban | Jurnal |
|---|---|---|---|
| 148 | Keputihan selalu tanda penyakit. | Mitos | [Paladine HL, Desai UA. Am Fam Physician. 2018;97(5):321–329](https://www.aafp.org/pubs/afp/issues/2018/0301/p321.html) |
| 149 | Vaksin HPV hanya untuk perempuan. | Mitos | [Meites E, dkk. MMWR. 2016;65(49):1405–1408](https://doi.org/10.15585/mmwr.mm6549a5) |
| 150 | Siklus haid remaja bisa berjarak 21 sampai 45 hari. | Fakta | [Itriyeva K. Curr Probl Pediatr Adolesc Health Care. 2022;52(5):101183](https://pubmed.ncbi.nlm.nih.gov/35527220/) |
| 151 | Orang dengan klamidia pasti merasakan gejala. | Mitos | [Fortas C, dkk. PLOS Glob Public Health. 2024;4(5):e0003226](https://doi.org/10.1371/journal.pgph.0003226) |
| 152 | Obat pencegahan HIV harus dimulai dalam 72 jam setelah paparan. | Fakta | [Tanner MR, dkk. MMWR Recomm Rep. 2025;74(1):1–56](https://doi.org/10.15585/mmwr.rr7401a1) |

**Kuis singkat**

| Layar | Soal | Jawaban | Jurnal |
|---|---|---|---|
| 154 | Apa yang sebaiknya dihindari saat merawat area kewanitaan? | Membilas bagian dalam vagina | [Graziottin A. Womens Health (Lond). 2024;20:17455057231223716](https://doi.org/10.1177/17455057231223716) |
| 155 | Buah zakar tiba-tiba nyeri hebat. Apa yang harus dilakukan? | Ke IGD atau telepon 119 | [Sharp VJ, dkk. Am Fam Physician. 2013;88(12):835–840](https://www.aafp.org/pubs/afp/issues/2013/1215/p835.html) |
| 156 | Apa yang membantu mencegah infeksi saluran kemih berulang? | Minum lebih banyak air | [Hooton TM, dkk. JAMA Intern Med. 2018;178(11):1509–1515](https://doi.org/10.1001/jamainternmed.2018.4204) |
| 157 | Nyeri haid seperti apa yang perlu diperiksa? | Nyeri yang makin berat dan lama | [Osayande AS, Mehulic S. Am Fam Physician. 2014;89(5):341–346](https://www.aafp.org/pubs/afp/issues/2014/0301/p341.html) |
| 158 | Bagaimana cara tahu pasti seseorang tertular HIV? | Lewat tes HIV | [US Preventive Services Task Force. JAMA. 2019](https://doi.org/10.1001/jama.2019.6587) |

**Batas pemakaian sumber**

- Penelitian Hooton melibatkan perempuan dewasa yang sering terkena infeksi dan sedikit minum, bukan remaja.
- Angka 6 dari 10 di kajian Fortas berasal dari perempuan di negara berpendapatan rendah dan menengah.
- Info tempat layanan di Indonesia, seperti 119, IGD, Puskesmas, dan VCT, bukan berasal dari jurnal tersebut.
- Batas haid 8 hari dan tidak haid 3 bulan mengikuti aturan R19 dan R20.
- Isi Kamus tubuh diringkas dari artikel di aplikasi dan belum punya jurnal sendiri.
