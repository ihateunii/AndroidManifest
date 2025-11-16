package com.example.doannhom.models

enum class RoomType(val displayName: String, val priceMultiplier: Double) {
    SINGLE("Single Room (1 người)", 1.0),
    DOUBLE("Double Room (2 người)", 1.3),
    TWIN("Twin Room (2 giường)", 1.4),
    TRIPLE("Triple Room (3 người)", 1.6),
    QUAD("Quad Room (4 người)", 2.0)
}
