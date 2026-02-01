package com.example.mvvm_peteros

import androidx.annotation.DrawableRes

data class FoodItem(
    val name: String,
    val price: Double,
    @DrawableRes val imageRes: Int? = null
) {
    fun formattedPrice(): String = "$${"%.2f".format(price)}"
}