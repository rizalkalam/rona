package com.example.rona.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.R
import com.example.rona.ui.theme.RonaTheme

/** Kolom pencarian dengan ikon kaca pembesar. */
@Composable
fun KolomCari(
    nilai: String,
    onUbah: (String) -> Unit,
    contoh: String,
    modifier: Modifier = Modifier,
) {
    val fokus = LocalFocusManager.current
    val interaksi = remember { MutableInteractionSource() }
    val aktif by interaksi.collectIsFocusedAsState()
    val warnaGaris = if (aktif) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.outlineVariant

    BasicTextField(
        value = nilai,
        onValueChange = onUbah,
        singleLine = true,
        interactionSource = interaksi,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { fokus.clearFocus() }),
        textStyle = MaterialTheme.typography.bodyMedium.copy(
            color = MaterialTheme.colorScheme.onSurface
        ),
        cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
        modifier = modifier.fillMaxWidth().semantics { contentDescription = contoh },
        decorationBox = { isian ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp)
                    .background(
                        MaterialTheme.colorScheme.surfaceContainer,
                        MaterialTheme.shapes.medium
                    )
                    .border(1.dp, warnaGaris, MaterialTheme.shapes.medium)
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    painterResource(R.drawable.ic_cari),
                    contentDescription = null,
                    tint = Color.Unspecified
                )
                Box(Modifier.weight(1f)) {
                    if (nilai.isEmpty()) {
                        Text(
                            text = contoh,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    isian()
                }
            }
        }
    )
}

@Preview(showBackground = true, widthDp = 390)
@Composable
private fun KolomCariPreview() {
    RonaTheme { KolomCari(nilai = "", onUbah = {}, contoh = "Cari topik kesehatan") }
}
