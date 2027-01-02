package com.example.rona.data.repository.contoh

import com.example.rona.data.model.KartuMitos
import com.example.rona.data.model.Sumber

// Pernyataan, jawaban, dan jurnal dari docs/referensi/DESAIN-SISTEM-rona.md bagian 7.
// Penjelasannya diringkas dari artikel di aplikasi, belum dicocokkan dengan Figma 148–152.
internal val kartuMitosContoh: List<KartuMitos> = listOf(
    KartuMitos(
        id = "keputihan",
        pernyataan = "Keputihan selalu tanda penyakit.",
        fakta = false,
        penjelasan = "Keputihan bening atau putih tanpa bau menyengat itu normal. Yang perlu diperhatikan adalah perubahan warna, bau, tekstur, atau gatal.",
        sumber = Sumber(
            "paladine-2018",
            "Paladine HL, Desai UA. Am Fam Physician. 2018;97(5):321–329",
            "https://www.aafp.org/pubs/afp/issues/2018/0301/p321.html"
        ),
        artikelId = "keputihan"
    ),
    KartuMitos(
        id = "vaksin-hpv",
        pernyataan = "Vaksin HPV hanya untuk perempuan.",
        fakta = false,
        penjelasan = "Laki-laki juga bisa mendapatkannya. Sejak 2026, anak laki-laki di DKI Jakarta, DI Yogyakarta, dan Bali mulai mendapat imunisasi HPV gratis.",
        sumber = Sumber(
            "meites-2016",
            "Meites E, dkk. MMWR. 2016;65(49):1405–1408",
            "https://doi.org/10.15585/mmwr.mm6549a5"
        ),
        artikelId = "luka-kutil"
    ),
    KartuMitos(
        id = "siklus-haid",
        pernyataan = "Siklus haid remaja bisa berjarak 21 sampai 45 hari.",
        fakta = true,
        penjelasan = "Di tahun-tahun awal setelah haid pertama, siklus memang sering belum teratur. Siklus makin teratur seiring waktu.",
        sumber = Sumber(
            "itriyeva-2022",
            "Itriyeva K. Curr Probl Pediatr Adolesc Health Care. 2022;52(5):101183",
            "https://pubmed.ncbi.nlm.nih.gov/35527220/"
        ),
        artikelId = "siklus-haid"
    ),
    KartuMitos(
        id = "klamidia",
        pernyataan = "Orang dengan klamidia pasti merasakan gejala.",
        fakta = false,
        penjelasan = "Kebanyakan orang dengan klamidia tidak merasakan gejala apa pun. Kalau pernah berhubungan seksual tanpa kondom, periksakan diri walau tanpa gejala.",
        sumber = Sumber(
            "fortas-2024",
            "Fortas C, dkk. PLOS Glob Public Health. 2024;4(5):e0003226",
            "https://doi.org/10.1371/journal.pgph.0003226"
        ),
        artikelId = "gonore-klamidia"
    ),
    KartuMitos(
        id = "pencegahan-hiv",
        pernyataan = "Obat pencegahan HIV harus dimulai dalam 72 jam setelah paparan.",
        fakta = true,
        penjelasan = "Makin cepat dimulai makin baik. Kalau baru mengalami paparan berisiko, datang ke IGD atau Puskesmas hari ini.",
        sumber = Sumber(
            "tanner-2025",
            "Tanner MR, dkk. MMWR Recomm Rep. 2025;74(1):1–56",
            "https://doi.org/10.15585/mmwr.rr7401a1"
        ),
        artikelId = "hiv"
    ),
)
