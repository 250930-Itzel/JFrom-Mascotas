package com.example.jfrommascotas.utils

import com.example.jfrommascotas.model.Pet

fun foundErrors(name: String, species: String, weight: String): Boolean {
    return name.isBlank() || species.isBlank() ||
        weight.toFloatOrNull()?.let { it <= 0f } != false
}

fun createPet(
    name: String,
    species: String,
    breed: String,
    birthDate: Long,
    weight: String,
    notes: String
): Pet = Pet(name, species, breed, birthDate, weight, notes)
