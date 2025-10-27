package com.example.appunidad02_43_2025.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase

class AlumnoDB(private val context: Context) {
    private val dbHelper: AlumnoDBHelper = AlumnoDBHelper(context)
    private lateinit var db: SQLiteDatabase
    private val LeerRegistro = arrayOf(
        DefinirTabla.Alumnos.ID,
        DefinirTabla.Alumnos.MATRICULA,
        DefinirTabla.Alumnos.NOMBRE,
        DefinirTabla.Alumnos.DOMICILIO,
        DefinirTabla.Alumnos.ESPECIALIDAD,
        DefinirTabla.Alumnos.FOTO
    )

    fun OpenDataBase() {
        db = dbHelper.writableDatabase
    }

    fun InsertarAlumno(alumnos: Alumno): Long {
        val value = ContentValues().apply {
            put(DefinirTabla.Alumnos.MATRICULA, alumnos.Matricula)
            put(DefinirTabla.Alumnos.NOMBRE, alumnos.Nombre)
            put(DefinirTabla.Alumnos.DOMICILIO, alumnos.Domicilio)
            put(DefinirTabla.Alumnos.ESPECIALIDAD, alumnos.Especialidad)
            put(DefinirTabla.Alumnos.FOTO, alumnos.Foto)
        }
        return db.insert(DefinirTabla.Alumnos.TABLA, null, value)
    }

    fun ActualizarAlumno(alumnos: Alumno, id: Int): Int {
        val value = ContentValues().apply {
            put(DefinirTabla.Alumnos.MATRICULA, alumnos.Matricula)
            put(DefinirTabla.Alumnos.NOMBRE, alumnos.Nombre)
            put(DefinirTabla.Alumnos.DOMICILIO, alumnos.Domicilio)
            put(DefinirTabla.Alumnos.ESPECIALIDAD, alumnos.Especialidad)
            put(DefinirTabla.Alumnos.FOTO, alumnos.Foto)
        }
        return db.update(
            DefinirTabla.Alumnos.TABLA, value, "${DefinirTabla.Alumnos.ID}=?",
            arrayOf(id.toString())
        )
    }

    fun BorrarAlumno(id: Int): Int {
        return db.delete(
            DefinirTabla.Alumnos.TABLA, "${DefinirTabla.Alumnos.ID}=?",
            arrayOf()
        )
    }

    fun MostrarAlumno(cursor: Cursor): Alumno {
        if (!cursor.isAfterLast) {
            return Alumno().apply {
                Id = cursor.getInt(0)
                Matricula = cursor.getString(1)
                Nombre = cursor.getString(2)
                Domicilio = cursor.getString(3)
                Especialidad = cursor.getString(4)
                Foto = cursor.getString(5)
            }
        }
        return Alumno()
    }

    fun GetAlumnos(matricula: String): Alumno {
        val db = dbHelper.readableDatabase
        val curso = db.query(
            DefinirTabla.Alumnos.TABLA, LeerRegistro,
            "${DefinirTabla.Alumnos.MATRICULA}=?",
            arrayOf(matricula.toString()), null, null, null
        )
        curso.moveToFirst()
        val alumno = MostrarAlumno(curso)
        curso.close()
        return alumno
    }

    fun LeerTodos(): ArrayList<Alumno> {
        val cursor = db.query(
            DefinirTabla.Alumnos.TABLA,
            LeerRegistro, null, null, null, null, null
        )
        val ListaAlumno = ArrayList<Alumno>()
        cursor.moveToFirst()
        while (!cursor.isAfterLast) {
            val alumno = MostrarAlumno(cursor)
            ListaAlumno.add(alumno)
            cursor.moveToNext()
        }
        cursor.close()
        return ListaAlumno
    }
    fun Close(){
        dbHelper.close()
    }
}