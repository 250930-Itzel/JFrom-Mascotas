package com.example.jfrommascotas.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.jfrommascotas.R
import com.example.jfrommascotas.model.Pet
import com.example.jfrommascotas.ui.components.PetTextField
import com.example.jfrommascotas.utils.createPet
import com.example.jfrommascotas.utils.foundErrors
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PetFormScreen(onRegister: (Pet) -> Unit) {
    var name by remember { mutableStateOf("") }
    var owner by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf<Long?>(null) }
    var notes by remember { mutableStateOf("") }
    var species by remember { mutableStateOf("Perro") }
    var speciesExpanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    var agree by remember { mutableStateOf(false) }
    var inProgress by remember { mutableStateOf(false) }
    var dialogMessage by remember { mutableStateOf("") }
    var saved by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()
    val notesLimit = integerResource(R.integer.notes_max_length)
    val nameLimit = integerResource(R.integer.pet_name_max_length)
    val dateText = birthDate?.let {
        SimpleDateFormat("dd/MM/yyyy", Locale("es", "MX")).format(Date(it))
    } ?: ""
    val keyboardVisible = WindowInsets.isImeVisible

    fun register() {
        focusManager.clearFocus()
        if (inProgress || !agree) return
        inProgress = true
        scope.launch {
            delay(350)
            if (foundErrors(name, owner, weight)) {
                dialogMessage = "Formulario incompleto. Revisa el nombre de la mascota, el nombre del dueño y el peso (mínimo 1 kg)."
                saved = false
            } else {
                val pet = createPet(name.trim(), owner.trim(), weight, birthDate, species, notes.trim())
                onRegister(pet)
                dialogMessage = buildString {
                    appendLine("Nombre de la mascota: ${pet.name}")
                    appendLine("Nombre del dueño: ${pet.owner}")
                    appendLine("Peso: ${pet.weight} kg")
                    appendLine("Fecha de nacimiento: ${dateText.ifBlank { "No indicada" }}")
                    appendLine("Especie: ${pet.species}")
                    append("Señas particulares: ${pet.notes.ifBlank { "Sin señas particulares" }}")
                }
                saved = true
            }
            inProgress = false
        }
    }

    fun clearForm() {
        name = ""
        owner = ""
        weight = ""
        birthDate = null
        notes = ""
        species = "Perro"
        agree = false
        saved = false
    }

    Scaffold { padding ->
        Box(Modifier.fillMaxSize().padding(padding).statusBarsPadding()) {
            Column(
                Modifier.fillMaxSize().padding(horizontal = 20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "Registro de mascota",
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Button(
                        onClick = { register() },
                        modifier = Modifier.alpha(if (keyboardVisible) 1f else 0f),
                        enabled = agree && !inProgress
                    ) {
                        Icon(Icons.Default.Check, contentDescription = "Registrar")
                    }
                }

                Column(
                    Modifier.weight(1f).imePadding().verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    PetTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = "Nombre de la mascota:",
                        maxLength = nameLimit,
                        leadingIcon = { Icon(Icons.Default.Pets, contentDescription = null) }
                    )
                    PetTextField(
                        value = owner,
                        onValueChange = { owner = it },
                        label = "Nombre del dueño:",
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) }
                    )

                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PetTextField(
                            value = weight,
                            onValueChange = { weight = it },
                            label = "Peso (kg):",
                            modifier = Modifier.weight(0.42f),
                            maxLength = 3,
                            keyboardType = KeyboardType.Number,
                            leadingIcon = { Text("kg") }
                        )
                        OutlinedButton(
                            onClick = { showDatePicker = true },
                            modifier = Modifier.weight(0.58f).height(56.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Icon(Icons.Default.CalendarToday, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(dateText.ifBlank { "Fecha de nacimiento" }, maxLines = 2)
                        }
                    }

                    ExposedDropdownMenuBox(
                        expanded = speciesExpanded,
                        onExpandedChange = { speciesExpanded = !speciesExpanded },
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                    ) {
                        OutlinedTextField(
                            value = species,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Especie:") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = speciesExpanded) },
                            modifier = Modifier.fillMaxWidth().menuAnchor()
                        )
                        ExposedDropdownMenu(
                            expanded = speciesExpanded,
                            onDismissRequest = { speciesExpanded = false }
                        ) {
                            listOf("Perro", "Gato", "Otro").forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option) },
                                    onClick = {
                                        species = option
                                        speciesExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    PetTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = "Señas particulares:",
                        maxLength = notesLimit,
                        singleLine = false,
                        modifier = Modifier.heightIn(min = 100.dp)
                    )
                    Text(
                        "${notes.length}/$notesLimit",
                        modifier = Modifier.align(Alignment.End),
                        style = MaterialTheme.typography.labelSmall
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "Acepto el aviso de privacidad",
                            modifier = Modifier.weight(1f).clickable { agree = !agree }
                        )
                        Checkbox(checked = agree, onCheckedChange = { agree = it })
                    }
                    Button(
                        onClick = { register() },
                        modifier = Modifier.fillMaxWidth().alpha(if (keyboardVisible) 0f else 1f),
                        enabled = agree && !inProgress
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Registrar")
                    }
                    Spacer(Modifier.height(18.dp))
                }
            }

            if (inProgress) {
                Box(
                    Modifier.fillMaxSize()
                        .background(MaterialTheme.colorScheme.scrim.copy(alpha = 0.28f))
                        .clickable(interactionSource = null, indication = null) {},
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }

    if (showDatePicker) {
        val pickerState = rememberDatePickerState(initialSelectedDateMillis = birthDate)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    birthDate = pickerState.selectedDateMillis
                    showDatePicker = false
                }) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancelar") }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }

    if (dialogMessage.isNotBlank()) {
        AlertDialog(
            onDismissRequest = { dialogMessage = "" },
            title = { Text(if (saved) "Datos recolectados" else "Registro de mascota") },
            text = { Text(dialogMessage) },
            confirmButton = {
                TextButton(onClick = {
                    dialogMessage = ""
                    if (saved) clearForm()
                }) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { dialogMessage = "" }) { Text("Cancelar") }
            }
        )
    }
}
