package com.saltto.catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saltto.catalog.ui.theme.CatalogTheme
import com.saltto.catalog.ui.components.ScrollableTable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CatalogTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    mainUI(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun mainUI(modifier: Modifier = Modifier){
    val headers = listOf("", "ID", "Name", "Age", "City", "Country", "Status")
    val data = List(25) { index ->
        listOf(
            (index + 1).toString(),
            "User $index",
            (20 + index).toString(),
            "City $index",
            "Country $index",
            if (index % 2 == 0) "Active" else "Inactive"
        )
    }
    var search by remember { mutableStateOf("") }

    Column (modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally){
        Column (modifier = Modifier
            .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally){

            Text(text = "Catalogo",
                modifier = Modifier.padding(16.dp),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold)

            Row {
                Button(modifier = Modifier.weight(10f),
                    onClick = {

                }) {
                    Text(text = "Añadir producto")
                }
            }
            Row (modifier = Modifier.padding(4.dp),
                verticalAlignment = Alignment.CenterVertically){
//                Text(text = "Buscar producto: ",
//                    modifier = Modifier.padding(4.dp),)
                Icon(
                    modifier = Modifier
                        .padding(8.dp),
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar"
                )
                OutlinedTextField(
                    modifier = Modifier.padding(4.dp),
                    value = search,
                    onValueChange = { newSearch -> search = newSearch},
                    label = { Text(text = "Buscar producto")})
            }
            ScrollableTable(modifier, headers, data)
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    mainUI ()
}