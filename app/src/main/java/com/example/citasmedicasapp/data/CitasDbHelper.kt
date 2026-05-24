package com.example.citasmedicasapp.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class CitasDbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "citas_medicas.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_CITAS = "citas"
        private const val COLUMN_ID = "id"
        private const val COLUMN_NOMBRE = "nombre"
        private const val COLUMN_TELEFONO = "telefono"
        private const val COLUMN_FECHA = "fecha"
        private const val COLUMN_HORA = "hora"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val crearTabla = """
            CREATE TABLE $TABLE_CITAS (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NOMBRE TEXT NOT NULL,
                $COLUMN_TELEFONO TEXT NOT NULL,
                $COLUMN_FECHA TEXT NOT NULL,
                $COLUMN_HORA TEXT NOT NULL
            )
        """.trimIndent()

        db.execSQL(crearTabla)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CITAS")
        onCreate(db)
    }

    fun insertarCita(cita: Cita): Long {
        val db = writableDatabase

        val valores = ContentValues().apply {
            put(COLUMN_NOMBRE, cita.nombre)
            put(COLUMN_TELEFONO, cita.telefono)
            put(COLUMN_FECHA, cita.fecha)
            put(COLUMN_HORA, cita.hora)
        }

        return db.insert(TABLE_CITAS, null, valores)
    }

    fun obtenerCitas(): List<Cita> {
        val listaCitas = mutableListOf<Cita>()
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_CITAS ORDER BY $COLUMN_ID DESC",
            null
        )

        if (cursor.moveToFirst()) {
            do {
                val cita = Cita(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)),
                    telefono = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TELEFONO)),
                    fecha = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA)),
                    hora = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HORA))
                )

                listaCitas.add(cita)
            } while (cursor.moveToNext())
        }

        cursor.close()
        return listaCitas
    }

    fun obtenerCitaPorId(id: Int): Cita? {
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_CITAS WHERE $COLUMN_ID = ?",
            arrayOf(id.toString())
        )

        var cita: Cita? = null

        if (cursor.moveToFirst()) {
            cita = Cita(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)),
                telefono = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TELEFONO)),
                fecha = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA)),
                hora = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HORA))
            )
        }

        cursor.close()
        return cita
    }

    fun actualizarCita(cita: Cita): Int {
        val db = writableDatabase

        val valores = ContentValues().apply {
            put(COLUMN_NOMBRE, cita.nombre)
            put(COLUMN_TELEFONO, cita.telefono)
            put(COLUMN_FECHA, cita.fecha)
            put(COLUMN_HORA, cita.hora)
        }

        return db.update(
            TABLE_CITAS,
            valores,
            "$COLUMN_ID = ?",
            arrayOf(cita.id.toString())
        )
    }

    fun eliminarCita(id: Int): Int {
        val db = writableDatabase

        return db.delete(
            TABLE_CITAS,
            "$COLUMN_ID = ?",
            arrayOf(id.toString())
        )
    }
}