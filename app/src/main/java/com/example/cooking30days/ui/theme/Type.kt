
package com.example.cooking30days.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.cooking30days.R

private val MontserratBold = FontFamily(
    Font(R.font.montserrat_bold, FontWeight.Bold)
)

private val MontserratRegular = FontFamily(
    Font(R.font.montserrat_regular, FontWeight.Normal)
)

private val NameFont = FontFamily(
    Font(R.font.name, FontWeight.Normal)
)

private val DefaultTypography = Typography()

val Typography = DefaultTypography.copy(
    headlineMedium = DefaultTypography.headlineMedium.copy(
        fontFamily = NameFont
    ),
    titleLarge = DefaultTypography.titleLarge.copy(
        fontFamily = MontserratBold,
        fontWeight = FontWeight.Bold
    ),
    bodyMedium = DefaultTypography.bodyMedium.copy(
        fontFamily = MontserratRegular,
        fontWeight = FontWeight.Normal
    )
)
