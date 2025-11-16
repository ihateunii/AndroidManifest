package com.example.doannhom.models

data class Hotel(
    val id: String = System.currentTimeMillis().toString(),
    var name: String,
    var price: Double,
    var desc: String,
    var maxGuests: Int,
    var image: Int = 0
)
