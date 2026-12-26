# Desain sistem rona.

24 Desember 2026 · kalma

Dokumen ini mengisi bagian 7 lembar kerja, berdasarkan 141 layar dan tautan prototipe di [Figma rona.](https://www.figma.com/design/3C2bUhTPqg9YGh5aLcow9a/rona.?node-id=31-10025) Fitur intinya adalah cek risiko dengan sistem pakar (forward chaining dan Certainty Factor), didukung edukasi, rawat diri, pengingat, dan bantuan darurat.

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
| UC11 | Kelola pengingat | 08, 23, 24 |
| UC12 | Siapkan catatan gejala | 22 |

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
        Rawat["Rawat diri (07, 25, 26)"]
        Edukasi["Edukasi (09, 27–29)"]
        Pengingat["Pengingat (08)"]
    end
    subgraph CEK["Cek risiko"]
        Usia["Pilih usia (04)"]
        Jalur["Pilih jalur (11)"]
        Keluhan["Pilih keluhan (12, 13)"]
        Tanya["Pertanyaan (39–130)"]
        Hasil["Hasil cek (18, 19, 46–134)"]
    end
    subgraph LANJUT["Bacaan dan tindak lanjut"]
        Detail["Detail artikel (10, 30–35, 135–144)"]
        Bantuan["Bantuan darurat (20)"]
        Layanan["Cari layanan (21)"]
        Catatan["Catatan gejala (22)"]
        Atur["Atur pengingat (23)"]
        Tersimpan["Pengingat tersimpan (24)"]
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
    Hasil -->|Cek ulang| Atur
    Rawat -->|Pilih panduan| Detail
    Edukasi -->|Pilih artikel| Detail
    Detail -->|Cek keluhan ini| Usia
    Pengingat -->|Tambah / Ubah| Atur
    Atur -->|Simpan| Tersimpan
    Tersimpan -->|Lihat daftar| Pengingat
    Layanan -->|Siapkan catatan| Catatan
    Layanan -->|Atur pengingat| Atur
    classDef darurat fill:#FDF1F3,stroke:#B3261E,color:#172D27
    class Bantuan darurat
```

Angka dalam kurung adalah nomor layar Figma. Agar mudah dibaca, tiga hal tidak digambar:

- Keempat tab di navigasi bawah bisa saling berpindah.
- Tombol "Panduan bantuan darurat" ada di semua layar pertanyaan, layar pilih usia, layar Pengingat, dan sebagian layar hasil.
- Semua layar punya tombol kembali.

### Tabel route (7.5)

Sebanyak 141 layar Figma cukup dibuat menjadi 20 layar Compose, karena semua pertanyaan memakai satu layar dan semua hasil memakai satu layar.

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
| `rawat-diri` | `RawatDiriScreen` | – | T |
| `edukasi` | `EdukasiScreen` | – | T |
| `artikel/{artikelId}` | `DetailArtikelScreen` | `artikelId` | T |
| `pengingat` | `PengingatScreen` | – | T |
| `pengingat/atur?id={id}` | `AturPengingatScreen` | `id` (opsional) | T |
| `pengingat/tersimpan/{id}` | `PengingatTersimpanScreen` | `id` | T |
| `bantuan` | `BantuanScreen` | – | T |
| `layanan` | `LayananScreen` | – | T |
| `catatan-gejala` | `CatatanGejalaScreen` | – | T |

Layar `cek/...` berada dalam satu nested graph dan berbagi `CekRisikoViewModel`. Jawaban kesehatan tidak dikirim lewat argument. Kalau pengguna sudah masuk, aplikasi langsung membuka `beranda`.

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

### 3b. Edukasi, pengingat, dan akun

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
    class PengingatViewModel {
        +simpan(pengingat)
        +hapus(id)
    }
    class AkunViewModel {
        +masuk(email, sandi)
        +daftar(nama, email, sandi)
        +pulihkan(email)
        +keluar()
    }
    class ArtikelRepository {
        <<interface>>
        +amatiSemua(kategori) Flow~List~Artikel~~
        +ambilById(id) Artikel?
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
        +keluar()
    }
    class FakeArtikelRepository
    class RoomArtikelRepository { -dao ArtikelDao }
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
    }
    BaseViewModel <|-- ArtikelViewModel
    BaseViewModel <|-- PengingatViewModel
    BaseViewModel <|-- AkunViewModel
    ArtikelViewModel --> ArtikelRepository
    PengingatViewModel --> PengingatRepository
    AkunViewModel --> AkunRepository
    ArtikelRepository <|.. FakeArtikelRepository
    ArtikelRepository <|.. RoomArtikelRepository
    PengingatRepository <|.. FakePengingatRepository
    PengingatRepository <|.. RoomPengingatRepository
    AkunRepository <|.. FakeAkunRepository
    AkunRepository <|.. ApiAkunRepository
    RoomPengingatRepository --> PenjadwalPengingat
    PenjadwalPengingat ..> PengingatWorker : menjadwalkan
    CoroutineWorker <|-- PengingatWorker
    ArtikelRepository ..> Artikel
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
| Inheritance | `BaseViewModel` ke empat ViewModel | Pengelolaan `uiState` ditulis sekali |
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
        int durasi_menit
        text isi
        text sumber
        text jalur_id FK "boleh kosong"
    }
    pengingat {
        int id PK
        text judul "netral"
        int waktu
        text jenis
        boolean aktif
    }
```

- **Database ini ada di HP (Room).** Aturan dan artikel diisi saat aplikasi pertama kali dibuka.
- **`gejala` memisahkan pertanyaan dari aturan.** Satu gejala, misalnya nyeri saat buang air kecil, bisa ditanyakan di jalur L1 dan P2 tetapi tetap memakai aturan yang sama.
- **`premis` menyimpan bagian JIKA.** Contoh R03: cairan dari penis (grup 1) DAN perih saat BAK (grup 2), dengan penguat 0,4 jika pernah berhubungan seksual.
- **`pengingat` sengaja tidak punya relasi ke `kondisi`,** supaya daftar pengingat tidak membocorkan hasil cek.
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
3. **Delapan layar tidak bisa dicapai di prototipe:** 05, 06, 19, 83, 84, 112, 115, dan 144.
4. **Tombol cek keluhan di artikel melewati pilihan usia.** Usia dibutuhkan untuk menyesuaikan tingkat risiko, jadi di desain ini pengguna memilih usia dulu.
5. **Tombol "Catat siklus haid" membuka Pengingat.** Layar pencatat siklusnya belum ada.
6. **Belum ada tombol hapus pengingat dan keluar akun.**

Semua nilai CF masih ilustrasi. Dokter atau bidan harus mengesahkannya sebelum aplikasi dipakai orang sungguhan.
