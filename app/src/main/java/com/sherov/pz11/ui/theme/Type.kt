package com.sherov.pz11.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.sherov.pz11.R

// Шрифт Montserrat не входит в стандартные: файлы лежат в res/font
val Montserrat = FontFamily(
    Font(R.font.montserrat_regular, FontWeight.Normal),
    Font(R.font.montserrat_semibold, FontWeight.SemiBold),
    Font(R.font.montserrat_bold, FontWeight.Bold)
)

private val base = Typography()

// Все стили, которые есть на экране, переведены на Montserrat
val Typography = Typography(
    headlineLarge = base.headlineLarge.copy(fontFamily = Montserrat, fontWeight = FontWeight.Bold, fontSize = 30.sp),
    titleMedium = base.titleMedium.copy(fontFamily = Montserrat, fontWeight = FontWeight.SemiBold),
    bodyLarge = base.bodyLarge.copy(fontFamily = Montserrat),
    bodySmall = base.bodySmall.copy(fontFamily = Montserrat),
    labelLarge = base.labelLarge.copy(fontFamily = Montserrat, fontWeight = FontWeight.SemiBold),
    labelMedium = base.labelMedium.copy(fontFamily = Montserrat)
)
