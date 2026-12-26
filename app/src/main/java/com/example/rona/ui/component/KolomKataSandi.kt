package com.example.rona.ui.component

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.example.rona.R
import com.example.rona.ui.theme.RonaTheme

/** Kolom kata sandi dengan tombol mata untuk menampilkan isinya. */
@Composable
fun KolomKataSandi(
    nilai: String,
    onUbah: (String) -> Unit,
    modifier: Modifier = Modifier,
    kesalahan: String? = null,
    onSelesai: () -> Unit = {},
) {
    var terlihat by remember { mutableStateOf(false) }
    KolomTeks(
        label = stringResource(R.string.akun_kata_sandi),
        nilai = nilai,
        onUbah = onUbah,
        contoh = stringResource(R.string.akun_kata_sandi_contoh),
        modifier = modifier,
        kesalahan = kesalahan,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(onDone = {
            defaultKeyboardAction(ImeAction.Done)
            onSelesai()
        }),
        visualTransformation = if (terlihat) VisualTransformation.None
        else PasswordVisualTransformation(),
        ikonAkhir = {
            IconButton(onClick = { terlihat = !terlihat }) {
                Icon(
                    painterResource(if (terlihat) R.drawable.ic_eye_off else R.drawable.ic_eye),
                    contentDescription = stringResource(
                        if (terlihat) R.string.akun_sembunyikan_sandi
                        else R.string.akun_tampilkan_sandi
                    ),
                    tint = Color.Unspecified
                )
            }
        }
    )
}

@Preview(showBackground = true, widthDp = 390)
@Composable
private fun KolomKataSandiPreview() {
    RonaTheme { KolomKataSandi(nilai = "", onUbah = {}) }
}
