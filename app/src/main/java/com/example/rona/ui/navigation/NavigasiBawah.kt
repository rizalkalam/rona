package com.example.rona.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.rona.R

enum class Tab(val rute: String, @StringRes val label: Int, @DrawableRes val ikon: Int) {
    BERANDA(Rute.BERANDA, R.string.tab_beranda, R.drawable.ic_tab_home),
    EDUKASI(Rute.EDUKASI, R.string.tab_edukasi, R.drawable.ic_tab_book),
    RAWAT_DIRI(Rute.RAWAT_DIRI, R.string.tab_rawat_diri, R.drawable.ic_tab_leaf),
    PROFIL(Rute.PROFIL, R.string.tab_profil, R.drawable.ic_tab_user),
}

@Composable
fun NavigasiBawah(terpilih: Tab, onPilih: (Tab) -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .navigationBarsPadding()
            .padding(start = 14.dp, end = 14.dp, top = 7.dp, bottom = 8.dp)
    ) {
        Tab.entries.forEach { tab ->
            val aktif = tab == terpilih
            val warna = if (aktif) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.onSurfaceVariant
            Column(
                modifier = Modifier
                    .weight(1f)
                    .selectable(selected = aktif, role = Role.Tab) { onPilih(tab) },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 47.dp, height = 26.dp)
                        .clip(MaterialTheme.shapes.small)
                        .background(
                            if (aktif) MaterialTheme.colorScheme.primaryContainer
                            else Color.Transparent
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(painterResource(tab.ikon), contentDescription = null, tint = warna)
                }
                Text(
                    text = stringResource(tab.label),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (aktif) FontWeight.ExtraBold else FontWeight.SemiBold,
                    color = warna
                )
            }
        }
    }
}
