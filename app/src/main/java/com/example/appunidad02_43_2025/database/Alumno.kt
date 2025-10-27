package com.example.appunidad02_43_2025.database

import java.io.Serializable

data class Alumno(
    var Id : Int=0,
    var Matricula : String = "",
    var Nombre : String = "",
    var Domicilio : String = "",
    var Especialidad : String = "",
    var Foto : String = ""
): Serializable
