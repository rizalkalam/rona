package com.example.rona.data.repository.contoh

import com.example.rona.data.model.PilihanKuis
import com.example.rona.data.model.SoalKuis
import com.example.rona.data.model.Sumber

// Pertanyaan, jawaban benar, dan jurnal dari docs/referensi/DESAIN-SISTEM-rona.md bagian 7.
// Penjelasannya diringkas dari artikel di aplikasi. Pilihan yang salah masih sementara.
// Keduanya belum dicocokkan dengan Figma 154–158.
internal val soalKuisContoh: List<SoalKuis> = listOf(
    SoalKuis(
        id = "merawat-vulva",
        pertanyaan = "Apa yang sebaiknya dihindari saat merawat area kewanitaan?",
        pilihan = listOf(
            PilihanKuis("a", "Membersihkan bagian luar dengan air"),
            PilihanKuis("b", "Membilas bagian dalam vagina", benar = true),
            PilihanKuis("c", "Memakai celana dalam katun yang bersih"),
        ),
        penjelasan = "Vagina membersihkan dirinya sendiri, jadi cukup rawat bagian luarnya. Membilas bagian dalam bisa mengganggu keseimbangannya.",
        sumber = Sumber(
            "graziottin-2024",
            "Graziottin A. Womens Health (Lond). 2024;20:17455057231223716",
            "https://doi.org/10.1177/17455057231223716"
        ),
        artikelId = "keputihan"
    ),
    SoalKuis(
        id = "nyeri-buah-zakar",
        pertanyaan = "Buah zakar tiba-tiba nyeri hebat. Apa yang harus dilakukan?",
        pilihan = listOf(
            PilihanKuis("a", "Ke IGD atau telepon 119", benar = true),
            PilihanKuis("b", "Menunggu sampai besok"),
            PilihanKuis("c", "Beristirahat sampai nyerinya hilang"),
        ),
        penjelasan = "Ini bisa jadi torsio testis, yaitu buah zakar terpelintir sehingga aliran darahnya terhenti. Kalau tidak segera ditangani, buah zakar bisa rusak permanen.",
        sumber = Sumber(
            "sharp-2013",
            "Sharp VJ, dkk. Am Fam Physician. 2013;88(12):835–840",
            "https://www.aafp.org/pubs/afp/issues/2013/1215/p835.html"
        ),
        artikelId = "nyeri-buah-zakar"
    ),
    SoalKuis(
        id = "mencegah-isk",
        pertanyaan = "Apa yang membantu mencegah infeksi saluran kemih berulang?",
        pilihan = listOf(
            PilihanKuis("a", "Menahan buang air kecil"),
            PilihanKuis("b", "Memakai celana dalam yang ketat"),
            PilihanKuis("c", "Minum lebih banyak air", benar = true),
        ),
        // Batas pemakaian sumber: penelitian Hooton tidak melibatkan remaja
        penjelasan = "Minum cukup air dan tidak menahan buang air kecil membantu mencegahnya. Penelitian ini melibatkan perempuan dewasa yang sering terkena infeksi dan sedikit minum, bukan remaja.",
        sumber = Sumber(
            "hooton-2018",
            "Hooton TM, dkk. JAMA Intern Med. 2018;178(11):1509–1515",
            "https://doi.org/10.1001/jamainternmed.2018.4204"
        ),
        artikelId = "isk"
    ),
    SoalKuis(
        id = "nyeri-haid",
        pertanyaan = "Nyeri haid seperti apa yang perlu diperiksa?",
        pilihan = listOf(
            PilihanKuis("a", "Kram ringan di hari pertama"),
            PilihanKuis("b", "Nyeri yang makin berat dan lama", benar = true),
            PilihanKuis("c", "Nyeri ringan yang reda setelah dikompres hangat"),
        ),
        penjelasan = "Nyeri sampai sekitar 3 hari biasanya normal. Periksakan kalau nyerinya makin berat atau membuatmu tidak bisa sekolah atau beraktivitas.",
        sumber = Sumber(
            "osayande-2014",
            "Osayande AS, Mehulic S. Am Fam Physician. 2014;89(5):341–346",
            "https://www.aafp.org/pubs/afp/issues/2014/0301/p341.html"
        ),
        artikelId = "nyeri-haid"
    ),
    SoalKuis(
        id = "tes-hiv",
        pertanyaan = "Bagaimana cara tahu pasti seseorang tertular HIV?",
        pilihan = listOf(
            PilihanKuis("a", "Lewat tes HIV", benar = true),
            PilihanKuis("b", "Dari penampilannya"),
            PilihanKuis("c", "Dari gejala yang dirasakan"),
        ),
        penjelasan = "Banyak infeksi tidak bergejala, jadi tes adalah satu-satunya cara tahu pasti. Tes HIV bisa dilakukan di Puskesmas lewat layanan VCT.",
        sumber = Sumber(
            "uspstf-2019",
            "US Preventive Services Task Force. JAMA. 2019",
            "https://doi.org/10.1001/jama.2019.6587"
        ),
        artikelId = "hiv"
    ),
)
