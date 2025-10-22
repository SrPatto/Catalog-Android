package com.saltto.catalog.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DeleteButton(element: List<String>){
    var show by remember { mutableStateOf(false) }
    val onClick = ConfirmationAlert(show = show, onShowChange = { newValue ->
        show = newValue})

    IconButton(
        modifier = Modifier
            .width(54.dp)
            .padding(4.dp),
        onClick = {
            show = true
            onClick
        }) {
        Icon(
            imageVector = Icons.Default.Delete,
            contentDescription = "Eliminar"
        )
    }
}