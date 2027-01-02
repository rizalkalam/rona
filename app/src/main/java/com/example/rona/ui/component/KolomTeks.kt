package com.example.rona.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rona.ui.theme.RonaTheme

/** Kolom isian satu baris dengan label di atasnya dan [keterangan] atau pesan [kesalahan] di bawahnya. */
@Composable
fun KolomTeks(
    label: String,
    nilai: String,
    onUbah: (String) -> Unit,
    contoh: String,
    modifier: Modifier = Modifier,
    kesalahan: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    ikonAkhir: (@Composable () -> Unit)? = null,
    keterangan: String? = null,
    hanyaBaca: Boolean = false,
) {
    val interaksi = remember { MutableInteractionSource() }
    val fokus by interaksi.collectIsFocusedAsState()
    val warnaGaris = when {
        kesalahan != null -> MaterialTheme.colorScheme.error
        fokus -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.outlineVariant
    }

    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        // BasicTextField, karena kolom Material minimal 56 dp dan lebih tinggi dari Figma
        BasicTextField(
            value = nilai,
            onValueChange = onUbah,
            singleLine = true,
            readOnly = hanyaBaca,
            interactionSource = interaksi,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            visualTransformation = visualTransformation,
            textStyle = MaterialTheme.typography.bodyMedium.copy(
                color = if (hanyaBaca) MaterialTheme.colorScheme.onSurfaceVariant
                else MaterialTheme.colorScheme.onSurface
            ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription = label
                    if (kesalahan != null) error(kesalahan)
                },
            decorationBox = { isian ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .background(
                            if (hanyaBaca) MaterialTheme.colorScheme.surfaceVariant
                            else MaterialTheme.colorScheme.surfaceContainer,
                            MaterialTheme.shapes.medium
                        )
                        .border(1.dp, warnaGaris, MaterialTheme.shapes.medium)
                        .padding(start = 13.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.weight(1f).padding(end = 13.dp)) {
                        if (nilai.isEmpty()) {
                            Text(
                                text = contoh,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        isian()
                    }
                    ikonAkhir?.invoke()
                }
            }
        )
        val pesan = kesalahan ?: keterangan
        if (pesan != null) {
            Text(
                text = pesan,
                style = MaterialTheme.typography.bodySmall,
                color = if (kesalahan != null) MaterialTheme.colorScheme.error
                else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390)
@Composable
private fun KolomTeksPreview() {
    RonaTheme {
        KolomTeks(label = "Email", nilai = "", onUbah = {}, contoh = "nama@email.com")
    }
}
