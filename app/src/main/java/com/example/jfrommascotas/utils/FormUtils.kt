package com.example.jfrommascotas.utils

import com.example.jfrommascotas.model.Pet
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun foundErrors(name: String, owner: String, weight: String): Boolean {
    return name.isBlank() || owner.isBlank() || weight.toIntOrNull()?.let { it < 1 } != false
}

fun createPet(
    name: String,
    owner: String,
    weight: String,
    birthDate: Long?,
    species: String,
    notes: String
): Pet = Pet(name, owner, weight.toIntOrNull() ?: 0, birthDate, species, notes)

fun petFormatter(pet: Pet): String {
    val date = pet.birthDate?.let {
        SimpleDateFormat("dd/MM/yyyy", Locale("es", "MX")).format(Date(it))
    } ?: "No indicada"
    return """
        Nombre de la mascota: ${pet.name}
        Nombre del dueño: ${pet.owner}
        Peso: ${pet.weight} kg
        Fecha de nacimiento: $date
        Especie: ${pet.species}
        Señas particulares: ${pet.notes.ifBlank { "Sin señas particulares" }}
    """.trimIndent()
}
