package com.example.kotlin30days.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class DayTip(
    val dayNumber: Int,
    @StringRes val titleRes: Int,
    @StringRes val tipRes: Int,
    @DrawableRes val imageRes: Int
)