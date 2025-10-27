package com.example.appunidad02_43_2025

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import com.example.appunidad02_43_2025.database.AlumnoDB
import com.example.appunidad02_43_2025.database.Alumno


class AlumnosFragment : Fragment() {
    private lateinit var btnGuardar : Button
    private lateinit var btnBorrar : Button
    private lateinit var btnBuscar : Button
    private lateinit var btnLimpiar : Button

    private lateinit var txtMatricula : EditText
    private lateinit var txtNombre : EditText
    private lateinit var txtDomicilio : EditText
    private lateinit var txtEspecialidad : EditText

    private lateinit var imgFoto : ImageView

    private lateinit var db: AlumnoDB

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_alumnos, container, false)
        IniciarComponentes(view)
        EventosClick()
        return view
    }

    fun IniciarComponentes(view: View){
        btnGuardar = view.findViewById(R.id.btnGuardar)
        btnBorrar = view.findViewById(R.id.btnBorrar)
        btnBuscar = view.findViewById(R.id.btnBuscar)
        btnLimpiar = view.findViewById(R.id.btnLimpiar)

        txtNombre = view.findViewById(R.id.txtNombre)
        txtMatricula = view.findViewById(R.id.txtMatricula)
        txtDomicilio = view.findViewById(R.id.txtDomicilio)
        txtEspecialidad = view.findViewById(R.id.txtEspecialidad)
        imgFoto = view.findViewById(R.id.imgAlumno)
    }

    fun EventosClick(){
//boton de guardar
        btnGuardar.setOnClickListener {
            if(txtMatricula.text.isEmpty()||txtEspecialidad.text.isEmpty()||txtNombre.text.isEmpty()||txtDomicilio.text.isEmpty()){
                Toast.makeText(context,"Debe llenar todos los campos", Toast.LENGTH_SHORT).show()
            }else{
                val db = AlumnoDB(requireContext())

                val matricula = txtMatricula.text.toString()
                val nombre = txtNombre.text.toString()
                val domicilio = txtDomicilio.text.toString()
                val especialidad = txtEspecialidad.text.toString()

                val nuevoAlumno = Alumno().apply {
                    this.Matricula = matricula
                    this.Nombre = nombre
                    this.Domicilio = domicilio
                    this.Especialidad = especialidad

                }
                db.OpenDataBase()
                val id : Long = db.InsertarAlumno(nuevoAlumno)

                if(id>0) Toast.makeText(requireContext(),"Se agrego con exito ID= $id",Toast.LENGTH_SHORT).show()
                else Toast.makeText(requireContext(),
                    "Error al agregar alumno",Toast.LENGTH_SHORT).show()


            }
        }
        btnBuscar.setOnClickListener {
            if (txtMatricula.text.isEmpty()) Toast.makeText(requireContext(), "Falto capturar matricula", Toast.LENGTH_SHORT).show()

            else{
                db = AlumnoDB(requireContext())
                db.OpenDataBase()
                val Alumno : Alumno = db.GetAlumnos(txtMatricula.text.toString())
                if(Alumno.Id!=0){
                    txtNombre.setText(Alumno.Nombre)
                    txtDomicilio.setText(Alumno.Domicilio)
                    txtEspecialidad.setText(Alumno.Especialidad)
                }
                else Toast.makeText(requireContext(), "No se encontro", Toast.LENGTH_SHORT).show()

                db.Close()
            }
        }
        btnLimpiar.setOnClickListener {
            txtMatricula.setText("")
            txtNombre.setText("")
            txtDomicilio.setText("")
            txtEspecialidad.setText("")

        }
    }
}