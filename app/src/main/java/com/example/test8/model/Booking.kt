package com.example.test8.model

data class Booking (
    val id: Int,
    val name: String,
    val ic: String,
    val email: String,
    val phone: String,
    val venue: String,
    val type: String,
    val addOn: Boolean,
    val safety: Boolean = false
)