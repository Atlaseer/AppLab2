package com.example.lab2

//This file represents company objects from the firebase, turns json into objects
data class CompanyModel(
    var id: String? = "",
    var name: String? = "",
    var industry: String? = "",
    var city: String? = ""
)