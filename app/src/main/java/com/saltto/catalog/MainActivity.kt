package com.saltto.catalog

import android.content.Context
import android.database.Cursor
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.database.getStringOrNull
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
fun mainUI(modifier: Modifier = Modifier,){
    val context = LocalContext.current
    val aux = AuxSQLite(context)
    val db = aux.readableDatabase
    val query = "SELECT * FROM PRODUCTO LIMIT 1"
    val cursor: Cursor = db.rawQuery(query, null)
//    var dato = ""
//    while(cursor.moveToNext()){
//        dato = cursor.getString(1)
//    }

    val headers = listOf("", "ID", "Nombre", "Precio", "Descripcion")
    val data = mutableListOf<List<String>>()
    if (cursor.moveToFirst()) {
        do {
            val row = listOf(
                if (cursor.getStringOrNull(0) == null)
                    ""
                else
                    cursor.getString(0),
                cursor.getString(1),
                cursor.getString(2),
                if (cursor.getStringOrNull(3) == null)
                    ""
                else
                    cursor.getString(3)
            )
            data.add(row)
        } while (cursor.moveToNext())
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
                        val aux = AuxSQLite(context)
                        val db = aux.writableDatabase
                        val query = "INSERT INTO Producto (id, nombre, precio)" +
                                "VALUES (null, 'Chetos', 20)"
                        db.execSQL(query)
                        db.close()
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
fun mainUIPreview() {
    mainUI ()
}