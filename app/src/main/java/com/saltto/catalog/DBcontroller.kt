package com.saltto.catalog

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AuxSQLite(context: Context,): SQLiteOpenHelper(context, "MiBD", null, 1){
    override fun onCreate(db: SQLiteDatabase?) {
        val query = "CREATE TABLE Producto (\n" +
                "\tid INTEGER PRIMARY KEY AUTOINCREMENT, \n" +
                "\tnombre TEXT NOT NULL, \n" +
                "\tprecio DOUBLE NOT NULL, \n" +
                "\tdescripcion TEXT\n" +
                ")"
        db?.execSQL(query)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        TODO("Not yet implemented")
    }

}