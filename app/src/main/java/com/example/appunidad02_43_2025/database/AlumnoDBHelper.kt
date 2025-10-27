package com.example.appunidad02_43_2025.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AlumnoDBHelper(context: Context): SQLiteOpenHelper(context,DATABASE_NAME,null,DATABASE_VERSION) {
    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(SQL_CREATE_ALUMNO)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        db?.execSQL(SQL_DELETE_ALUMNO)
        db?.execSQL(SQL_CREATE_ALUMNO)
    }

    companion object{
        private const val DATABASE_NAME = "Sistemas"
        private const val DATABASE_VERSION = 1
        private const val INTEGER_TYPE = " INTEGRER"
        private const val TEXT_TYPE = " TEXT"
        private const val COMA = " ,"
        private const val SQL_CREATE_ALUMNO = " create table " + DefinirTabla.Alumnos.TABLA + "(${DefinirTabla.Alumnos.ID} INTEGER PRYMARY KEY, " +
                "${DefinirTabla.Alumnos.MATRICULA} $TEXT_TYPE $COMA" +
                "${DefinirTabla.Alumnos.NOMBRE} $TEXT_TYPE $COMA" +
                "${DefinirTabla.Alumnos.DOMICILIO} $TEXT_TYPE $COMA" +
                "${DefinirTabla.Alumnos.ESPECIALIDAD} $TEXT_TYPE $COMA" +
                "${DefinirTabla.Alumnos.FOTO} $TEXT_TYPE)"

        private const val SQL_DELETE_ALUMNO = "Drop table if exixst ${DefinirTabla.Alumnos.TABLA}"
    }
}