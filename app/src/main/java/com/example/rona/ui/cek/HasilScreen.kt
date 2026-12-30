package com.example.rona.ui.cek

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.data.model.Alasan
import com.example.rona.data.model.HasilCek
import com.example.rona.data.model.Jawaban
import com.example.rona.data.model.Kondisi
import com.example.rona.data.model.KondisiTerdeteksi
import com.example.rona.data.model.TingkatRisiko
import com.example.rona.data.model.TombolHasil
import com.example.rona.data.model.TujuanTombol
import com.example.rona.ui.component.KartuBaris
import com.example.rona.ui.theme.JinggaGaris
import com.example.rona.ui.theme.JinggaPucat
import com.example.rona.ui.theme.JinggaRisiko
import com.example.rona.ui.theme.JinggaTua
import com.example.rona.ui.theme.KuningMuda
import com.example.rona.ui.theme.KuningTua
import com.example.rona.ui.theme.MerahGaris
import com.example.rona.ui.theme.RonaTheme
import java.util.Locale
import kotlin.math.roundToInt

/** Figma layar 18, 19, dan 46–134. Semua hasil memakai layar ini. */
@Composable
fun HasilScreen(
    hasil: HasilCek,
    sarankanCekKeluhan: Boolean,
    onTombol: (TujuanTombol) -> Unit,
    onCekKeluhan: () -> Unit,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var terpilih by remember(hasil) { mutableIntStateOf(0) }
    // key: posisi gulir kembali ke atas saat membuka kemungkinan lain
    key(terpilih) {
        KerangkaCek(stringResource(R.string.hasil_bilah), onKembali, modifier) {
            when (hasil) {
                is HasilCek.Darurat -> HasilDarurat(hasil.kondisi, onTombol)
                is HasilCek.Terdeteksi -> HasilTerdeteksi(
                    hasil.daftar, terpilih, onPilih = { terpilih = it }, onTombol
                )
                HasilCek.InformasiKurang -> HasilUmum(
                    label = stringResource(R.string.hasil_kurang_label),
                    judul = stringResource(R.string.hasil_kurang_judul),
                    keterangan = stringResource(R.string.hasil_kurang_ket),
                    onTombol = onTombol
                )
                HasilCek.TidakTerdeteksi -> HasilUmum(
                    label = stringResource(R.string.hasil_tidak_label),
                    judul = stringResource(R.string.hasil_tidak_judul),
                    keterangan = stringResource(R.string.hasil_tidak_ket),
                    onTombol = onTombol
                )
            }
            if (sarankanCekKeluhan) {
                KartuBaris(
                    judul = stringResource(R.string.hasil_cek_keluhan),
                    keterangan = stringResource(R.string.hasil_cek_keluhan_ket),
                    onClick = onCekKeluhan
                )
            }
        }
    }
}

@Composable
private fun HasilDarurat(kondisi: Kondisi, onTombol: (TujuanTombol) -> Unit) {
    val merah = MaterialTheme.colorScheme.error
    KartuPengantar(
        label = stringResource(R.string.tingkat_darurat),
        judul = kondisi.judul,
        keterangan = kondisi.penjelasan,
        warna = MaterialTheme.colorScheme.errorContainer,
        warnaLabel = merah
    )
    KartuDaftar(
        judul = stringResource(R.string.hasil_lakukan_sekarang),
        isi = kondisi.langkah,
        garis = MerahGaris,
        bernomor = true
    )
    TombolHasilCek(kondisi, merah, onTombol)
}

@Composable
private fun HasilTerdeteksi(
    daftar: List<KondisiTerdeteksi>,
    terpilih: Int,
    onPilih: (Int) -> Unit,
    onTombol: (TujuanTombol) -> Unit,
) {
    val item = daftar[terpilih]
    val kondisi = item.kondisi
    val warna = warnaTingkat(item.tingkat)
    val tinggi = item.tingkat == TingkatRisiko.TINGGI
    KartuPengantar(
        label = stringResource(warna.label),
        judul = kondisi.judul,
        keterangan = kondisi.penjelasan,
        warna = warna.latar,
        warnaLabel = warna.teks
    ) { Keyakinan(item.cf, warna.teks) }
    KartuDaftar(stringResource(R.string.hasil_alasan), item.alasan.map { teksAlasan(it) })
    KartuDaftar(
        judul = stringResource(
            if (tinggi) R.string.hasil_langkah else R.string.hasil_yang_bisa_dilakukan
        ),
        isi = kondisi.langkah,
        latar = if (tinggi) JinggaPucat else MaterialTheme.colorScheme.surfaceContainer,
        garis = if (tinggi) JinggaGaris else MaterialTheme.colorScheme.outlineVariant
    )
    KartuDaftar(
        judul = stringResource(R.string.hasil_igd),
        isi = kondisi.tandaIgd,
        garis = MerahGaris,
        warnaJudul = MaterialTheme.colorScheme.error
    )
    if (daftar.size > 1) {
        Text(
            stringResource(R.string.hasil_kemungkinan_lain),
            style = MaterialTheme.typography.titleMedium
        )
        daftar.forEachIndexed { urutan, lain ->
            if (urutan != terpilih) {
                KartuBaris(
                    judul = lain.kondisi.judul,
                    keterangan = stringResource(warnaTingkat(lain.tingkat).labelPendek),
                    onClick = { onPilih(urutan) }
                )
            }
        }
    }
    TombolHasilCek(
        kondisi,
        if (tinggi) JinggaTua else MaterialTheme.colorScheme.primary,
        onTombol
    )
}

@Composable
private fun HasilUmum(
    label: String,
    judul: String,
    keterangan: String,
    onTombol: (TujuanTombol) -> Unit,
) {
    KartuPengantar(
        label, judul, keterangan,
        warna = MaterialTheme.colorScheme.primaryContainer,
        warnaLabel = MaterialTheme.colorScheme.primary
    )
    KartuIsi(stringResource(R.string.hasil_keluhan_masih_ada)) {
        Text(
            stringResource(R.string.hasil_keluhan_masih_ada_ket),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
    TombolBerwarna(
        stringResource(R.string.beranda_layanan), MaterialTheme.colorScheme.primary
    ) { onTombol(TujuanTombol.LAYANAN) }
    TombolGaris(stringResource(R.string.cek_panduan_bantuan), { onTombol(TujuanTombol.BANTUAN) })
    TombolGaris(stringResource(R.string.hasil_ke_beranda), { onTombol(TujuanTombol.BERANDA) })
    Catatan(stringResource(R.string.hasil_catatan))
}

@Composable
private fun Keyakinan(cf: Double, warna: Color) {
    val persen = (cf * 100).roundToInt()
    Text(
        stringResource(
            R.string.hasil_keyakinan, persen, String.format(Locale.forLanguageTag("id"), "%.2f", cf)
        ),
        style = MaterialTheme.typography.labelMedium,
        color = warna
    )
    val bentuk = RoundedCornerShape(3.dp)
    Box(Modifier.fillMaxWidth().height(6.dp).background(Color.White, bentuk)) {
        Box(Modifier.fillMaxWidth(cf.toFloat()).height(6.dp).background(warna, bentuk))
    }
}

@Composable
private fun TombolHasilCek(kondisi: Kondisi, warna: Color, onTombol: (TujuanTombol) -> Unit) {
    TombolBerwarna(kondisi.tombolUtama.teks, warna) { onTombol(kondisi.tombolUtama.tujuan) }
    TombolGaris(kondisi.tombolKedua.teks, { onTombol(kondisi.tombolKedua.tujuan) })
    Text(
        stringResource(R.string.hasil_sumber, kondisi.sumber),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
private fun KartuDaftar(
    judul: String,
    isi: List<String>,
    latar: Color = MaterialTheme.colorScheme.surfaceContainer,
    garis: Color = MaterialTheme.colorScheme.outlineVariant,
    warnaJudul: Color = MaterialTheme.colorScheme.onSurface,
    bernomor: Boolean = false,
) {
    if (isi.isEmpty()) return
    KartuIsi(judul, latar, garis, warnaJudul) {
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            isi.forEachIndexed { urutan, teks ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(if (bernomor) "${urutan + 1}." else "•", teks).forEach {
                        Text(
                            it,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun KartuIsi(
    judul: String,
    latar: Color = MaterialTheme.colorScheme.surfaceContainer,
    garis: Color = MaterialTheme.colorScheme.outlineVariant,
    warnaJudul: Color = MaterialTheme.colorScheme.onSurface,
    isi: @Composable () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(15.dp),
        color = latar,
        border = BorderStroke(1.dp, garis)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(13.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                judul,
                style = MaterialTheme.typography.titleSmall,
                color = warnaJudul,
                modifier = Modifier.semantics { heading() }
            )
            isi()
        }
    }
}

@Composable
private fun teksAlasan(alasan: Alasan): String {
    val jawaban = when (alasan.jawaban) {
        null -> return alasan.ringkas
        Jawaban.YA -> R.string.cek_ya
        Jawaban.TIDAK -> R.string.cek_tidak
        Jawaban.RAGU -> R.string.cek_ragu
        Jawaban.TIDAK_TAHU -> R.string.cek_tidak_tahu
        Jawaban.LEWATI -> R.string.cek_dilewati
    }
    return stringResource(R.string.hasil_alasan_baris, alasan.ringkas, stringResource(jawaban))
}

private class WarnaTingkat(val label: Int, val labelPendek: Int, val latar: Color, val teks: Color)

@Composable
private fun warnaTingkat(tingkat: TingkatRisiko): WarnaTingkat = when (tingkat) {
    TingkatRisiko.RENDAH -> WarnaTingkat(
        R.string.tingkat_rendah, R.string.tingkat_rendah_pendek,
        MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.primary
    )
    TingkatRisiko.SEDANG -> WarnaTingkat(
        R.string.tingkat_sedang, R.string.tingkat_sedang_pendek, KuningMuda, KuningTua
    )
    TingkatRisiko.TINGGI -> WarnaTingkat(
        R.string.tingkat_tinggi, R.string.tingkat_tinggi_pendek, JinggaRisiko, JinggaTua
    )
    TingkatRisiko.DARURAT -> WarnaTingkat(
        R.string.tingkat_darurat, R.string.tingkat_darurat_pendek,
        MaterialTheme.colorScheme.errorContainer, MaterialTheme.colorScheme.error
    )
}

@Preview(showBackground = true, widthDp = 390, heightDp = 1000)
@Composable
private fun HasilPreview() {
    val kondisi = Kondisi(
        "contoh", "Kemungkinan infeksi saluran kemih (ISK)", TingkatRisiko.TINGGI,
        "Jawabanmu cocok dengan tanda infeksi di saluran kencing.",
        listOf("Periksa ke Puskesmas atau dokter dalam 1–3 hari"),
        listOf("Keluhan cepat memburuk"),
        TombolHasil("Cari Puskesmas terdekat", TujuanTombol.LAYANAN),
        TombolHasil("Baca: Infeksi saluran kemih", TujuanTombol.ARTIKEL),
        "NHS. Urinary tract infections (UTIs)."
    )
    val alasan = listOf(Alasan("Air kencing keruh, berbau, atau berdarah", Jawaban.YA))
    RonaTheme {
        HasilScreen(
            HasilCek.Terdeteksi(
                listOf(KondisiTerdeteksi(kondisi, TingkatRisiko.TINGGI, 0.7, alasan))
            ),
            false, {}, {}, {}
        )
    }
}
