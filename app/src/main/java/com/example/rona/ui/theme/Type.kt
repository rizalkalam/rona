package com.example.rona.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.rona.R

@OptIn(ExperimentalTextApi::class)
private fun jakarta(weight: FontWeight) = Font(
    resId = R.font.plus_jakarta_sans,
    weight = weight,
    variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight))
)

val PlusJakartaSans = FontFamily(
    jakarta(FontWeight.Medium),
    jakarta(FontWeight.SemiBold),
    jakarta(FontWeight.Bold),
    jakarta(FontWeight.ExtraBold),
)

private fun gaya(size: Int, lineHeight: Int, weight: FontWeight) = TextStyle(
    fontFamily = PlusJakartaSans,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    lineHeightStyle = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None)
)

val Typography = Typography(
    headlineLarge = gaya(32, 36, FontWeight.ExtraBold).copy(letterSpacing = (-0.04).em),
    headlineMedium = gaya(30, 34, FontWeight.ExtraBold).copy(letterSpacing = (-0.04).em),
    headlineSmall = gaya(25, 36, FontWeight.ExtraBold),
    titleLarge = gaya(23, 33, FontWeight.ExtraBold),
    titleMedium = gaya(17, 24, FontWeight.ExtraBold),
    titleSmall = gaya(14, 20, FontWeight.Bold),
    bodyLarge = gaya(14, 20, FontWeight.Medium),
    bodyMedium = gaya(13, 18, FontWeight.Medium),
    bodySmall = gaya(12, 17, FontWeight.Medium),
    labelLarge = gaya(14, 20, FontWeight.Bold),
    labelMedium = gaya(11, 16, FontWeight.ExtraBold),
    labelSmall = gaya(10, 14, FontWeight.SemiBold),
)
