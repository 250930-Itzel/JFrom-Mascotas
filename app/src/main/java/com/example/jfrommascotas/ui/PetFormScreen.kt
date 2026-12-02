package com.example.jfrommascotas.ui

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.jfrommascotas.model.Pet
import com.example.jfrommascotas.ui.components.PetTextField
import com.example.jfrommascotas.utils.createPet
import com.example.jfrommascotas.utils.foundErrors
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetFormScreen(onRegister: (Pet) -> Unit) {
    var name by remember { mutableStateOf("") }
    var species by remember { mutableStateOf("") }
    var breed by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var birthDate by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var triedToRegister by remember { mutableStateOf(false) }
    var registered by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val notesLimit = 120
    val dateText = remember(birthDate) {
        SimpleDateFormat("dd/MM/yyyy", Locale("es", "MX")).format(birthDate)
    }
    val hasErrors = foundErrors(name, species, weight)

    fun submit() {
        triedToRegister = true
        if (!hasErrors) {
            onRegister(createPet(name.trim(), species.trim(), breed.trim(), birthDate, weight, notes.trim()))
            registered = true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("JFrom Mascotas", fontWeight = FontWeight.Bold) },
                actions = { TextButton(onClick = { submit() }) { Text("Registrar") } }
            )
        },
        bottomBar = {
            Surface(shadowElevation = 8.dp) {
                Button(
                    onClick = { submit() },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                    enabled = !registered
                ) { Text("Registrar mascota") }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding)
                .verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(Icons.Default.Pets, contentDescription = null, tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(38.dp).align(Alignment.CenterHorizontally))
            Text("Registro de mascota", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Completa la información de tu compañero. Los campos con * son obligatorios.",
                style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

            PetTextField(value = name, onValueChange = { name = it }, label = "Nombre de la mascota *",
                maxLength = 30, isError = triedToRegister && name.isBlank(),
                supportingText = if (triedToRegister && name.isBlank()) "Escribe el nombre de la mascota" else null)
            PetTextField(value = species, onValueChange = { species = it }, label = "Especie *",
                maxLength = 30, isError = triedToRegister && species.isBlank(),
                supportingText = if (triedToRegister && species.isBlank()) "Indica la especie" else null)
            PetTextField(value = breed, onValueChange = { breed = it }, label = "Raza", maxLength = 30)

            OutlinedButton(
                onClick = {
                    val calendar = Calendar.getInstance().apply { timeInMillis = birthDate }
                    DatePickerDialog(context, { _, year, month, day ->
                        val selected = Calendar.getInstance().apply {
                            set(year, month, day, 12, 0, 0)
                            set(Calendar.MILLISECOND, 0)
                        }
                        birthDate = selected.timeInMillis
                    }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Fecha de nacimiento: $dateText") }

            PetTextField(value = weight, onValueChange = { weight = it }, label = "Peso en kg *",
                maxLength = 6, keyboardType = KeyboardType.Decimal,
                isError = triedToRegister && (weight.toFloatOrNull()?.let { it <= 0f } != false),
                supportingText = if (triedToRegister && (weight.toFloatOrNull()?.let { it <= 0f } != false))
                    "Ingresa un peso mayor que cero" else null)
            PetTextField(value = notes, onValueChange = { notes = it }, label = "Notas adicionales",
                maxLength = notesLimit, singleLine = false, modifier = Modifier.heightIn(min = 110.dp))
            Text("${notes.length}/$notesLimit caracteres", style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.align(Alignment.End), color = MaterialTheme.colorScheme.onSurfaceVariant)

            if (triedToRegister && hasErrors) {
                Text("Revisa los campos obligatorios antes de registrar.",
                    color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
            if (registered) {
                Text("¡Mascota registrada correctamente! Revisa Logcat con el filtro JFromMascotas.",
                    color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
