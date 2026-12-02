package com.example.jfrommascotas

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.jfrommascotas.model.Pet
import com.example.jfrommascotas.ui.PetFormScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    PetFormScreen(
                        onRegister = { pet: Pet ->
                            Log.i("JFromMascotas", "Mascota registrada: $pet")
                        }
                    )
                }
            }
        }
    }
}
