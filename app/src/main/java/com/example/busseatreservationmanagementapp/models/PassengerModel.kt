package com.example.busseatreservationmanagementapp.models

data class Passenger(
    var id: String? = "",
    var name: String? = "",
    var age: String? = "",
    var phone: String? = "",
    var gender: String? = "",
    var nationality: String? = "",
    var date_of_traveling: String? = "",
    var imageUrl: String? = ""
)