package com.example.rona.data.repository.contoh

import com.example.rona.data.model.Jawaban
import com.example.rona.data.model.KelompokUsia
import com.example.rona.data.pakar.AturanBahaya
import com.example.rona.data.pakar.AturanDiagnosis
import com.example.rona.data.pakar.AturanPakar
import com.example.rona.data.pakar.Grup
import com.example.rona.data.pakar.Penguat
import com.example.rona.data.pakar.Syarat

private fun ya(vararg gejala: String) = Grup(gejala.map { Syarat(it) })
private fun tidak(gejala: String) = Grup(listOf(Syarat(gejala, Jawaban.TIDAK)))

private val usiaSampai15 = setOf(KelompokUsia.USIA_10_12, KelompokUsia.USIA_13_15)

/** Tabel "Basis aturan sistem pakar · v2-draf" di Figma. */
internal val aturanContoh: List<AturanPakar> = listOf(
    AturanBahaya("RF01", setOf("L1", "P2"), "darurat_umum", listOf(ya(Gejala.BAHAYA_UMUM))),
    AturanBahaya(
        "RF02", setOf("L3"), "torsio_testis",
        listOf(ya(Gejala.ZAKAR_MENDADAK, Gejala.ZAKAR_MUAL, Gejala.ZAKAR_LEBIH_1_JAM))
    ),
    AturanBahaya(
        "RF03", setOf("P1", "P3"), "darurat_nyeri_perut",
        listOf(
            ya(
                Gejala.DEMAM_PERUT_HEBAT, Gejala.PERUT_MENDADAK,
                Gejala.PERDARAHAN_BANYAK, Gejala.TERLAMBAT_BERHUBUNGAN
            )
        )
    ),
    AturanBahaya("RF04", setOf("S2"), "kekerasan_seksual", listOf(ya(Gejala.KEKERASAN))),
    AturanBahaya(
        "RF05", setOf("S2"), "ppp_hiv",
        listOf(ya(Gejala.PAPARAN), ya(Gejala.KURANG_72_JAM))
    ),

    AturanDiagnosis(
        "R01", setOf("L1"), "isk_laki",
        listOf(ya(Gejala.NYERI_BAK), ya(Gejala.SERING_BAK), ya(Gejala.URINE_KERUH)),
        cfPakar = 0.7
    ),
    AturanDiagnosis(
        "R02", setOf("L1", "P2"), "infeksi_ginjal",
        listOf(ya(Gejala.NYERI_BAK), ya(Gejala.DEMAM_PINGGANG)),
        cfPakar = 0.8
    ),
    AturanDiagnosis(
        "R03", setOf("L1", "L2", "L4"), "ims_bakteri_laki",
        listOf(
            ya(Gejala.CAIRAN_PENIS, Gejala.CAIRAN_ATAU_PERIH),
            ya(Gejala.NYERI_BAK, Gejala.CAIRAN_ATAU_PERIH)
        ),
        cfPakar = 0.6,
        penguat = Penguat(ya(Gejala.PERNAH_BERHUBUNGAN), 0.4)
    ),
    AturanDiagnosis(
        "R04", setOf("L2"), "cairan_normal",
        listOf(ya(Gejala.CAIRAN_NORMAL), tidak(Gejala.CAIRAN_PENIS), tidak(Gejala.NYERI_BAK)),
        cfPakar = 0.8
    ),
    AturanDiagnosis(
        "R05", setOf("L1", "L2", "L3"), "epididimitis",
        listOf(ya(Gejala.ZAKAR_PEGAL)),
        cfPakar = 0.6,
        penguat = Penguat(
            ya(Gejala.CAIRAN_PENIS, Gejala.NYERI_BAK, Gejala.CAIRAN_ATAU_PERIH), 0.5
        )
    ),
    AturanDiagnosis(
        "R06", setOf("L3"), "benjolan_testis",
        listOf(ya(Gejala.ZAKAR_BENJOLAN)),
        cfPakar = 0.8
    ),
    AturanDiagnosis(
        "R07", setOf("L2", "L4"), "balanitis",
        listOf(
            ya(Gejala.KEPALA_PENIS_MERAH, Gejala.KEPALA_PENIS_KULUP),
            ya(Gejala.BELUM_SUNAT, Gejala.CAIRAN_KULUP, Gejala.KEPALA_PENIS_KULUP)
        ),
        cfPakar = 0.7
    ),
    AturanDiagnosis(
        "R08", setOf("P1"), "keputihan_normal",
        listOf(
            ya(Gejala.KEPUTIHAN_NORMAL),
            tidak(Gejala.KEPUTIHAN_KENTAL),
            tidak(Gejala.KEPUTIHAN_AMIS),
            tidak(Gejala.KEPUTIHAN_KUNING),
            tidak(Gejala.PERDARAHAN_ATAU_NYERI)
        ),
        cfPakar = 0.8
    ),
    AturanDiagnosis(
        "R09", setOf("P1", "P2"), "kandidiasis",
        listOf(ya(Gejala.KEPUTIHAN_KENTAL, Gejala.KEPUTIHAN_GATAL)),
        cfPakar = 0.7,
        // "Pertama kali" juga menaikkan tingkat, tetapi belum ada pertanyaannya di Figma
        usiaNaikTingkat = usiaSampai15
    ),
    AturanDiagnosis(
        "R10", setOf("P1"), "vaginosis",
        listOf(ya(Gejala.KEPUTIHAN_AMIS)),
        cfPakar = 0.7
    ),
    AturanDiagnosis(
        "R11", setOf("P1"), "trikomoniasis",
        listOf(ya(Gejala.KEPUTIHAN_KUNING)),
        cfPakar = 0.6,
        penguat = Penguat(ya(Gejala.PERNAH_BERHUBUNGAN), 0.4)
    ),
    AturanDiagnosis(
        "R12", setOf("P1"), "ims_bakteri_perempuan",
        listOf(ya(Gejala.PERDARAHAN_ATAU_NYERI), ya(Gejala.PERNAH_BERHUBUNGAN)),
        cfPakar = 0.6
    ),
    AturanDiagnosis(
        "R13", setOf("P1", "P3"), "radang_panggul",
        listOf(
            ya(Gejala.NYERI_PERUT_BAWAH, Gejala.PERDARAHAN_ATAU_NYERI),
            ya(
                Gejala.DEMAM_KEPUTIHAN, Gejala.KEPUTIHAN_KENTAL,
                Gejala.KEPUTIHAN_AMIS, Gejala.KEPUTIHAN_KUNING
            )
        ),
        cfPakar = 0.7
    ),
    AturanDiagnosis(
        "R14", setOf("P2"), "isk_perempuan",
        listOf(ya(Gejala.SERING_BAK), ya(Gejala.URINE_KERUH), tidak(Gejala.DEMAM_PINGGANG)),
        cfPakar = 0.7,
        // "Ada darah" juga menaikkan tingkat, tetapi P2-Q3 menggabungkannya dengan keruh dan bau
        usiaNaikTingkat = usiaSampai15,
        gejalaNaikTingkat = setOf(Gejala.KELUHAN_BERULANG)
    ),
    AturanDiagnosis(
        "R15", setOf("P3"), "nyeri_haid_biasa",
        listOf(
            ya(Gejala.KRAM_HAID), tidak(Gejala.NYERI_HAID_BERAT), tidak(Gejala.DEMAM_KEPUTIHAN)
        ),
        cfPakar = 0.8
    ),
    AturanDiagnosis(
        "R16", setOf("P3"), "nyeri_haid_berat",
        listOf(ya(Gejala.NYERI_HAID_BERAT)),
        cfPakar = 0.8
    ),
    AturanDiagnosis(
        "R17", setOf("P4"), "siklus_menyesuaikan",
        listOf(ya(Gejala.HAID_BARU), tidak(Gejala.TIDAK_HAID_90), tidak(Gejala.HAID_LAMA)),
        cfPakar = 0.7
    ),
    AturanDiagnosis(
        "R18", setOf("P4"), "gangguan_siklus",
        listOf(ya(Gejala.JARAK_HAID)),
        cfPakar = 0.6,
        penguat = Penguat(ya(Gejala.JERAWAT_BERAT), 0.5)
    ),
    AturanDiagnosis(
        "R19", setOf("P4"), "amenore",
        listOf(ya(Gejala.BELUM_HAID_15, Gejala.TIDAK_HAID_90)),
        cfPakar = 0.85
    ),
    AturanDiagnosis(
        "R20", setOf("P4"), "haid_banyak",
        listOf(ya(Gejala.HAID_LAMA)),
        cfPakar = 0.8
    ),
    AturanDiagnosis(
        "R21", setOf("P4"), "anemia",
        listOf(ya(Gejala.PUCAT_LEMAS)),
        cfPakar = 0.6
    ),
    AturanDiagnosis(
        "R22", setOf("P4"), "kemungkinan_hamil",
        listOf(ya(Gejala.TIDAK_HAID_90), ya(Gejala.BERHUBUNGAN_SEJAK_HAID)),
        cfPakar = 0.75
    ),
    AturanDiagnosis(
        "R23", setOf("S1"), "sifilis",
        listOf(ya(Gejala.LUKA_TIDAK_SAKIT)),
        cfPakar = 0.6,
        penguat = Penguat(ya(Gejala.RUAM_TELAPAK), 0.5)
    ),
    AturanDiagnosis(
        "R24", setOf("S1"), "herpes",
        listOf(ya(Gejala.LEPUH)),
        cfPakar = 0.7,
        penguat = Penguat(ya(Gejala.KESEMUTAN), 0.4)
    ),
    AturanDiagnosis(
        "R25", setOf("S1"), "kutil_kelamin",
        listOf(ya(Gejala.BENJOLAN_KASAR)),
        cfPakar = 0.8
    ),
    AturanDiagnosis(
        "R26", setOf("S2"), "perlu_tes_ims",
        listOf(ya(Gejala.PAPARAN), tidak(Gejala.KURANG_72_JAM)),
        cfPakar = 0.8
    ),
    AturanDiagnosis(
        "R27", setOf("S2"), "risiko_rendah",
        listOf(tidak(Gejala.PAPARAN), tidak(Gejala.KELUHAN_IMS)),
        cfPakar = 0.75
    ),
)
