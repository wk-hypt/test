package com.example.test8.data

import com.example.test8.model.Booking

object BookingData {
    val venues = listOf("Main Sports Complex", "Badminton Hall A", "Gymnasium Studio")
    val types = listOf("Badminton Racket Set", "Basketball Kit", "Table Tennis Set")

    val data = mutableListOf<Booking>()

    fun getAllData(): List<Booking>{
        return data
    }

    fun getDataById(id:Int): Booking?{
        for (b in data){
            if (b.id == id){
                return b
            }
        }
        return null
    }

    fun addData(new: Booking){
        data.add(new)
    }
}