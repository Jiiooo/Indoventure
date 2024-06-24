package com.indoventure.indoventure.data.model

data class Destinasi(
    val id : Int,
    val name : String,
    val detail : String,
    val kategori : String,
    val lokasi : String,
    val photos: List<Int>,
)
