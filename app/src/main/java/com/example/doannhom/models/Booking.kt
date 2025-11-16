package com.example.doannhom.models

data class Booking(
    val id: String = System.currentTimeMillis().toString(),
    var hotelName: String,
    var roomType: RoomType,
    var guestName: String,
    var phone: String,
    var nights: Int,
    var totalPrice: Double
)
