package com.example.jfrommascotas.model

data class Pet(
    val name: String,
    val owner: String,
    val weight: Int,
    val birthDate: Long?,
    val species: String,
    val notes: String
)
