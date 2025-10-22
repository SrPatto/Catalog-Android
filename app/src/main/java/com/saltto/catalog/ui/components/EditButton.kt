package com.saltto.catalog.ui.components

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun EditButton(element: List<String>){
    val context = LocalContext.current
    IconButton(
        modifier = Modifier
            .width(54.dp)
            .padding(4.dp),
        onClick = {
            Toast.makeText(context, "Elemento ${element.get(0)} editado", Toast.LENGTH_SHORT).show()
        }) {
        Icon(
            imageVector = Icons.Default.Edit,
            contentDescription = "Editar"
        )
    }
}