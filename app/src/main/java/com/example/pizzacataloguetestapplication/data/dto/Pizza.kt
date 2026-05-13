package com.example.pizzacataloguetestapplication.data.dto

import androidx.annotation.Size

data class Pizza(
    val id: Int,
    val name: String,
    val description: String,
    val image_url: String,
    val variants: List<Variants>,
    val defaultSize: Char
)

data class Variants(
    val size: Char,
    val price: Double
)
