package com.example.appunidad02_43_2025.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase

class AlumnoDB (private val context : Context) {

    private val dbHelper : AlumnoDBHelper = AlumnoDBHelper(context)
    private lateinit var db: SQLiteDatabase
    private val leerRegistro = arrayOf(
        DefinirTabla.Alumnos.ID,
        DefinirTabla.Alumnos.MATRICULA,
        DefinirTabla.Alumnos.NOMBRE,
        DefinirTabla.Alumnos.DOMICILIO,
        DefinirTabla.Alumnos.ESPECIALIDAD,
        DefinirTabla.Alumnos.FOTO
    )

    fun openDataBase (){
        db = dbHelper.writableDatabase
    }

    fun insertAlumno (alumno : Alumno): Long{
        val value = ContentValues().apply {
            put(DefinirTabla.Alumnos.MATRICULA, alumno.matricula)
            put(DefinirTabla.Alumnos.NOMBRE, alumno.nombre)
            put(DefinirTabla.Alumnos.DOMICILIO, alumno.domicilio)
            put(DefinirTabla.Alumnos.ESPECIALIDAD, alumno.especialidad)
            put(DefinirTabla.Alumnos.FOTO, alumno.foto)
        }
        return db.insert(DefinirTabla.Alumnos.TABLA,null, value)

    }

    fun actualizarAlumno(alumno: Alumno, id: Int): Int {
        val value = ContentValues().apply {
            put(DefinirTabla.Alumnos.MATRICULA, alumno.matricula)
            put(DefinirTabla.Alumnos.NOMBRE, alumno.nombre)
            put(DefinirTabla.Alumnos.DOMICILIO, alumno.domicilio)
            put(DefinirTabla.Alumnos.ESPECIALIDAD, alumno.especialidad)
            put(DefinirTabla.Alumnos.FOTO, alumno.foto)
        }

        return db.update(DefinirTabla.Alumnos.TABLA, value, "${DefinirTabla.Alumnos.ID} = ?",
            arrayOf(id.toString())
        )

    }


    fun borrarAlumno (id : Int) : Int {
        return db.delete(DefinirTabla.Alumnos.TABLA, "${DefinirTabla.Alumnos.ID} = ?", arrayOf(id.toString()))
    }

    fun mostrarAlumno(cursor: Cursor): Alumno{
        if (!cursor.isAfterLast && cursor.count>0) {
            return Alumno().apply {
                id = cursor.getInt(0)
                matricula = cursor.getString(1)
                nombre = cursor.getString(2)
                domicilio = cursor.getString(3)
                especialidad = cursor.getString(4)
                foto = cursor.getString(5)
            }
        }
        return Alumno()
    }


    fun getAlumno(matricula: String): Alumno {
        val db = dbHelper.readableDatabase
        val curso = db.query(DefinirTabla.Alumnos.TABLA,leerRegistro,
            "${DefinirTabla.Alumnos.MATRICULA} = ?",
            arrayOf(matricula), null,null,null)
        curso.moveToFirst()
        val alumno = mostrarAlumno(curso);

        curso.close()
        return alumno
    }


    fun leerTodos() : ArrayList<Alumno>{
        val cursor = db.query(
            DefinirTabla.Alumnos.TABLA,
            leerRegistro, null , null, null, null, null
        )
        val listaAlumno = ArrayList<Alumno>()
        cursor.moveToFirst()
        while (!cursor.isAfterLast){
            val alumno = mostrarAlumno(cursor)
            listaAlumno.add(alumno)
            cursor.moveToNext()
        }
        cursor.close()
        return listaAlumno
    }

    fun close (){ dbHelper.close() }
}