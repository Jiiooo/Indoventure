package com.indoventure.indoventure.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.indoventure.indoventure.R

enum class Category(@StringRes val label: Int) {
    CULTURE(R.string.category_culture),
    NATURE(R.string.category_nature),
    BEACH(R.string.category_beach),
    RELIGIOUS(R.string.category_religious),
    SHOPPING(R.string.category_shopping),
    CULINARY(R.string.category_culinary),
    SPORT(R.string.category_sport),
    AMUSEMENT(R.string.category_amusement),
    LODGING(R.string.category_lodging),
}

data class Destination(
    val id: Int,
    val name: String,
    val category: Category,
    val location: String,
    val detail: String,
    @DrawableRes val photos: List<Int>,
    /** Perkiraan koordinat (lintang, bujur) untuk penanda peta. */
    val coordinates: Pair<Double, Double>,
)
