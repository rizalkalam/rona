package com.example.rona.data.repository.contoh

import com.example.rona.data.model.Kondisi
import com.example.rona.data.model.TingkatRisiko.DARURAT
import com.example.rona.data.model.TingkatRisiko.RENDAH
import com.example.rona.data.model.TingkatRisiko.SEDANG
import com.example.rona.data.model.TingkatRisiko.TINGGI
import com.example.rona.data.model.TombolHasil
import com.example.rona.data.model.TujuanTombol

private fun layanan(teks: String) = TombolHasil(teks, TujuanTombol.LAYANAN)
private fun baca(judul: String) = TombolHasil("Baca: $judul", TujuanTombol.ARTIKEL)
private val beranda = TombolHasil("Kembali ke beranda", TujuanTombol.BERANDA)
private val panduanHaid = TombolHasil("Lihat panduan saat haid", TujuanTombol.RAWAT_DIRI)
private val telepon119 = TombolHasil("Telepon 119", TujuanTombol.TELEPON_119)
private val cariIgd = layanan("Cari IGD terdekat")
private val cariPuskesmas = layanan("Cari Puskesmas terdekat")
private val cariLayanan = layanan("Cari layanan kesehatan")
private val cariTesIms = layanan("Cari layanan tes IMS")

/** Figma layar 46–134. Isinya belum disahkan dokter atau bidan. */
internal val kondisiContoh: List<Kondisi> = listOf(
    Kondisi(
        id = "darurat_umum",
        judul = "Kondisimu perlu diperiksa dokter sekarang",
        tingkat = DARURAT,
        penjelasan = "Merasa sangat lemas, bingung, atau sulit tetap terjaga bersama keluhan infeksi bisa berarti infeksi sudah menyebar.",
        langkah = listOf(
            "Beri tahu orang dewasa di dekatmu. Minta mereka menemanimu. Jangan pergi sendiri.",
            "Telepon 119 atau ke IGD terdekat. Layanan 119 gratis dari telepon seluler maupun telepon rumah.",
            "Bawa ringkasan keluhan. Tunjukkan ke petugas kalau kamu sulit menjelaskan."
        ),
        tombolUtama = telepon119, tombolKedua = cariIgd,
        sumber = "NHS. Urinary tract infections (UTIs); Kemenkes RI. Layanan 119: layanan kegawatdaruratan medik, gratis."
    ),
    Kondisi(
        id = "torsio_testis",
        judul = "Kemungkinan buah zakar terpelintir (torsio testis)",
        tingkat = DARURAT,
        penjelasan = "Nyeri buah zakar yang mendadak dan hebat perlu ditangani di rumah sakit sekarang. Kalau terlambat, buah zakar bisa rusak permanen.",
        langkah = listOf(
            "Beri tahu orang dewasa sekarang. Jangan menunggu nyerinya hilang sendiri dan jangan malu.",
            "Pergi ke IGD atau telepon 119. Jangan menyetir sendiri. Bawa obat yang sedang kamu minum.",
            "Sebutkan keluhanmu dengan jelas. “Nyeri buah zakar mendadak sejak jam …”"
        ),
        tombolUtama = telepon119, tombolKedua = cariIgd,
        sumber = "NHS. Testicle pain; NHS. Epididymitis; Kemenkes RI. Layanan 119: layanan kegawatdaruratan medik, gratis."
    ),
    Kondisi(
        id = "darurat_nyeri_perut",
        judul = "Nyeri perut bawahmu perlu ditangani sekarang",
        tingkat = DARURAT,
        penjelasan = "Nyeri mendadak yang tajam dan hebat, pusing hampir pingsan, atau perdarahan banyak bisa menandakan kondisi yang butuh operasi segera.",
        langkah = listOf(
            "Beri tahu orang dewasa di dekatmu. Berbaringlah dan minta mereka menemanimu.",
            "Telepon 119 atau ke IGD terdekat. Jangan menyetir atau pergi sendiri.",
            "Sebutkan tanggal haid terakhirmu. Ini membantu dokter menilai kondisimu, termasuk kemungkinan hamil di luar rahim."
        ),
        tombolUtama = telepon119, tombolKedua = cariIgd,
        sumber = "NHS. Ectopic pregnancy; NHS. Pelvic inflammatory disease; Kemenkes RI. Layanan 119: layanan kegawatdaruratan medik, gratis."
    ),
    Kondisi(
        id = "kekerasan_seksual",
        judul = "Kamu tidak sendiri. Cari bantuan sekarang",
        tingkat = DARURAT,
        penjelasan = "Apa yang terjadi bukan salahmu. Ada layanan yang bisa mendampingimu secara aman dan rahasia.",
        langkah = listOf(
            "Pergi ke tempat yang aman. Kalau bisa, hubungi orang dewasa yang kamu percaya.",
            "Hubungi SAPA 129. Telepon 129 atau WhatsApp 08111-129-129. Layanan ini untuk perempuan dan anak korban kekerasan.",
            "Ke IGD dalam 72 jam. Untuk pemeriksaan dan obat pencegahan HIV (PPP). Simpan pakaian dan barang yang bisa menjadi bukti."
        ),
        tombolUtama = TombolHasil("Telepon SAPA 129", TujuanTombol.TELEPON_SAPA),
        tombolKedua = cariIgd,
        sumber = "KemenPPPA. SAPA 129: telepon 129 atau WhatsApp 08111-129-129; CDC. Post-exposure prophylaxis (PEP)."
    ),
    Kondisi(
        id = "ppp_hiv",
        judul = "Segera minta obat pencegahan HIV (PPP)",
        tingkat = DARURAT,
        penjelasan = "Kamu mengalami paparan berisiko kurang dari 72 jam lalu. Obat PPP bisa mencegah HIV, tetapi harus dimulai dalam 72 jam. Makin cepat makin baik.",
        langkah = listOf(
            "Pergi ke IGD atau Puskesmas hari ini. Katakan: “Saya butuh PPP (profilaksis pasca-pajanan) HIV.”",
            "Ajak orang dewasa tepercaya. Kalau sulit, kamu tetap boleh datang sendiri.",
            "Minum obat sampai tuntas. Kalau diresepkan, PPP diminum setiap hari selama 28 hari."
        ),
        tombolUtama = cariIgd, tombolKedua = telepon119,
        sumber = "CDC. Post-exposure prophylaxis (PEP); Kemenkes RI. Layanan 119: layanan kegawatdaruratan medik, gratis."
    ),
    Kondisi(
        id = "isk_laki",
        judul = "Kemungkinan infeksi saluran kemih (ISK)",
        tingkat = TINGGI,
        penjelasan = "Jawabanmu cocok dengan tanda infeksi di saluran kencing. Pada laki-laki, ISK lebih jarang terjadi, jadi perlu diperiksa dokter.",
        langkah = listOf(
            "Periksa ke Puskesmas atau dokter dalam 1–3 hari",
            "Minum cukup air sampai air kencing jernih",
            "Jangan menahan buang air kecil",
            "Jangan minum antibiotik sisa atau milik orang lain"
        ),
        tandaIgd = listOf(
            "Demam, menggigil, atau nyeri di bawah tulang rusuk",
            "Bingung, sangat mengantuk, atau sulit bicara",
            "Keluhan cepat memburuk"
        ),
        tombolUtama = cariPuskesmas, tombolKedua = baca("Infeksi saluran kemih"),
        sumber = "NHS. Urinary tract infections (UTIs)."
    ),
    Kondisi(
        id = "isk_perempuan",
        judul = "Kemungkinan infeksi saluran kemih (ISK)",
        tingkat = SEDANG,
        penjelasan = "Perih saat buang air kecil, sering ingin buang air kecil, dan air kencing keruh adalah tanda khas ISK.",
        langkah = listOf(
            "Istirahat dan minum cukup air sampai air kencing jernih",
            "Kurangi minuman manis, kopi, dan jus buah",
            "Cebok dari depan ke belakang, jangan menahan buang air kecil",
            "Periksa ke Puskesmas kalau tidak membaik dalam 2 hari"
        ),
        tandaIgd = listOf(
            "Demam, menggigil, atau nyeri di bawah tulang rusuk",
            "Ada darah di air kencing",
            "Bingung atau sangat mengantuk: telepon 119"
        ),
        tombolUtama = cariLayanan, tombolKedua = baca("Infeksi saluran kemih"),
        sumber = "NHS. Urinary tract infections (UTIs)."
    ),
    Kondisi(
        id = "infeksi_ginjal",
        judul = "Kemungkinan infeksi ginjal",
        tingkat = TINGGI,
        penjelasan = "Ada tanda bahwa infeksi saluran kemih mungkin sudah naik ke ginjal. Ini bisa serius, jadi periksakan hari ini juga.",
        langkah = listOf(
            "Periksa ke Puskesmas, dokter, atau IGD hari ini",
            "Minta orang dewasa tepercaya menemanimu",
            "Minum cukup air sambil menunggu diperiksa"
        ),
        tandaIgd = listOf(
            "Bingung, sangat mengantuk, atau sulit bicara: telepon 119, jangan pergi sendiri"
        ),
        tombolUtama = layanan("Cari layanan yang buka hari ini"),
        tombolKedua = TombolHasil("Panduan bantuan darurat", TujuanTombol.BANTUAN),
        sumber = "NHS. Urinary tract infections (UTIs); Kemenkes RI. Layanan 119: layanan kegawatdaruratan medik, gratis."
    ),
    Kondisi(
        id = "ims_bakteri_laki",
        judul = "Kemungkinan IMS bakteri (gonore atau klamidia)",
        tingkat = TINGGI,
        penjelasan = "Cairan dari penis dan perih saat buang air kecil, setelah pernah berhubungan seksual, sering disebabkan gonore atau klamidia.",
        langkah = listOf(
            "Periksa ke Puskesmas (layanan remaja PKPR atau klinik IMS) dalam 1–3 hari",
            "Jangan berhubungan seksual sampai pengobatan selesai dan tes ulang bersih",
            "Pasangan juga perlu diperiksa",
            "Jangan minum antibiotik tanpa resep"
        ),
        tandaIgd = listOf("Nyeri buah zakar yang mendadak dan hebat: buka bantuan darurat"),
        tombolUtama = cariTesIms, tombolKedua = baca("Gonore dan klamidia"),
        sumber = "NHS. Gonorrhoea; NHS. Chlamydia."
    ),
    Kondisi(
        id = "cairan_normal",
        judul = "Kemungkinan normal: cairan saat terangsang atau mimpi basah",
        tingkat = RENDAH,
        penjelasan = "Cairan bening saat terangsang dan air mani saat mimpi basah adalah bagian wajar dari pubertas, bukan tanda penyakit.",
        langkah = listOf(
            "Ganti dan cuci celana dalam setelah mimpi basah",
            "Cuci penis setiap hari dengan air bersih",
            "Pakai celana dalam katun yang tidak terlalu ketat"
        ),
        tandaIgd = listOf(
            "Cairan berubah keruh, kuning, atau hijau",
            "Perih saat buang air kecil",
            "Nyeri atau bengkak di buah zakar"
        ),
        tombolUtama = baca("Mimpi basah dan pubertas"), tombolKedua = beranda,
        sumber = "KidsHealth (Nemours). Wet dreams; Healthdirect Australia. Puberty for boys."
    ),
    Kondisi(
        id = "epididimitis",
        judul = "Kemungkinan peradangan di belakang buah zakar (epididimitis)",
        tingkat = TINGGI,
        penjelasan = "Buah zakar yang pegal, hangat, dan bengkak, dengan keluhan yang datang perlahan, sering disebabkan peradangan epididimis.",
        langkah = listOf(
            "Periksa ke Puskesmas atau dokter secepatnya, hari ini atau besok",
            "Jangan berhubungan seksual sampai diperiksa",
            "Ceritakan juga kalau ada cairan dari penis"
        ),
        tandaIgd = listOf(
            "Nyeri berubah menjadi mendadak dan tak tertahankan",
            "Nyeri perut, mual, atau muntah"
        ),
        tombolUtama = cariPuskesmas, tombolKedua = baca("Nyeri buah zakar"),
        sumber = "NHS. Epididymitis; NHS. Testicle pain."
    ),
    Kondisi(
        id = "benjolan_testis",
        judul = "Benjolan atau perubahan di buah zakar perlu diperiksa",
        tingkat = TINGGI,
        penjelasan = "Banyak benjolan di buah zakar tidak berbahaya, tetapi hanya pemeriksaan dokter yang bisa memastikannya.",
        langkah = listOf(
            "Buat janji ke Puskesmas atau dokter dalam beberapa hari ke depan",
            "Jangan menunda karena malu, petugas sudah terbiasa memeriksa",
            "Biasakan periksa buah zakar sendiri supaya tahu bentuk normalnya"
        ),
        tandaIgd = listOf("Nyeri mendadak dan hebat", "Nyeri disertai mual atau muntah"),
        tombolUtama = cariLayanan, tombolKedua = baca("Periksa buah zakar sendiri"),
        sumber = "NHS. Testicular cancer: symptoms; NHS. Testicle pain; Healthdirect Australia. Puberty for boys."
    ),
    Kondisi(
        id = "balanitis",
        judul = "Kemungkinan radang kepala penis (balanitis)",
        tingkat = SEDANG,
        penjelasan = "Kepala penis yang merah, bengkak, dan gatal, terutama di bawah kulup, sering disebabkan balanitis.",
        langkah = listOf(
            "Cuci penis setiap hari dengan air saja, tanpa sabun atau sabun cair",
            "Tarik kulup perlahan saat mencuci (jangan dipaksa), lalu keringkan dengan lembut",
            "Cuci tangan sebelum buang air kecil atau menyentuh penis",
            "Periksakan ke Puskesmas agar penyebabnya diketahui"
        ),
        tandaIgd = listOf(
            "Tidak membaik dalam 3 hari",
            "Keluar cairan dari lubang penis atau perih saat buang air kecil",
            "Kulup tidak bisa ditarik kembali dan kepala penis makin bengkak"
        ),
        tombolUtama = cariLayanan, tombolKedua = baca("Merawat penis"),
        sumber = "NHS. Balanitis."
    ),
    Kondisi(
        id = "keputihan_normal",
        judul = "Kemungkinan keputihan normal",
        tingkat = RENDAH,
        penjelasan = "Keputihan bening atau putih, tanpa bau menyengat dan tanpa gatal, adalah cara alami vagina menjaga kebersihannya.",
        langkah = listOf(
            "Cebok dari depan ke belakang dengan air bersih",
            "Pakai celana dalam katun dan ganti minimal 2 kali sehari",
            "Jangan memakai sabun pembersih kewanitaan, pewangi, atau semprotan ke dalam vagina"
        ),
        tandaIgd = listOf(
            "Warna, bau, atau tekstur berubah",
            "Gatal, perih, atau nyeri saat buang air kecil",
            "Perdarahan di luar haid atau nyeri perut bawah"
        ),
        tombolUtama = baca("Keputihan normal dan tidak normal"), tombolKedua = beranda,
        sumber = "NHS. Vaginal discharge; NHS. Bacterial vaginosis."
    ),
    Kondisi(
        id = "kandidiasis",
        judul = "Kemungkinan infeksi jamur vagina (kandidiasis)",
        tingkat = SEDANG,
        penjelasan = "Keputihan kental putih seperti susu basi yang disertai gatal di vulva paling sering disebabkan jamur.",
        langkah = listOf(
            "Cuci vulva dengan air saja, lalu keringkan dengan baik",
            "Pakai celana dalam katun, hindari celana yang ketat",
            "Jangan memakai sabun, sabun cair, atau semprotan di vagina",
            "Cek ulang keluhanmu setelah 5 hari"
        ),
        tandaIgd = listOf(
            "Ini pertama kalinya kamu mengalaminya",
            "Kambuh lebih dari 4 kali dalam setahun",
            "Tidak membaik atau muncul demam dan nyeri perut"
        ),
        tombolUtama = cariLayanan, tombolKedua = baca("Keputihan normal dan tidak normal"),
        sumber = "NHS. Vaginal thrush; NHS. Vaginal discharge."
    ),
    Kondisi(
        id = "vaginosis",
        judul = "Kemungkinan vaginosis bakterialis",
        tingkat = TINGGI,
        penjelasan = "Keputihan encer abu-abu keputihan dengan bau amis, terutama setelah berhubungan seks, adalah tanda khas vaginosis bakterialis.",
        langkah = listOf(
            "Periksa ke Puskesmas atau dokter dalam 1–3 hari",
            "Jangan membilas bagian dalam vagina (douching)",
            "Hindari sabun wangi dan pembersih kewanitaan"
        ),
        tandaIgd = listOf("Demam atau nyeri perut bawah", "Perdarahan di luar haid"),
        tombolUtama = cariPuskesmas, tombolKedua = baca("Keputihan normal dan tidak normal"),
        sumber = "NHS. Bacterial vaginosis; NHS. Vaginal discharge."
    ),
    Kondisi(
        id = "trikomoniasis",
        judul = "Kemungkinan trikomoniasis",
        tingkat = TINGGI,
        penjelasan = "Keputihan kuning kehijauan yang berbusa atau berbau, disertai gatal atau perih, cocok dengan tanda trikomoniasis.",
        langkah = listOf(
            "Periksa ke Puskesmas atau klinik IMS dalam 1–3 hari",
            "Jangan berhubungan seksual sampai 1 minggu setelah kamu dan pasangan selesai berobat",
            "Habiskan obat sesuai petunjuk"
        ),
        tandaIgd = listOf("Demam atau nyeri perut bawah yang hebat"),
        tombolUtama = cariTesIms, tombolKedua = baca("Gonore dan klamidia"),
        sumber = "NHS. Trichomoniasis; NHS. Vaginal discharge."
    ),
    Kondisi(
        id = "ims_bakteri_perempuan",
        judul = "Kemungkinan IMS bakteri (klamidia atau gonore)",
        tingkat = TINGGI,
        penjelasan = "Keputihan tidak biasa dengan perdarahan di luar haid, perdarahan setelah berhubungan, atau nyeri perut bawah bisa disebabkan klamidia atau gonore.",
        langkah = listOf(
            "Periksa ke Puskesmas (PKPR) atau klinik IMS dalam 1–3 hari",
            "Jangan berhubungan seksual sampai pengobatan selesai dan tes ulang bersih",
            "Pasangan juga perlu diperiksa"
        ),
        tandaIgd = listOf(
            "Demam tinggi dengan nyeri perut bawah hebat",
            "Pusing atau hampir pingsan"
        ),
        tombolUtama = cariTesIms, tombolKedua = baca("Gonore dan klamidia"),
        sumber = "NHS. Chlamydia; NHS. Gonorrhoea; NHS. Vaginal discharge."
    ),
    Kondisi(
        id = "radang_panggul",
        judul = "Kemungkinan radang panggul (PID)",
        tingkat = TINGGI,
        penjelasan = "Nyeri perut bawah bersama demam, keputihan tidak biasa, atau nyeri saat berhubungan bisa menandakan infeksi di rahim, saluran telur, atau indung telur.",
        langkah = listOf(
            "Periksa ke Puskesmas atau dokter hari ini atau besok",
            "Jangan berhubungan seksual sampai diperiksa",
            "Catat kapan nyeri mulai dan kapan haid terakhirmu"
        ),
        tandaIgd = listOf(
            "Nyeri makin hebat atau sakit saat disentuh",
            "Demam tinggi, menggigil, mual, atau pusing",
            "Nyeri perut bawah disertai perdarahan banyak"
        ),
        tombolUtama = cariPuskesmas, tombolKedua = baca("Nyeri haid"),
        sumber = "NHS. Pelvic inflammatory disease; NHS. Chlamydia."
    ),
    Kondisi(
        id = "nyeri_haid_biasa",
        judul = "Kemungkinan nyeri haid biasa",
        tingkat = RENDAH,
        penjelasan = "Kram perut bawah sebelum atau saat haid yang reda dalam sekitar 3 hari umum dialami dan sering normal.",
        langkah = listOf(
            "Kompres hangat di perut atau mandi air hangat",
            "Pijat lembut perut dan punggung bawah",
            "Olahraga ringan seperti jalan kaki atau bersepeda",
            "Catat siklus haid di kalender atau buku"
        ),
        tandaIgd = listOf(
            "Nyeri makin berat, haid makin banyak, atau tidak teratur",
            "Nyeri membuatmu tidak bisa beraktivitas",
            "Perdarahan di luar jadwal haid"
        ),
        tombolUtama = panduanHaid, tombolKedua = baca("Nyeri haid"),
        sumber = "NHS. Period pain."
    ),
    Kondisi(
        id = "nyeri_haid_berat",
        judul = "Nyeri haid berat perlu diperiksa",
        tingkat = TINGGI,
        penjelasan = "Nyeri haid yang membuatmu tidak bisa sekolah atau tidak mempan obat pereda nyeri biasa bukan hal yang harus ditahan.",
        langkah = listOf(
            "Buat janji ke Puskesmas atau dokter dalam 1–3 hari",
            "Bawa catatan tanggal haid dan seberapa berat nyerinya",
            "Sementara itu, kompres hangat dan istirahat"
        ),
        tandaIgd = listOf(
            "Nyeri jauh lebih berat dari biasanya dan obat tidak membantu",
            "Nyeri mendadak, tajam, atau disertai pusing"
        ),
        tombolUtama = cariLayanan, tombolKedua = baca("Nyeri haid"),
        sumber = "NHS. Period pain."
    ),
    Kondisi(
        id = "siklus_menyesuaikan",
        judul = "Siklusmu kemungkinan masih menyesuaikan",
        tingkat = RENDAH,
        penjelasan = "Di 1–2 tahun pertama setelah haid pertama, siklus yang belum teratur itu umum terjadi.",
        langkah = listOf(
            "Catat hari pertama haid setiap bulan",
            "Makan bergizi seimbang dan tidur cukup",
            "Minum tablet tambah darah 1 kali seminggu sesuai program sekolah"
        ),
        tandaIgd = listOf(
            "Tidak haid lebih dari 3 bulan",
            "Haid 8 hari atau lebih, atau sangat banyak",
            "Siklus masih di luar 21–45 hari setelah 2 tahun"
        ),
        tombolUtama = panduanHaid, tombolKedua = baca("Siklus haid remaja"),
        sumber = "Itriyeva K. (2022); ACOG Committee Opinion No. 651 (2015); Kemenkes RI. Tablet tambah darah remaja putri."
    ),
    Kondisi(
        id = "gangguan_siklus",
        judul = "Kemungkinan gangguan siklus haid",
        tingkat = SEDANG,
        penjelasan = "Siklus yang sering di luar 21–45 hari, terutama bersama jerawat berat, rambut berlebih, atau berat badan naik, bisa berhubungan dengan gangguan hormon.",
        langkah = listOf(
            "Catat tanggal haid selama 3 bulan",
            "Jadwalkan pemeriksaan ke Puskesmas dan bawa catatanmu",
            "Jaga pola makan, tidur, dan olahraga"
        ),
        tandaIgd = listOf(
            "Tidak haid lebih dari 3 bulan",
            "Haid lebih dari 7 hari atau perdarahan di luar haid"
        ),
        tombolUtama = cariLayanan, tombolKedua = baca("Siklus haid remaja"),
        sumber = "NHS. Irregular periods; Itriyeva K. (2022)."
    ),
    Kondisi(
        id = "amenore",
        judul = "Tidak haid lebih dari 3 bulan perlu diperiksa",
        tingkat = TINGGI,
        penjelasan = "Tidak haid selama 90 hari atau lebih, atau belum haid sama sekali di usia 15 tahun, perlu dicari penyebabnya oleh tenaga medis.",
        langkah = listOf(
            "Buat janji ke Puskesmas atau dokter dalam beberapa hari",
            "Bawa catatan haid terakhirmu",
            "Ceritakan perubahan berat badan, pola makan, atau olahraga"
        ),
        tandaIgd = listOf("Nyeri perut bawah hebat", "Perdarahan sangat banyak"),
        tombolUtama = cariLayanan, tombolKedua = baca("Siklus haid remaja"),
        sumber = "Itriyeva K. (2022); ACOG Committee Opinion No. 651 (2015)."
    ),
    Kondisi(
        id = "haid_banyak",
        judul = "Haid yang lama atau sangat banyak perlu diperiksa",
        tingkat = TINGGI,
        penjelasan = "Haid 8 hari atau lebih, atau darah yang jauh lebih banyak dari biasanya, perlu dicek, apalagi kalau kamu sering lemas atau pusing.",
        langkah = listOf(
            "Periksa ke Puskesmas dalam 1–3 hari",
            "Catat berapa hari haid dan seberapa sering ganti pembalut",
            "Makan makanan kaya zat besi seperti hati, daging, ikan, dan sayuran hijau"
        ),
        tandaIgd = listOf(
            "Pusing sampai hampir pingsan",
            "Pembalut penuh dalam waktu sangat singkat"
        ),
        tombolUtama = cariPuskesmas, tombolKedua = baca("Siklus haid remaja"),
        sumber = "Itriyeva K. (2022); NHS. Irregular periods."
    ),
    Kondisi(
        id = "anemia",
        judul = "Kemungkinan kurang darah (anemia)",
        tingkat = SEDANG,
        penjelasan = "Sering pucat, lemas, pusing, atau cepat lelah bisa menjadi tanda anemia, yang sering dialami remaja putri karena haid.",
        langkah = listOf(
            "Minum tablet tambah darah 1 kali seminggu sesuai program Kemenkes",
            "Makan sumber zat besi: hati, daging, ikan, telur, dan sayuran hijau",
            "Cek kadar Hb di Puskesmas kalau keluhan berlanjut"
        ),
        tandaIgd = listOf(
            "Pusing berat atau hampir pingsan",
            "Sesak napas atau jantung berdebar"
        ),
        tombolUtama = cariLayanan, tombolKedua = baca("Siklus haid remaja"),
        sumber = "Kemenkes RI. Tablet tambah darah remaja putri."
    ),
    Kondisi(
        id = "kemungkinan_hamil",
        judul = "Kemungkinan hamil: lakukan tes dan periksakan diri",
        tingkat = TINGGI,
        penjelasan = "Terlambat haid setelah berhubungan seksual bisa menjadi tanda awal kehamilan. Tes dan pemeriksaan membantumu tahu pasti.",
        langkah = listOf(
            "Lakukan tes kehamilan atau periksa ke Puskesmas (layanan PKPR atau KIA)",
            "Ajak orang dewasa tepercaya untuk menemanimu",
            "Kamu berhak mendapat layanan tanpa dihakimi"
        ),
        tandaIgd = listOf(
            "Nyeri perut bawah di satu sisi, terutama yang mendadak dan hebat",
            "Perdarahan dari vagina, pusing, atau sangat pucat"
        ),
        tombolUtama = cariPuskesmas,
        tombolKedua = TombolHasil("Hubungi SAPA 129", TujuanTombol.TELEPON_SAPA),
        sumber = "NHS. Irregular periods; NHS. Ectopic pregnancy; KemenPPPA. SAPA 129: telepon 129 atau WhatsApp 08111-129-129."
    ),
    Kondisi(
        id = "sifilis",
        judul = "Kemungkinan sifilis",
        tingkat = TINGGI,
        penjelasan = "Luka kecil di kelamin atau anus yang tidak terasa sakit adalah tanda awal yang khas pada sifilis.",
        langkah = listOf(
            "Periksa ke Puskesmas atau klinik IMS dalam 1–3 hari",
            "Jangan berhubungan seksual sampai 2 minggu setelah kamu dan pasangan selesai berobat",
            "Pasangan juga perlu dites"
        ),
        tandaIgd = listOf("Luka makin banyak atau disertai demam"),
        tombolUtama = cariTesIms, tombolKedua = baca("Luka dan kutil di kelamin"),
        sumber = "NHS. Syphilis."
    ),
    Kondisi(
        id = "herpes",
        judul = "Kemungkinan herpes genital",
        tingkat = TINGGI,
        penjelasan = "Lepuh kecil yang pecah menjadi luka merah dan perih, didahului rasa kesemutan atau panas, cocok dengan herpes genital.",
        langkah = listOf(
            "Periksa ke Puskesmas atau klinik IMS secepatnya, idealnya dalam 5 hari",
            "Jaga area tetap bersih dan kering, pakai pakaian longgar",
            "Kompres dengan es yang dibungkus kain untuk meredakan nyeri",
            "Jangan berhubungan seksual sampai luka sembuh"
        ),
        tandaIgd = listOf(
            "Tidak bisa buang air kecil karena sangat nyeri",
            "Demam tinggi dan sangat lemas"
        ),
        tombolUtama = cariTesIms, tombolKedua = baca("Luka dan kutil di kelamin"),
        sumber = "NHS. Genital herpes."
    ),
    Kondisi(
        id = "kutil_kelamin",
        judul = "Kemungkinan kutil kelamin (HPV)",
        tingkat = TINGGI,
        penjelasan = "Benjolan kecil berpermukaan kasar, sendiri atau bergerombol seperti kembang kol, adalah tanda khas kutil kelamin.",
        langkah = listOf(
            "Periksa ke Puskesmas atau klinik IMS untuk memastikan",
            "Jangan mencabut atau mengobati sendiri",
            "Kondom mengurangi risiko penularan",
            "Vaksin HPV melindungi dari kutil kelamin dan beberapa kanker"
        ),
        tandaIgd = listOf("Benjolan berdarah atau sangat nyeri"),
        tombolUtama = cariTesIms, tombolKedua = baca("Luka dan kutil di kelamin"),
        sumber = "NHS. Genital warts; Kemenkes RI (29 Okt 2026). Kemenkes Perluas Imunisasi HPV, Cegah Kanker Sejak Dini."
    ),
    Kondisi(
        id = "perlu_tes_ims",
        judul = "Kamu perlu tes HIV dan IMS",
        tingkat = TINGGI,
        penjelasan = "Paparan berisiko terjadi lebih dari 72 jam lalu, jadi PPP sudah tidak bisa dimulai. Tes adalah satu-satunya cara untuk tahu pasti.",
        langkah = listOf(
            "Tes di Puskesmas (layanan VCT atau klinik IMS)",
            "Tanyakan kapan perlu tes ulang",
            "Pakai kondom sampai hasil tes keluar",
            "Ajak pasangan untuk ikut tes"
        ),
        tandaIgd = listOf("Muncul cairan tidak biasa, luka, atau perih saat buang air kecil"),
        tombolUtama = layanan("Cari layanan tes HIV dan IMS"),
        tombolKedua = baca("HIV tanpa stigma"),
        sumber = "NHS. Sexually transmitted infections (STIs); CDC. Post-exposure prophylaxis (PEP)."
    ),
    Kondisi(
        id = "risiko_rendah",
        judul = "Dari jawabanmu, risiko tertular rendah",
        tingkat = RENDAH,
        penjelasan = "Kamu tidak melaporkan paparan berisiko. Rasa khawatir itu wajar, dan mengenal cara pencegahan bisa membantu.",
        langkah = listOf(
            "Pelajari cara penularan dan pencegahannya",
            "Jangan berbagi jarum, alat tindik, atau alat tato",
            "Tes kalau suatu saat kamu khawatir setelah paparan"
        ),
        tandaIgd = listOf("Muncul cairan tidak biasa, luka, atau perih saat buang air kecil"),
        tombolUtama = baca("HIV tanpa stigma"), tombolKedua = beranda,
        sumber = "NHS. Sexually transmitted infections (STIs); CDC. Post-exposure prophylaxis (PEP)."
    ),
)
