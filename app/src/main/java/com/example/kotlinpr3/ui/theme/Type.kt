package com.example.kotlinpr3.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.kotlinpr3.R

val Montserrat = FontFamily(
    Font(R.font.montserrat_regular, FontWeight.Normal),
    Font(R.font.montserrat_medium, FontWeight.Medium),
    Font(R.font.montserrat_bold, FontWeight.Bold)
)

private val BaseTypography = Typography()

val AppTypography = Typography(
    displayLarge = BaseTypography.displayLarge.copy(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        lineHeight = 44.sp
    ),
    displayMedium = BaseTypography.displayMedium.copy(fontFamily = Montserrat),
    displaySmall = BaseTypography.displaySmall.copy(fontFamily = Montserrat),
    headlineLarge = BaseTypography.headlineLarge.copy(fontFamily = Montserrat, fontWeight = FontWeight.Bold),
    headlineMedium = BaseTypography.headlineMedium.copy(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 32.sp
    ),
    headlineSmall = BaseTypography.headlineSmall.copy(fontFamily = Montserrat, fontWeight = FontWeight.Medium),
    titleLarge = BaseTypography.titleLarge.copy(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleMedium = BaseTypography.titleMedium.copy(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    titleSmall = BaseTypography.titleSmall.copy(fontFamily = Montserrat, fontWeight = FontWeight.Medium),
    bodyLarge = BaseTypography.bodyLarge.copy(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = BaseTypography.bodyMedium.copy(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodySmall = BaseTypography.bodySmall.copy(fontFamily = Montserrat),
    labelLarge = BaseTypography.labelLarge.copy(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = BaseTypography.labelMedium.copy(fontFamily = Montserrat),
    labelSmall = BaseTypography.labelSmall.copy(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)
