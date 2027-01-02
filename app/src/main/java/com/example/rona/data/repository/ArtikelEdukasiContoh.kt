package com.example.rona.data.repository

import com.example.rona.data.model.Artikel
import com.example.rona.data.model.BagianArtikel
import com.example.rona.data.model.IkonArtikel
import com.example.rona.data.model.KategoriArtikel
import com.example.rona.data.model.Lanjutan
import com.example.rona.data.model.TargetPembaca
import com.example.rona.data.model.TopikArtikel
import com.example.rona.data.model.TujuanLanjutan
import com.example.rona.data.model.WarnaArtikel

private const val CATATAN_PUBERTAS =
    "Kalau ada perubahan yang membuatmu khawatir, kamu bisa bertanya kepada tenaga medis."

private fun kapanKeMedis(vararg butir: String) =
    BagianArtikel("Kapan ke tenaga medis?", butir = butir.toList(), penting = true)

private fun cek(teks: String) = Lanjutan(teks, TujuanLanjutan.CEK_RISIKO)

// Urutannya mengikuti layar Figma 29. Angka di komentar adalah nomor layar.
internal val ArtikelEdukasiContoh = listOf(
    // 35
    Artikel(
        id = "pubertas",
        judul = "Pubertas: apa yang berubah?",
        ringkasan = "Pubertas adalah masa ketika tubuh mulai berkembang. Urutan dan waktunya tidak sama untuk setiap orang.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.PUBERTAS,
        target = TargetPembaca.SEMUA,
        durasiMenit = 4,
        ikon = IkonArtikel.MATAHARI,
        warna = WarnaArtikel.UNGU,
        warnaKepala = WarnaArtikel.UNGU,
        utama = true,
        bagian = listOf(
            BagianArtikel(
                "Perubahan yang umum",
                "Tubuh bisa bertambah tinggi, rambut tumbuh di area baru, dan kulit bisa menjadi lebih berminyak."
            ),
            BagianArtikel(
                "Tubuh berkembang berbeda-beda",
                "Menstruasi, perubahan suara, dan mimpi basah adalah beberapa contoh perubahan yang bisa terjadi, tergantung tubuhmu."
            ),
        ),
        catatan = CATATAN_PUBERTAS,
    ),
    // 34
    Artikel(
        id = "organ-reproduksi",
        judul = "Kenali organ reproduksi",
        ringkasan = "Mengenali nama bagian tubuh bisa membantumu menyampaikan keluhan dengan lebih jelas.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.PUBERTAS,
        target = TargetPembaca.SEMUA,
        durasiMenit = 6,
        ikon = IkonArtikel.BUKU,
        warna = WarnaArtikel.HIJAU,
        pilihan = true,
        bagian = listOf(
            BagianArtikel(
                "Penis dan buah zakar",
                "Penis adalah organ luar. Buah zakar atau testis berada di kantong kulit yang disebut skrotum."
            ),
            BagianArtikel(
                "Vulva, vagina, dan rahim",
                "Vulva adalah bagian luar. Vagina adalah saluran di bagian dalam. Rahim adalah organ tempat kehamilan berkembang."
            ),
        ),
        catatan = CATATAN_PUBERTAS,
    ),
    // 33
    Artikel(
        id = "mimpi-basah",
        judul = "Mimpi basah dan pubertas",
        ringkasan = "Mimpi basah adalah keluarnya air mani saat tidur. Ini bisa terjadi selama pubertas dan tidak perlu membuatmu malu.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.PUBERTAS,
        target = TargetPembaca.LAKI_LAKI,
        durasiMenit = 3,
        ikon = IkonArtikel.MATAHARI,
        warna = WarnaArtikel.UNGU,
        warnaKepala = WarnaArtikel.UNGU,
        pilihan = true,
        bagian = listOf(
            BagianArtikel(
                "Apakah semua orang mengalaminya?",
                "Tidak. Frekuensinya berbeda-beda, dan tidak mengalaminya juga bisa wajar."
            ),
            BagianArtikel(
                "Apa yang bisa kamu lakukan?",
                "Bersihkan diri, ganti pakaian yang lembap, dan tanyakan pada orang dewasa tepercaya jika kamu punya kekhawatiran."
            ),
        ),
        catatan = CATATAN_PUBERTAS,
    ),
    // 10
    Artikel(
        id = "menstruasi-pertama",
        judul = "Menstruasi pertama",
        ringkasan = "Menstruasi adalah bagian dari pubertas. Setiap orang bisa mengalaminya pada usia yang berbeda.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.PUBERTAS,
        target = TargetPembaca.PEREMPUAN,
        durasiMenit = 5,
        ikon = IkonArtikel.TETES,
        warna = WarnaArtikel.JINGGA,
        warnaKepala = WarnaArtikel.JINGGA,
        pilihan = true,
        bacaanRawatDiri = true,
        terkaitId = "panduan-menstruasi",
        bagian = listOf(
            BagianArtikel(
                "Apa yang mungkin kamu rasakan?",
                "Darah haid bisa berwarna merah atau kecokelatan. Kram ringan juga bisa terjadi."
            ),
            BagianArtikel(
                "Bagaimana mempersiapkan diri?",
                "Bawa pembalut cadangan. Kamu bisa mencatat hari pertama haid untuk mengenali pola siklusmu.",
                adaPanduan = true
            ),
        ),
        catatan = "Kalau haid sangat nyeri atau darahnya jauh lebih banyak dari biasanya, bicarakan dengan tenaga medis.",
    ),
    // 143
    Artikel(
        id = "siklus-haid",
        judul = "Siklus haid remaja dan anemia",
        ringkasan = "Di tahun-tahun awal setelah haid pertama, siklus memang sering belum teratur. Tapi ada batas yang perlu kamu tahu.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.HAID,
        target = TargetPembaca.PEREMPUAN,
        durasiMenit = 5,
        ikon = IkonArtikel.KALENDER,
        warna = WarnaArtikel.JINGGA,
        bagian = listOf(
            BagianArtikel(
                "Yang umum pada remaja",
                butir = listOf(
                    "Jarak antar-haid 21–45 hari",
                    "Haid berlangsung 2–7 hari",
                    "Siklus makin teratur seiring waktu",
                )
            ),
            BagianArtikel(
                "Perlu diperiksa jika",
                butir = listOf(
                    "Belum haid sama sekali di usia 15 tahun",
                    "Tidak haid lebih dari 3 bulan (90 hari)",
                    "Haid 8 hari atau lebih, atau sangat banyak",
                    "Siklus masih di luar 21–45 hari setelah 2 tahun",
                )
            ),
            BagianArtikel(
                "Anemia karena haid",
                "Remaja putri berisiko kurang darah karena kehilangan darah setiap bulan. Tandanya pucat, lemas, pusing, dan cepat lelah. Kemenkes menganjurkan remaja putri minum 1 tablet tambah darah setiap minggu."
            ),
            BagianArtikel(
                "Catat siklusmu",
                "Catat hari pertama haid setiap bulan di kalender atau buku. Catatan ini sangat membantu saat kamu berkonsultasi."
            ),
            kapanKeMedis(
                "Salah satu tanda di bagian “Perlu diperiksa jika”",
                "Terlambat haid setelah berhubungan seksual",
            ),
        ),
        sumber = listOf(
            "Itriyeva K. (2022). The normal menstrual cycle. Curr Probl Pediatr Adolesc Health Care. PMID 35527220",
            "ACOG Committee Opinion No. 651 (2015). Menstruation in Girls and Adolescents: Using the Menstrual Cycle as a Vital Sign",
            "NHS. Irregular periods. nhs.uk/conditions/irregular-periods",
            "Kemenkes RI. Tablet tambah darah remaja putri, 1 tablet per minggu (Permenkes No. 88/2014). kemkes.go.id",
        ),
        lanjutan = cek("Cek keluhan siklus haid"),
    ),
    // 142
    Artikel(
        id = "nyeri-haid",
        judul = "Nyeri haid: normal atau perlu diperiksa?",
        ringkasan = "Nyeri sebelum atau saat haid umum dialami. Rasanya bisa kram, tajam, atau pegal, dan bisa menjalar ke punggung dan paha.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.HAID,
        target = TargetPembaca.PEREMPUAN,
        durasiMenit = 4,
        ikon = IkonArtikel.HATI,
        warna = WarnaArtikel.JINGGA,
        bagian = listOf(
            BagianArtikel(
                "Yang biasanya normal",
                "Nyeri yang berlangsung sampai sekitar 3 hari, muncul karena otot rahim mengencang saat haid."
            ),
            BagianArtikel(
                "Cara meredakan",
                butir = listOf(
                    "Kompres hangat atau mandi air hangat",
                    "Pijat lembut perut dan punggung",
                    "Olahraga ringan: jalan kaki, berenang, bersepeda",
                    "Obat pereda nyeri yang dianjurkan tenaga kesehatan",
                )
            ),
            BagianArtikel(
                "Perlu diperiksa jika",
                butir = listOf(
                    "Nyeri makin berat, haid makin banyak, atau tidak teratur",
                    "Nyeri membuatmu tidak bisa sekolah atau beraktivitas",
                    "Nyeri saat berhubungan, buang air kecil, atau buang air besar",
                    "Perdarahan di luar jadwal haid",
                )
            ),
            BagianArtikel(
                "Penyebab lain",
                "Endometriosis, adenomiosis, mioma, dan radang panggul bisa menyebabkan nyeri haid yang berat."
            ),
            kapanKeMedis(
                "Nyeri sangat berat dan obat tidak membantu",
                "Nyeri mendadak, tajam, disertai pusing atau pingsan: ke IGD",
            ),
        ),
        sumber = listOf(
            "NHS. Period pain. nhs.uk/conditions/period-pain",
            "NHS. Pelvic inflammatory disease. nhs.uk/conditions/pelvic-inflammatory-disease-pid",
            "NHS. Ectopic pregnancy. nhs.uk/conditions/ectopic-pregnancy",
        ),
        lanjutan = cek("Cek keluhan nyeri perut bawah"),
    ),
    // 135
    Artikel(
        id = "keputihan",
        judul = "Keputihan normal dan tidak normal",
        ringkasan = "Keputihan adalah cairan alami dari vagina. Fungsinya menjaga vagina tetap bersih dan lembap. Hampir semua perempuan mengalaminya, terutama sejak pubertas.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.HAID,
        target = TargetPembaca.PEREMPUAN,
        durasiMenit = 4,
        ikon = IkonArtikel.TETES,
        warna = WarnaArtikel.HIJAU,
        bacaanRawatDiri = true,
        terkaitId = "panduan-vulva",
        bagian = listOf(
            BagianArtikel(
                "Ciri keputihan normal",
                butir = listOf(
                    "Bening atau putih",
                    "Tidak berbau menyengat",
                    "Bisa kental dan lengket, atau licin dan basah",
                    "Biasanya lebih bening dan basah di pertengahan siklus haid",
                )
            ),
            BagianArtikel(
                "Kenali yang tidak biasa",
                butir = listOf(
                    "Bau amis: sering karena vaginosis bakterialis",
                    "Kental putih seperti susu basi dan gatal: sering karena jamur (kandidiasis)",
                    "Kuning kehijauan atau berbusa: bisa karena trikomoniasis",
                    "Disertai nyeri panggul atau perdarahan: bisa karena klamidia atau gonore",
                )
            ),
            BagianArtikel(
                "Mitos vs fakta",
                "Mitos: keputihan selalu tanda penyakit.\nFakta: keputihan bening atau putih tanpa bau menyengat itu normal. Yang perlu diperhatikan adalah perubahan warna, bau, tekstur, atau gatal."
            ),
            BagianArtikel(
                "Cara merawat",
                "Vagina membersihkan dirinya sendiri, jadi cukup rawat bagian luarnya. Membilas bagian dalam atau memakai sabun wangi bisa mengganggu keseimbangannya.",
                adaPanduan = true
            ),
            kapanKeMedis(
                "Warna, bau, atau tekstur keputihan berubah",
                "Gatal, perih, atau nyeri saat buang air kecil",
                "Perdarahan di luar haid atau setelah berhubungan",
                "Nyeri perut bawah",
            ),
        ),
        sumber = listOf(
            "NHS. Vaginal discharge. nhs.uk/conditions/vaginal-discharge",
            "NHS. Bacterial vaginosis. nhs.uk/conditions/bacterial-vaginosis",
            "NHS. Vaginal thrush. nhs.uk/conditions/vaginal-thrush",
            "NHS. Trichomoniasis. nhs.uk/conditions/trichomoniasis",
        ),
        lanjutan = cek("Cek keluhan keputihan"),
    ),
    // 136
    Artikel(
        id = "isk",
        judul = "Infeksi saluran kemih (ISK)",
        ringkasan = "ISK terjadi saat bakteri masuk ke saluran kencing. Orang sering menyebut gejalanya anyang-anyangan.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.KELUHAN,
        target = TargetPembaca.SEMUA,
        durasiMenit = 4,
        ikon = IkonArtikel.TETES,
        warna = WarnaArtikel.UNGU,
        bagian = listOf(
            BagianArtikel(
                "Gejala yang umum",
                butir = listOf(
                    "Perih atau panas saat buang air kecil",
                    "Sering atau mendesak ingin buang air kecil, termasuk malam hari",
                    "Air kencing keruh, gelap, berbau, atau berdarah",
                    "Nyeri perut bawah",
                )
            ),
            BagianArtikel(
                "Tanda infeksi sudah ke ginjal",
                "Nyeri di punggung bawah tepat di bawah tulang rusuk, demam, atau menggigil bisa berarti infeksi sudah sampai ke ginjal. Ini bisa serius dan perlu diperiksa hari itu juga."
            ),
            BagianArtikel(
                "Laki-laki dan remaja muda",
                "Laki-laki dengan gejala ISK sebaiknya selalu diperiksa dokter. Anak dan remaja usia 15 tahun ke bawah juga sebaiknya segera diperiksa."
            ),
            BagianArtikel(
                "Cara mencegah",
                butir = listOf(
                    "Cebok dari depan ke belakang",
                    "Minum cukup air dan jangan menahan buang air kecil",
                    "Buang air kecil setelah berhubungan seksual",
                    "Pakai celana dalam katun yang tidak ketat",
                )
            ),
            kapanKeMedis(
                "Demam, menggigil, atau nyeri di bawah tulang rusuk",
                "Ada darah di air kencing",
                "Tidak membaik dalam 2 hari",
                "Bingung atau sangat mengantuk: telepon 119",
            ),
        ),
        sumber = listOf(
            "NHS. Urinary tract infections (UTIs). nhs.uk/conditions/urinary-tract-infections-utis",
        ),
        lanjutan = cek("Cek keluhan saat buang air kecil"),
    ),
    // 141
    Artikel(
        id = "balanitis",
        judul = "Merawat penis dan mencegah balanitis",
        ringkasan = "Balanitis adalah peradangan kepala penis. Ini lebih sering terjadi pada yang belum disunat dan bisa dicegah dengan kebiasaan sederhana.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.KELUHAN,
        target = TargetPembaca.LAKI_LAKI,
        durasiMenit = 3,
        ikon = IkonArtikel.PERISAI,
        warna = WarnaArtikel.HIJAU,
        bacaanRawatDiri = true,
        terkaitId = "panduan-penis",
        bagian = listOf(
            BagianArtikel(
                "Tanda balanitis",
                butir = listOf(
                    "Kepala penis bengkak, gatal, perih, dan sering merah",
                    "Cairan kental atau bau tidak sedap dari bawah kulup",
                    "Kulup sulit ditarik ke belakang",
                )
            ),
            BagianArtikel(
                "Penyebab",
                "Kebersihan di bawah kulup, kulup yang terlalu ketat, jamur, iritasi sabun atau sabun cair, dan IMS seperti gonore atau klamidia."
            ),
            BagianArtikel(
                "Cara merawat setiap hari",
                "Air saja sudah cukup, karena sabun bisa mengiritasi kulit. Membersihkan bagian bawah kulup dan mengeringkannya membantu mencegah balanitis. Cuci tangan sebelum buang air kecil juga membantu.",
                adaPanduan = true
            ),
            kapanKeMedis(
                "Bengkak, gatal, perih, atau merah",
                "Tidak membaik setelah dirawat",
            ),
        ),
        sumber = listOf("NHS. Balanitis. nhs.uk/conditions/balanitis"),
        lanjutan = cek("Cek keluhan kepala penis"),
    ),
    // 140
    Artikel(
        id = "nyeri-buah-zakar",
        judul = "Nyeri buah zakar: kapan harus ke IGD?",
        ringkasan = "Nyeri di buah zakar tidak selalu berbahaya, tetapi ada satu kondisi yang harus ditangani dalam hitungan jam: torsio testis.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.KELUHAN,
        target = TargetPembaca.LAKI_LAKI,
        durasiMenit = 4,
        ikon = IkonArtikel.PERINGATAN,
        warna = WarnaArtikel.MERAH,
        bacaanRawatDiri = true,
        bagian = listOf(
            BagianArtikel(
                "Darurat: ke IGD atau telepon 119",
                butir = listOf(
                    "Nyeri buah zakar mendadak dan hebat",
                    "Nyeri disertai mual, muntah, atau nyeri perut",
                    "Nyeri lebih dari 1 jam atau tetap terasa saat berbaring",
                )
            ),
            BagianArtikel(
                "Torsio testis",
                "Buah zakar terpelintir sehingga aliran darahnya terhenti. Kalau tidak segera ditangani, buah zakar bisa rusak permanen."
            ),
            BagianArtikel(
                "Epididimitis",
                "Peradangan saluran di belakang buah zakar. Rasanya nyeri, hangat, dan bengkak. Pada laki-laki muda, penyebab tersering adalah IMS seperti klamidia atau gonore."
            ),
            BagianArtikel(
                "Kenali buah zakarmu",
                "Wajar kalau satu buah zakar lebih besar atau menggantung lebih rendah. Periksa rutin supaya kamu tahu bentuk normalnya, dan periksakan bila ada benjolan, pembengkakan, atau perubahan ukuran."
            ),
            kapanKeMedis(
                "Benjolan atau pembengkakan baru",
                "Satu buah zakar makin besar",
                "Terasa berat, keras, atau pegal yang tidak hilang",
            ),
        ),
        sumber = listOf(
            "NHS. Testicle pain. nhs.uk/conditions/testicle-pain",
            "NHS. Epididymitis. nhs.uk/conditions/epididymitis",
            "NHS. Testicular cancer: symptoms. nhs.uk/conditions/testicular-cancer/symptoms",
            "Healthdirect Australia. Puberty for boys. healthdirect.gov.au",
        ),
        lanjutan = cek("Cek keluhan buah zakar"),
    ),
    // 138
    Artikel(
        id = "luka-kutil",
        judul = "Luka, lepuh, dan kutil di kelamin",
        ringkasan = "Luka atau benjolan di kelamin bisa punya banyak penyebab. Tiga IMS yang sering menimbulkannya adalah sifilis, herpes genital, dan kutil kelamin (HPV).",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.KELUHAN,
        target = TargetPembaca.SEMUA,
        durasiMenit = 5,
        ikon = IkonArtikel.PERISAI,
        warna = WarnaArtikel.JINGGA,
        bagian = listOf(
            BagianArtikel(
                "Sifilis",
                "Biasanya muncul luka kecil yang tidak sakit, sering hanya satu. Luka bisa hilang sendiri, tetapi infeksinya tetap ada. Sifilis bisa diobati dengan antibiotik."
            ),
            BagianArtikel(
                "Herpes genital",
                "Lepuh kecil yang pecah menjadi luka merah dan perih, sering didahului rasa kesemutan atau panas. Belum bisa disembuhkan total, tetapi obat antivirus membantu bila dimulai dalam 5 hari."
            ),
            BagianArtikel(
                "Kutil kelamin (HPV)",
                "Benjolan kecil kasar, sendiri atau bergerombol seperti kembang kol, biasanya tidak sakit. Pengobatannya harus dari dokter. Obat kutil biasa tidak untuk kelamin."
            ),
            BagianArtikel(
                "Vaksin HPV",
                "Kemenkes memberikan imunisasi HPV gratis untuk anak kelas 5 SD. Sejak 2026, anak laki-laki di DKI Jakarta, DI Yogyakarta, dan Bali juga mulai mendapatkannya."
            ),
            kapanKeMedis(
                "Ada luka, lepuh, atau benjolan baru di kelamin atau sekitar anus",
                "Ruam tidak gatal di telapak tangan atau kaki",
            ),
        ),
        sumber = listOf(
            "NHS. Syphilis. nhs.uk/conditions/syphilis",
            "NHS. Genital herpes. nhs.uk/conditions/genital-herpes",
            "NHS. Genital warts. nhs.uk/conditions/genital-warts",
            "Kemenkes RI (29 Okt 2026). Kemenkes Perluas Imunisasi HPV, Cegah Kanker Sejak Dini. kemkes.go.id",
        ),
        lanjutan = cek("Cek keluhan luka atau kutil"),
    ),
    // 137
    Artikel(
        id = "gonore-klamidia",
        judul = "Gonore dan klamidia: sering tanpa gejala",
        ringkasan = "Gonore dan klamidia adalah infeksi menular seksual (IMS) yang disebabkan bakteri. Kabar baiknya, keduanya bisa diobati tuntas.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.KELUHAN,
        target = TargetPembaca.SEMUA,
        durasiMenit = 5,
        ikon = IkonArtikel.PERISAI,
        warna = WarnaArtikel.JINGGA,
        bagian = listOf(
            BagianArtikel(
                "Kenapa sering tidak disadari?",
                "Kebanyakan orang dengan klamidia tidak merasakan gejala apa pun. Gejala gonore biasanya muncul sekitar 2 minggu setelah tertular, tetapi bisa juga tidak muncul sama sekali."
            ),
            BagianArtikel(
                "Gejala pada laki-laki",
                butir = listOf(
                    "Cairan putih, keruh, kuning, atau hijau dari ujung penis",
                    "Perih saat buang air kecil",
                    "Nyeri atau bengkak di buah zakar",
                )
            ),
            BagianArtikel(
                "Gejala pada perempuan",
                butir = listOf(
                    "Keputihan tidak biasa",
                    "Perdarahan setelah berhubungan atau di luar haid",
                    "Perih saat buang air kecil",
                    "Nyeri perut bawah",
                )
            ),
            BagianArtikel(
                "Kalau tidak diobati",
                "Pada perempuan, infeksi bisa naik ke rahim dan saluran telur (radang panggul) dan mengganggu kesuburan. Pada laki-laki, bisa menyebabkan peradangan buah zakar."
            ),
            BagianArtikel(
                "Pengobatan dan pencegahan",
                "Antibiotik dari tenaga medis. Jangan berhubungan seksual sampai pengobatan selesai dan tes ulang bersih. Pasangan juga perlu diperiksa. Kondom mengurangi risiko tertular."
            ),
            kapanKeMedis(
                "Ada cairan tidak biasa, perih saat buang air kecil, atau nyeri buah zakar",
                "Pernah berhubungan seksual tanpa kondom, walau tanpa gejala",
            ),
        ),
        sumber = listOf(
            "NHS. Chlamydia. nhs.uk/conditions/chlamydia",
            "NHS. Gonorrhoea. nhs.uk/conditions/gonorrhoea",
            "NHS. Sexually transmitted infections (STIs). nhs.uk/conditions/sexually-transmitted-infections-stis",
        ),
        lanjutan = cek("Cek risiko IMS"),
    ),
    // 139
    Artikel(
        id = "hiv",
        judul = "HIV tanpa stigma dan obat pencegahan 72 jam",
        ringkasan = "HIV adalah virus yang menyerang sistem kekebalan tubuh. Dengan tes dan pengobatan, orang dengan HIV bisa hidup sehat.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.KELUHAN,
        target = TargetPembaca.SEMUA,
        durasiMenit = 5,
        ikon = IkonArtikel.HATI,
        warna = WarnaArtikel.MERAH,
        bagian = listOf(
            BagianArtikel(
                "Cara HIV menular",
                "Lewat hubungan seksual tanpa kondom dan lewat darah, misalnya berbagi jarum suntik, alat tindik, atau alat tato."
            ),
            BagianArtikel(
                "PPP: pencegahan setelah paparan",
                "Kalau kamu baru saja mengalami paparan berisiko, seperti kondom robek, berbagi jarum, atau kekerasan seksual, ada obat pencegahan HIV (PPP).",
                butir = listOf(
                    "Harus dimulai dalam 72 jam, makin cepat makin baik",
                    "Diminum setiap hari selama 28 hari",
                )
            ),
            BagianArtikel(
                "Tes adalah satu-satunya cara tahu pasti",
                "Banyak infeksi tidak bergejala. Tes HIV bisa dilakukan di Puskesmas lewat layanan VCT. Petugas akan memberi tahu kapan perlu tes ulang."
            ),
            BagianArtikel(
                "Bahasa yang tepat",
                "Gunakan “orang dengan HIV (ODHIV)”, bukan sebutan yang merendahkan. Stigma membuat orang takut tes dan berobat."
            ),
            kapanKeMedis(
                "Paparan berisiko kurang dari 72 jam lalu: ke IGD atau Puskesmas hari ini",
                "Mengalami kekerasan seksual: hubungi SAPA 129",
            ),
        ),
        sumber = listOf(
            "CDC. Post-exposure prophylaxis (PEP). cdc.gov/hiv/prevention/pep.html",
            "NHS. Sexually transmitted infections (STIs). nhs.uk/conditions/sexually-transmitted-infections-stis",
            "KemenPPPA. SAPA 129: telepon 129 atau WhatsApp 08111-129-129",
        ),
        lanjutan = cek("Cek risiko tertular"),
    ),
    // 144
    Artikel(
        id = "kapan-ke-dokter",
        judul = "Kapan harus ke dokter atau IGD?",
        ringkasan = "Sebagian keluhan bisa dipantau dulu, tetapi beberapa tanda tidak boleh ditunda. Simpan daftar ini.",
        kategori = KategoriArtikel.EDUKASI,
        topik = TopikArtikel.BANTUAN,
        target = TargetPembaca.SEMUA,
        durasiMenit = 3,
        ikon = IkonArtikel.PERINGATAN,
        warna = WarnaArtikel.MERAH,
        bagian = listOf(
            BagianArtikel(
                "Ke IGD atau telepon 119 sekarang",
                butir = listOf(
                    "Nyeri buah zakar mendadak dan hebat",
                    "Nyeri perut bawah mendadak dan tajam, pusing, atau hampir pingsan",
                    "Perdarahan sangat banyak dari vagina",
                    "Demam tinggi dengan nyeri perut hebat",
                    "Bingung, sangat mengantuk, atau sulit bicara",
                )
            ),
            BagianArtikel(
                "Dalam 72 jam",
                "Paparan berisiko HIV (kondom robek, berbagi jarum, kekerasan seksual): minta obat pencegahan PPP di IGD atau Puskesmas."
            ),
            BagianArtikel(
                "Kekerasan seksual",
                "Hubungi SAPA 129 lewat telepon 129 atau WhatsApp 08111-129-129."
            ),
            BagianArtikel(
                "Ke Puskesmas dalam 1–3 hari",
                "Cairan tidak biasa dari penis atau vagina, luka atau kutil di kelamin, gejala ISK pada laki-laki, atau tidak haid lebih dari 3 bulan."
            ),
            kapanKeMedis(
                "Kalau ragu, lebih baik periksa. Petugas Puskesmas (layanan PKPR) siap membantu remaja.",
            ),
        ),
        sumber = listOf(
            "Kemenkes RI. Layanan 119: layanan kegawatdaruratan medik, gratis. kemkes.go.id",
            "KemenPPPA. SAPA 129: telepon 129 atau WhatsApp 08111-129-129",
            "NHS. Testicle pain. nhs.uk/conditions/testicle-pain",
            "NHS. Ectopic pregnancy. nhs.uk/conditions/ectopic-pregnancy",
            "CDC. Post-exposure prophylaxis (PEP). cdc.gov/hiv/prevention/pep.html",
            "NHS. Urinary tract infections (UTIs). nhs.uk/conditions/urinary-tract-infections-utis",
        ),
        lanjutan = Lanjutan("Lihat panduan bantuan darurat", TujuanLanjutan.BANTUAN),
    ),
)
