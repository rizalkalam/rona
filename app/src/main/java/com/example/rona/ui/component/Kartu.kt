package com.example.rona.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

/** Dasar semua kartu yang bisa diketuk. */
@Composable
fun Kartu(
    onClick: () -> Unit,
    warna: Color,
    bentuk: Shape,
    modifier: Modifier = Modifier,
    border: BorderStroke? = null,
    isi: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = bentuk,
        color = warna,
        border = border,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(content = isi)
    }
}

/** Kotak kecil bersudut tumpul berisi ikon. */
@Composable
fun Lencana(
    @DrawableRes ikon: Int,
    ukuran: Int,
    sudut: Int,
    warna: Color,
    warnaIkon: Color = Color.Unspecified,
) {
    Surface(shape = RoundedCornerShape(sudut.dp), color = warna) {
        Box(Modifier.size(ukuran.dp), contentAlignment = Alignment.Center) {
            Icon(painterResource(ikon), contentDescription = null, tint = warnaIkon)
        }
    }
}
