package com.example.rona.data.repository.contoh

import com.example.rona.data.model.GejalaUtama
import com.example.rona.data.model.Jalur
import com.example.rona.data.model.Pertanyaan
import com.example.rona.data.model.UntukSiapa

private val lakiLaki = setOf(UntukSiapa.LAKI_LAKI)
private val perempuan = setOf(UntukSiapa.PEREMPUAN)
private val semua = UntukSiapa.entries.toSet()

/** Figma layar 12 dan 13. */
internal val jalurContoh = listOf(
    Jalur(
        "L1", "Nyeri atau perih saat buang air kecil",
        "Anyang-anyangan, sering ingin pipis, atau air kencing keruh.",
        "Nyeri saat BAK", lakiLaki,
        GejalaUtama(Gejala.NYERI_BAK, "Keluhan utama: perih saat buang air kecil")
    ),
    Jalur(
        "L2", "Cairan keluar dari penis",
        "Cairan putih, kuning, atau hijau yang keluar tanpa terangsang.",
        "Cairan dari penis", lakiLaki
    ),
    Jalur(
        "L3", "Nyeri, bengkak, atau benjolan di buah zakar",
        "Termasuk nyeri yang datang tiba-tiba.",
        "Buah zakar", lakiLaki
    ),
    Jalur(
        "L4", "Kemerahan atau gatal di kepala penis",
        "Kepala penis merah, bengkak, gatal, atau berbau.",
        "Kepala penis", lakiLaki
    ),
    Jalur(
        "P1", "Keputihan tidak biasa atau gatal di vulva",
        "Warna, bau, atau tekstur keputihan berubah, atau vulva terasa gatal.",
        "Keputihan", perempuan
    ),
    Jalur(
        "P2", "Nyeri atau perih saat buang air kecil",
        "Anyang-anyangan, sering ingin pipis, atau air kencing keruh.",
        "Nyeri saat BAK", perempuan,
        GejalaUtama(Gejala.NYERI_BAK, "Keluhan utama: perih saat buang air kecil")
    ),
    Jalur(
        "P3", "Nyeri perut bawah atau nyeri haid",
        "Termasuk nyeri haid yang mengganggu sekolah.",
        "Nyeri perut bawah", perempuan,
        GejalaUtama(Gejala.NYERI_PERUT_BAWAH, "Keluhan utama: nyeri perut bawah")
    ),
    Jalur(
        "P4", "Haid tidak teratur atau terlambat",
        "Jarak haid berubah, terlambat, atau belum pernah haid.",
        "Siklus haid", perempuan
    ),
    Jalur(
        "S1", "Luka, lepuh, atau kutil di kelamin",
        "Luka, lepuh, benjolan, atau kutil di kelamin atau sekitar anus.",
        "Luka atau kutil", semua
    ),
    Jalur(
        "S2", "Khawatir tertular HIV atau IMS",
        "Setelah berhubungan seksual tanpa kondom atau berbagi jarum.",
        "Khawatir tertular", semua
    ),
)

private fun pernahBerhubungan(id: String) = Pertanyaan(
    id, Gejala.PERNAH_BERHUBUNGAN,
    "Apakah kamu pernah berhubungan seksual?",
    "Termasuk seks vaginal, anal, atau oral. Kamu boleh melewati pertanyaan ini.",
    "Pernah berhubungan seksual",
    bolehDilewati = true
)

private fun bahayaUmum(id: String) = Pertanyaan(
    id, Gejala.BAHAYA_UMUM,
    "Apakah kamu merasa sangat lemas, bingung, atau sulit tetap terjaga?",
    "Ini bisa tanda infeksi yang sudah menyebar ke seluruh tubuh dan perlu ditangani segera.",
    "Sangat lemas, bingung, atau sulit tetap terjaga",
    tandaBahaya = true
)

/** Figma layar 39–130. */
internal val pertanyaanContoh: Map<String, List<Pertanyaan>> = mapOf(
    "L1" to listOf(
        bahayaUmum("L1-Q1"),
        Pertanyaan(
            "L1-Q2", Gejala.SERING_BAK,
            "Apakah kamu jadi lebih sering ingin buang air kecil, atau rasanya mendesak dan sulit ditahan?",
            "Termasuk sering terbangun di malam hari untuk buang air kecil.",
            "Sering atau mendesak ingin buang air kecil"
        ),
        Pertanyaan(
            "L1-Q3", Gejala.URINE_KERUH,
            "Apakah air kencingmu keruh, berbau menyengat, atau ada darahnya?",
            "Air kencing yang sehat biasanya jernih sampai kuning muda.",
            "Air kencing keruh, berbau, atau berdarah"
        ),
        Pertanyaan(
            "L1-Q4", Gejala.DEMAM_PINGGANG,
            "Apakah kamu demam, menggigil, atau nyeri di punggung bawah tepat di bawah tulang rusuk?",
            "Nyeri di area ini bisa menjadi tanda infeksi sudah sampai ke ginjal.",
            "Demam, menggigil, atau nyeri di bawah tulang rusuk"
        ),
        Pertanyaan(
            "L1-Q5", Gejala.CAIRAN_PENIS,
            "Apakah keluar cairan putih, kuning, atau hijau dari ujung penis?",
            "Cairan bening sedikit saat terangsang itu normal dan tidak dihitung.",
            "Cairan putih, kuning, atau hijau dari penis"
        ),
        Pertanyaan(
            "L1-Q6", Gejala.ZAKAR_PEGAL,
            "Apakah salah satu atau kedua buah zakar terasa nyeri, hangat, atau bengkak?",
            "Buah zakar disebut juga testis.",
            "Buah zakar nyeri, hangat, atau bengkak"
        ),
        pernahBerhubungan("L1-Q7"),
    ),
    "L2" to listOf(
        Pertanyaan(
            "L2-Q1", Gejala.CAIRAN_NORMAL,
            "Apakah cairannya hanya keluar saat kamu terangsang atau setelah mimpi basah?",
            "Cairan bening saat terangsang dan air mani saat mimpi basah adalah hal normal di masa pubertas.",
            "Cairan hanya keluar saat terangsang atau setelah mimpi basah"
        ),
        Pertanyaan(
            "L2-Q2", Gejala.CAIRAN_PENIS,
            "Apakah cairannya putih keruh, kuning, atau hijau dan keluar tanpa terangsang?",
            "Perhatikan juga bercak di celana dalam.",
            "Cairan keruh, kuning, atau hijau"
        ),
        Pertanyaan(
            "L2-Q3", Gejala.NYERI_BAK,
            "Apakah terasa perih atau panas saat buang air kecil?",
            "Rasa perih biasanya muncul di ujung penis.",
            "Perih saat buang air kecil"
        ),
        Pertanyaan(
            "L2-Q4", Gejala.KEPALA_PENIS_KULUP,
            "Apakah kepala penis merah, bengkak, gatal, atau ada cairan kental dari bawah kulup?",
            "Kulup adalah kulit yang menutupi kepala penis pada yang belum disunat.",
            "Kepala penis merah, bengkak, gatal, atau ada cairan dari bawah kulup"
        ),
        Pertanyaan(
            "L2-Q5", Gejala.ZAKAR_PEGAL,
            "Apakah buah zakar terasa nyeri atau bengkak?",
            "Kalau nyerinya mendadak dan hebat, segera buka panduan darurat.",
            "Buah zakar nyeri atau bengkak"
        ),
        pernahBerhubungan("L2-Q6"),
    ),
    "L3" to listOf(
        Pertanyaan(
            "L3-Q1", Gejala.ZAKAR_MENDADAK,
            "Apakah nyeri di buah zakar muncul tiba-tiba dan sangat hebat?",
            "Bisa berarti buah zakar terpelintir (torsio testis). Ini perlu ditangani di rumah sakit dalam hitungan jam.",
            "Nyeri mendadak dan hebat",
            tandaBahaya = true
        ),
        Pertanyaan(
            "L3-Q2", Gejala.ZAKAR_MUAL,
            "Apakah nyerinya disertai mual, muntah, atau nyeri perut?",
            "Gejala ini bersama nyeri buah zakar termasuk tanda bahaya.",
            "Mual, muntah, atau nyeri perut",
            tandaBahaya = true
        ),
        Pertanyaan(
            "L3-Q3", Gejala.ZAKAR_LEBIH_1_JAM,
            "Apakah nyeri sudah lebih dari 1 jam, atau tetap terasa saat kamu berbaring diam?",
            "Nyeri yang tidak hilang saat istirahat perlu diperiksa segera.",
            "Nyeri lebih dari 1 jam atau saat istirahat",
            tandaBahaya = true
        ),
        Pertanyaan(
            "L3-Q4", Gejala.ZAKAR_PEGAL,
            "Apakah buah zakar terasa pegal, hangat, atau bengkak, dan keluhannya datang perlahan?",
            "Peradangan saluran di belakang buah zakar (epididimitis) sering terasa seperti ini.",
            "Pegal, hangat, atau bengkak yang datang perlahan"
        ),
        Pertanyaan(
            "L3-Q5", Gejala.ZAKAR_BENJOLAN,
            "Apakah kamu menemukan benjolan, pembengkakan, atau perubahan bentuk dan ukuran pada buah zakar?",
            "Benjolan yang tidak sakit pun tetap perlu diperiksa.",
            "Benjolan, bengkak, atau perubahan ukuran"
        ),
        Pertanyaan(
            "L3-Q6", Gejala.CAIRAN_ATAU_PERIH,
            "Apakah ada cairan dari ujung penis atau perih saat buang air kecil?",
            "Ini membantu membedakan penyebab peradangan.",
            "Cairan dari penis atau perih saat buang air kecil"
        ),
    ),
    "L4" to listOf(
        Pertanyaan(
            "L4-Q1", Gejala.KEPALA_PENIS_MERAH,
            "Apakah kepala penis terlihat merah, bengkak, gatal, atau perih?",
            "Kemerahan bisa kurang terlihat pada kulit cokelat atau gelap.",
            "Kepala penis merah, bengkak, gatal, atau perih"
        ),
        Pertanyaan(
            "L4-Q2", Gejala.BELUM_SUNAT,
            "Apakah kamu belum disunat, atau kulupmu sulit ditarik ke belakang?",
            "Pada anak kecil, kulup yang masih menempel itu normal. Jangan menariknya paksa.",
            "Belum disunat atau kulup sulit ditarik"
        ),
        Pertanyaan(
            "L4-Q3", Gejala.CAIRAN_KULUP,
            "Apakah ada cairan kental atau bau tidak sedap dari bawah kulup?",
            "Sisa sabun, keringat, dan kotoran bisa menumpuk di bawah kulup.",
            "Cairan atau bau dari bawah kulup"
        ),
        Pertanyaan(
            "L4-Q4", Gejala.SABUN_BARU,
            "Apakah keluhan muncul setelah kamu memakai sabun, sabun cair, atau produk baru?",
            "Beberapa sabun dan pewangi bisa mengiritasi kulit kelamin.",
            "Muncul setelah memakai produk baru"
        ),
        Pertanyaan(
            "L4-Q5", Gejala.CAIRAN_ATAU_PERIH,
            "Apakah keluar cairan dari lubang penis atau terasa perih saat buang air kecil?",
            "Ini membantu menilai apakah ada infeksi lain.",
            "Cairan dari penis atau perih saat buang air kecil"
        ),
        pernahBerhubungan("L4-Q6"),
    ),
    "P1" to listOf(
        Pertanyaan(
            "P1-Q1", Gejala.DEMAM_PERUT_HEBAT,
            "Apakah kamu demam tinggi disertai nyeri perut bawah yang hebat?",
            "Ini bisa tanda infeksi panggul yang berat.",
            "Demam tinggi dan nyeri perut bawah hebat",
            tandaBahaya = true
        ),
        Pertanyaan(
            "P1-Q2", Gejala.KEPUTIHAN_NORMAL,
            "Apakah keputihanmu bening atau putih, tidak berbau menyengat, dan tidak gatal?",
            "Keputihan seperti ini biasanya normal. Jumlah dan kekentalannya bisa berubah sepanjang siklus haid.",
            "Bening atau putih, tidak berbau menyengat, tidak gatal"
        ),
        Pertanyaan(
            "P1-Q3", Gejala.KEPUTIHAN_KENTAL,
            "Apakah keputihan kental putih seperti susu basi, disertai gatal atau perih di vulva?",
            "Vulva adalah bagian luar kelamin perempuan.",
            "Keputihan kental putih seperti susu basi, gatal, atau perih"
        ),
        Pertanyaan(
            "P1-Q4", Gejala.KEPUTIHAN_AMIS,
            "Apakah keputihan encer berwarna abu-abu keputihan dan berbau amis, terutama setelah berhubungan seks?",
            "Bau amis ini biasanya tidak disertai gatal.",
            "Encer, abu-abu keputihan, bau amis"
        ),
        Pertanyaan(
            "P1-Q5", Gejala.KEPUTIHAN_KUNING,
            "Apakah keputihan berwarna kuning kehijauan, berbusa, atau berbau, disertai gatal atau perih?",
            "Bisa juga terasa nyeri saat buang air kecil.",
            "Keputihan kuning kehijauan, berbusa, atau berbau"
        ),
        Pertanyaan(
            "P1-Q6", Gejala.PERDARAHAN_ATAU_NYERI,
            "Apakah ada perdarahan di luar jadwal haid atau setelah berhubungan, atau nyeri perut bawah?",
            "Gejala ini bersama keputihan perlu diperiksa.",
            "Perdarahan di luar haid, setelah berhubungan, atau nyeri perut bawah"
        ),
        pernahBerhubungan("P1-Q7"),
    ),
    "P2" to listOf(
        bahayaUmum("P2-Q1"),
        Pertanyaan(
            "P2-Q2", Gejala.SERING_BAK,
            "Apakah kamu jadi lebih sering ingin buang air kecil, atau rasanya mendesak dan sulit ditahan?",
            "Keluhan ini sering disebut anyang-anyangan.",
            "Sering atau mendesak ingin buang air kecil"
        ),
        Pertanyaan(
            "P2-Q3", Gejala.URINE_KERUH,
            "Apakah air kencingmu keruh, berbau menyengat, atau ada darahnya?",
            "Pastikan darahnya bukan dari haid.",
            "Air kencing keruh, berbau, atau berdarah"
        ),
        Pertanyaan(
            "P2-Q4", Gejala.DEMAM_PINGGANG,
            "Apakah kamu demam, menggigil, atau nyeri di punggung bawah tepat di bawah tulang rusuk?",
            "Nyeri di area ini bisa menjadi tanda infeksi sudah sampai ke ginjal.",
            "Demam, menggigil, atau nyeri di bawah tulang rusuk"
        ),
        Pertanyaan(
            "P2-Q5", Gejala.KEPUTIHAN_GATAL,
            "Apakah kamu juga mengalami keputihan tidak biasa atau gatal di vulva?",
            "Perih saat buang air kecil juga bisa berasal dari infeksi di vagina.",
            "Keputihan tidak biasa atau gatal di vulva"
        ),
        Pertanyaan(
            "P2-Q6", Gejala.KELUHAN_BERULANG,
            "Apakah kamu sudah mengalami keluhan ini 2 kali atau lebih dalam 6 bulan terakhir?",
            "Infeksi yang sering kambuh perlu diperiksa tenaga medis.",
            "Keluhan berulang dalam 6 bulan"
        ),
        pernahBerhubungan("P2-Q7"),
    ),
    "P3" to listOf(
        Pertanyaan(
            "P3-Q1", Gejala.PERUT_MENDADAK,
            "Apakah nyerinya datang tiba-tiba, tajam, dan sangat hebat, atau kamu merasa pusing sampai hampir pingsan?",
            "Gejala ini bisa menandakan kondisi yang perlu operasi segera.",
            "Nyeri mendadak dan hebat, atau hampir pingsan",
            tandaBahaya = true
        ),
        Pertanyaan(
            "P3-Q2", Gejala.PERDARAHAN_BANYAK,
            "Apakah nyeri disertai perdarahan yang sangat banyak dari vagina?",
            "Misalnya pembalut penuh dalam waktu singkat.",
            "Perdarahan sangat banyak",
            tandaBahaya = true
        ),
        Pertanyaan(
            "P3-Q3", Gejala.TERLAMBAT_BERHUBUNGAN,
            "Apakah haidmu terlambat dan kamu pernah berhubungan seksual sejak haid terakhir?",
            "Nyeri perut bawah saat terlambat haid perlu diperiksa segera. Kamu boleh melewati pertanyaan ini.",
            "Terlambat haid setelah berhubungan seksual",
            tandaBahaya = true,
            bolehDilewati = true
        ),
        Pertanyaan(
            "P3-Q4", Gejala.KRAM_HAID,
            "Apakah nyeri hanya muncul sebelum atau saat haid, terasa kram, dan reda dalam sekitar 3 hari?",
            "Nyeri haid seperti ini umum dan sering normal.",
            "Nyeri hanya sebelum atau saat haid, reda dalam ±3 hari"
        ),
        Pertanyaan(
            "P3-Q5", Gejala.NYERI_HAID_BERAT,
            "Apakah nyerinya membuatmu tidak bisa sekolah, atau tidak membaik dengan obat pereda nyeri biasa?",
            "Nyeri haid yang mengganggu aktivitas sehari-hari bukan hal yang harus ditahan.",
            "Mengganggu sekolah atau tidak mempan obat biasa"
        ),
        Pertanyaan(
            "P3-Q6", Gejala.DEMAM_KEPUTIHAN,
            "Apakah kamu juga demam, keputihan tidak biasa, atau nyeri saat berhubungan seksual?",
            "Gejala ini bisa tanda infeksi rahim, saluran telur, atau indung telur.",
            "Demam, keputihan tidak biasa, atau nyeri saat berhubungan"
        ),
    ),
    "P4" to listOf(
        Pertanyaan(
            "P4-Q1", Gejala.BELUM_HAID_15,
            "Apakah usiamu sudah 15 tahun, tetapi kamu belum pernah haid sama sekali?",
            "Sebagian besar remaja putri sudah haid pada usia 15 tahun.",
            "Belum haid di usia 15 tahun"
        ),
        Pertanyaan(
            "P4-Q2", Gejala.HAID_BARU,
            "Apakah haid pertamamu terjadi kurang dari 2 tahun yang lalu?",
            "Di tahun-tahun awal, siklus haid memang sering belum teratur.",
            "Haid pertama kurang dari 2 tahun lalu"
        ),
        Pertanyaan(
            "P4-Q3", Gejala.TIDAK_HAID_90,
            "Apakah kamu tidak haid selama lebih dari 3 bulan (90 hari)?",
            "Hitung dari hari pertama haid terakhirmu.",
            "Tidak haid lebih dari 3 bulan"
        ),
        Pertanyaan(
            "P4-Q4", Gejala.JARAK_HAID,
            "Apakah jarak antar-haid sering kurang dari 21 hari atau lebih dari 45 hari?",
            "Pada remaja, jarak haid yang umum adalah 21–45 hari.",
            "Jarak haid sering di bawah 21 atau di atas 45 hari"
        ),
        Pertanyaan(
            "P4-Q5", Gejala.HAID_LAMA,
            "Apakah haidmu berlangsung 8 hari atau lebih, atau darahnya jauh lebih banyak dari biasanya?",
            "Haid umumnya berlangsung 2–7 hari.",
            "Haid 8 hari atau lebih, atau sangat banyak"
        ),
        Pertanyaan(
            "P4-Q6", Gejala.PUCAT_LEMAS,
            "Apakah kamu sering pucat, lemas, pusing, atau cepat lelah?",
            "Ini bisa tanda kurang darah (anemia).",
            "Pucat, lemas, pusing, atau cepat lelah"
        ),
        Pertanyaan(
            "P4-Q7", Gejala.JERAWAT_BERAT,
            "Apakah kamu juga mengalami jerawat berat, rambut tumbuh di wajah atau tubuh, atau berat badan naik?",
            "Bersama haid tidak teratur, ini bisa berhubungan dengan gangguan hormon.",
            "Jerawat berat, rambut berlebih, atau berat badan naik"
        ),
        Pertanyaan(
            "P4-Q8", Gejala.BERHUBUNGAN_SEJAK_HAID,
            "Apakah kamu pernah berhubungan seksual sejak haid terakhirmu?",
            "Terlambat haid bisa menjadi tanda kehamilan. Kamu boleh melewati pertanyaan ini.",
            "Pernah berhubungan seksual sejak haid terakhir",
            bolehDilewati = true
        ),
    ),
    "S1" to listOf(
        Pertanyaan(
            "S1-Q1", Gejala.LUKA_TIDAK_SAKIT,
            "Apakah ada luka atau koreng kecil di kelamin atau sekitar anus yang tidak terasa sakit?",
            "Sering hanya satu luka, dan luka di dalam vagina atau anus mudah tidak disadari.",
            "Luka atau koreng yang tidak sakit"
        ),
        Pertanyaan(
            "S1-Q2", Gejala.LEPUH,
            "Apakah ada lepuh kecil berisi cairan yang pecah menjadi luka merah dan perih?",
            "Lepuh bisa muncul di kelamin, anus, paha, atau bokong.",
            "Lepuh berisi cairan yang pecah dan perih"
        ),
        Pertanyaan(
            "S1-Q3", Gejala.KESEMUTAN,
            "Apakah terasa kesemutan, panas, atau gatal di kelamin sebelum luka atau lepuh muncul?",
            "Rasa ini sering muncul sebelum lepuh terlihat.",
            "Kesemutan, panas, atau gatal sebelumnya"
        ),
        Pertanyaan(
            "S1-Q4", Gejala.BENJOLAN_KASAR,
            "Apakah ada benjolan kecil berpermukaan kasar, sendiri atau bergerombol seperti kembang kol?",
            "Benjolan seperti ini biasanya tidak sakit, tetapi kadang gatal atau berdarah.",
            "Benjolan kecil kasar atau seperti kembang kol"
        ),
        Pertanyaan(
            "S1-Q5", Gejala.RUAM_TELAPAK,
            "Apakah muncul ruam yang tidak gatal di telapak tangan atau telapak kaki?",
            "Ruam ini bisa muncul beberapa minggu setelah luka di kelamin hilang.",
            "Ruam tidak gatal di telapak tangan atau kaki"
        ),
        pernahBerhubungan("S1-Q6"),
    ),
    "S2" to listOf(
        Pertanyaan(
            "S2-Q1", Gejala.KEKERASAN,
            "Apakah kamu dipaksa melakukan aktivitas seksual atau mengalami kekerasan seksual?",
            "Ini bukan salahmu. Kalau jawabanmu Ya, kami langsung tunjukkan bantuan, termasuk SAPA 129.",
            "Mengalami kekerasan seksual",
            tandaBahaya = true
        ),
        Pertanyaan(
            "S2-Q2", Gejala.PAPARAN,
            "Apakah kamu berhubungan seksual tanpa kondom, kondomnya robek, atau berbagi jarum atau alat tato?",
            "Kamu boleh melewati pertanyaan ini.",
            "Hubungan tanpa kondom, kondom robek, atau berbagi jarum",
            bolehDilewati = true
        ),
        Pertanyaan(
            "S2-Q3", Gejala.KURANG_72_JAM,
            "Apakah kejadian itu terjadi kurang dari 72 jam (3 hari) yang lalu?",
            "Obat pencegahan HIV setelah paparan (PPP) harus dimulai dalam 72 jam. Makin cepat makin baik.",
            "Terjadi kurang dari 72 jam lalu",
            tandaBahaya = true
        ),
        Pertanyaan(
            "S2-Q4", Gejala.KELUHAN_IMS,
            "Apakah sekarang kamu punya keluhan seperti cairan tidak biasa, luka, atau perih saat buang air kecil?",
            "Kalau ya, kamu juga akan diarahkan ke pertanyaan keluhan yang sesuai.",
            "Keluhan saat ini"
        ),
        Pertanyaan(
            "S2-Q5", Gejala.PASANGAN_IMS,
            "Apakah pasanganmu punya gejala, atau sudah diberi tahu dokter bahwa ia terkena IMS?",
            "IMS adalah infeksi menular seksual.",
            "Pasangan punya gejala atau terkena IMS"
        ),
    ),
)
