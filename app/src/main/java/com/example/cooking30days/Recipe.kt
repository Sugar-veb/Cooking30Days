
package com.example.cooking30days

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Recipe(
    val day: Int,
    @StringRes val titleRes: Int,
    @DrawableRes val imageRes: Int,
    @StringRes val descriptionRes: Int
)
