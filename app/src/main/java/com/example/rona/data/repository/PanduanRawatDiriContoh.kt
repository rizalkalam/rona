package com.example.rona.data.repository

import com.example.rona.data.model.Artikel
import com.example.rona.data.model.BagianArtikel
import com.example.rona.data.model.IkonArtikel
import com.example.rona.data.model.KategoriArtikel
import com.example.rona.data.model.TargetPembaca
import com.example.rona.data.model.TopikArtikel
import com.example.rona.data.model.WarnaArtikel

private const val CATATAN_PANDUAN =
    "Kalau ada perubahan yang membuatmu khawatir, kamu bisa bertanya kepada tenaga medis."

// Angka di komentar adalah nomor layar Figma
internal val PanduanRawatDiriContoh = listOf(
    // 30. Sementara: langkahnya disusun dari artikel 141, belum dicocokkan dengan Figma
    Artikel(
        id = "panduan-penis",
        judul = "Merawat penis setiap hari",
        ringkasan = "Kebiasaan sederhana membantu menjaga kebersihan dan mencegah balanitis.",
        kategori = KategoriArtikel.RAWAT_DIRI,
        topik = TopikArtikel.KELUHAN,
        target = TargetPembaca.LAKI_LAKI,
        ikon = IkonArtikel.PERISAI,
        warna = WarnaArtikel.HIJAU,
        terkaitId = "balanitis",
        bagian = listOf(
            BagianArtikel(
                "Langkah setiap hari",
                butir = listOf(
                    "Cuci tangan sebelum buang air kecil.",
                    "Bersihkan dengan air saja, karena sabun bisa mengiritasi kulit.",
                    "Kalau belum disunat, bersihkan juga bagian bawah kulup.",
                    "Keringkan setelah dibersihkan.",
                )
            ),
        ),
        catatan = CATATAN_PANDUAN,
    ),
    // 31
    Artikel(
        id = "panduan-vulva",
        judul = "Merawat vulva dengan lembut",
        ringkasan = "Vulva adalah bagian luar area genital. Cara merawat bagian luar berbeda dari bagian dalam vagina.",
        kategori = KategoriArtikel.RAWAT_DIRI,
        topik = TopikArtikel.HAID,
        target = TargetPembaca.PEREMPUAN,
        ikon = IkonArtikel.TETES,
        warna = WarnaArtikel.JINGGA,
        warnaKepala = WarnaArtikel.JINGGA,
        terkaitId = "keputihan",
        bagian = listOf(
            BagianArtikel(
                "Langkah setiap hari",
                butir = listOf(
                    "Bersihkan bagian luar dengan air, dari depan ke belakang.",
                    "Jangan membilas bagian dalam vagina.",
                    "Jangan memakai sabun wangi atau pembersih kewanitaan.",
                    "Keringkan perlahan, lalu pakai celana dalam katun yang bersih.",
                )
            ),
        ),
        catatan = CATATAN_PANDUAN,
    ),
    // 32
    Artikel(
        id = "panduan-menstruasi",
        judul = "Kebersihan saat menstruasi",
        ringkasan = "Persiapan sederhana bisa membuatmu lebih mudah di rumah maupun di sekolah.",
        kategori = KategoriArtikel.RAWAT_DIRI,
        topik = TopikArtikel.HAID,
        target = TargetPembaca.PEREMPUAN,
        ikon = IkonArtikel.KALENDER,
        warna = WarnaArtikel.JINGGA,
        warnaKepala = WarnaArtikel.JINGGA,
        terkaitId = "menstruasi-pertama",
        bagian = listOf(
            BagianArtikel(
                "Langkah saat haid",
                butir = listOf(
                    "Simpan pembalut cadangan di tas.",
                    "Cuci tangan sebelum dan sesudah mengganti pembalut.",
                    "Ganti sesuai petunjuk produk, atau lebih cepat kalau terasa penuh.",
                    "Bungkus pembalut bekas, lalu buang ke tempat sampah.",
                )
            ),
        ),
        catatan = CATATAN_PANDUAN,
    ),
)
