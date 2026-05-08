package com.example.kotlin30days.data

import com.example.kotlin30days.R
import com.example.kotlin30days.model.DayTip

object TipsRepository {
    val tips = listOf(
        DayTip(1, R.string.title1, R.string.tip1, R.drawable.kotlin_img1),
        DayTip(2, R.string.title2, R.string.tip2, R.drawable.kotlin_img2),
        DayTip(3, R.string.title3, R.string.tip3, R.drawable.kotlin_img3),
        DayTip(4, R.string.title4, R.string.tip4, R.drawable.kotlin_img4),
        DayTip(5, R.string.title5, R.string.tip5, R.drawable.kotlin_img5)
        
    )
}