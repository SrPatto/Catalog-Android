package com.saltto.catalog.ui.components

import android.widget.Toast
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext

@Composable
fun ConfirmationAlert(
    show: Boolean,
    onShowChange: (Boolean) -> Unit) {
    if (show) {
        val context = LocalContext.current
        AlertDialog(
        onDismissRequest = { onShowChange(false) },
        title = { Text("¿Seguro que quieres eliminar?") },
        text = { Text("Esta acción no se puede deshacer.") },
        confirmButton = {
            TextButton(onClick = {
                // Acción de confirmar
                Toast.makeText(context, "Elemento eliminado", Toast.LENGTH_SHORT).show()
                onShowChange(false)
            }) {
                Text("Sí")
            }
        },
        dismissButton = {

            TextButton(onClick = { onShowChange(false)  }) {
                Text("No")
            }
        }
    )
    }

}