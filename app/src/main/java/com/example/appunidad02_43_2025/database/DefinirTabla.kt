package com.example.appunidad02_43_2025.database

import android.provider.BaseColumns

class DefinirTabla {
    object Alumnos : BaseColumns{
        const val TABLA = "Alumnos"
        const val ID = "Id"
        const val MATRICULA = "Mactricula"
        const val NOMBRE = "Nombre"
        const val DOMICILIO = "Domicilio"
         const val ESPECIALIDAD = "Especialidad"
        const val  FOTO = "Foto"
    }
}