package com.example.rona.data.repository.contoh

import com.example.rona.data.model.Istilah

// Penjelasan diringkas dari artikel di aplikasi. Figma 160 berisi tujuh istilah, tetapi dokumen
// hanya menyebut Buah zakar (161) dan Anyang-anyangan (162). Lima lainnya masih sementara.
internal val istilahContoh: List<Istilah> = listOf(
    Istilah(
        id = "anyang-anyangan",
        nama = "Anyang-anyangan",
        penjelasan = "Sebutan sehari-hari untuk gejala infeksi saluran kemih (ISK), seperti perih saat buang air kecil atau sering ingin buang air kecil. ISK terjadi saat bakteri masuk ke saluran kencing.",
        artikelId = "isk"
    ),
    Istilah(
        id = "buah-zakar",
        nama = "Buah zakar",
        penjelasan = "Disebut juga testis. Letaknya di kantong kulit yang disebut skrotum. Wajar kalau satu buah zakar lebih besar atau menggantung lebih rendah.",
        artikelId = "nyeri-buah-zakar"
    ),
    Istilah(
        id = "keputihan",
        nama = "Keputihan",
        penjelasan = "Cairan alami dari vagina. Fungsinya menjaga vagina tetap bersih dan lembap. Hampir semua perempuan mengalaminya, terutama sejak pubertas.",
        artikelId = "keputihan"
    ),
    Istilah(
        id = "mimpi-basah",
        nama = "Mimpi basah",
        penjelasan = "Keluarnya air mani saat tidur. Ini bisa terjadi selama pubertas. Frekuensinya berbeda-beda, dan tidak mengalaminya juga bisa wajar.",
        artikelId = "mimpi-basah"
    ),
    Istilah(
        id = "rahim",
        nama = "Rahim",
        penjelasan = "Organ di dalam tubuh perempuan, tempat kehamilan berkembang.",
        artikelId = "organ-reproduksi"
    ),
    Istilah(
        id = "vagina",
        nama = "Vagina",
        penjelasan = "Saluran di bagian dalam. Vagina membersihkan dirinya sendiri, jadi yang perlu dirawat hanya bagian luarnya.",
        artikelId = "organ-reproduksi"
    ),
    Istilah(
        id = "vulva",
        nama = "Vulva",
        penjelasan = "Bagian luar area genital perempuan. Vulva berbeda dari vagina, yaitu saluran di bagian dalam.",
        artikelId = "organ-reproduksi"
    ),
)
