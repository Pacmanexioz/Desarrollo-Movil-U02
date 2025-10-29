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
import androidx.appcompat.app.AlertDialog
import com.example.appunidad02_43_2025.database.Alumno
import com.example.appunidad02_43_2025.database.AlumnoDB

class AlumnosFragment : Fragment() {
    private lateinit var btnGuardar : Button
    private  lateinit var  btnBuscar : Button
    private  lateinit var  btnBorrar : Button
    private lateinit var  btnLimpiar : Button

    private lateinit var txtMatricula : EditText
    private lateinit var  txtNombre : EditText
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
        iniciarComponentes(view)
        eventosClick()
        return view
    }
    fun iniciarComponentes(view: View){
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
    fun eventosClick(){
        btnGuardar.setOnClickListener {
            // 1. Obtenemos los datos de los campos
            val matricula = txtMatricula.text.toString()
            val nombre = txtNombre.text.toString()
            val domicilio = txtDomicilio.text.toString()
            val especialidad = txtEspecialidad.text.toString()

            if (matricula.isEmpty() || nombre.isEmpty() || domicilio.isEmpty() || especialidad.isEmpty()) {
                Toast.makeText(context, "Debe llenar todos los campos", Toast.LENGTH_SHORT).show()
            } else {

                val db = AlumnoDB(requireContext())
                db.openDataBase()

                val alumnoDatos = Alumno().apply {
                    this.matricula = matricula
                    this.nombre = nombre
                    this.domicilio = domicilio
                    this.especialidad = especialidad
                }


                val alumnoExistente = db.getAlumno(matricula)

                if (alumnoExistente.id != 0) {

                    val filasAfectadas = db.actualizarAlumno(alumnoDatos, alumnoExistente.id)

                    if (filasAfectadas > 0) {
                        Toast.makeText(
                            requireContext(),
                            "Alumno actualizado con éxito",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Error al actualizar alumno",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } else {
                    val id = db.insertAlumno(alumnoDatos)

                    if (id > 0) {
                        Toast.makeText(
                            requireContext(),
                            "Se agregó con éxito ID= $id",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Error al agregar alumno",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
                db.close()
            }
        }
        btnBuscar.setOnClickListener{
            //validar
            if(txtMatricula.text.isEmpty()) Toast.makeText(requireContext(),"Faltó capturar matricula",Toast.LENGTH_SHORT).show()
            else{
                db= AlumnoDB(requireContext())
                db.openDataBase()
                val Alumno : Alumno = db.getAlumno(txtMatricula.text.toString())
                if(Alumno.id!=0){
                    txtNombre.setText(Alumno.nombre)
                    txtDomicilio.setText(Alumno.domicilio)
                    txtEspecialidad.setText(Alumno.especialidad)
                }
                else{
                    Toast.makeText(requireContext(), "No se encontro", Toast.LENGTH_SHORT).show()
                }
                db.close()
            }
        }
        btnBorrar.setOnClickListener {
            //validar si el usuario existe en la base de datos y preguntar si quiere borrarlo
            if (txtMatricula.text.isEmpty()) Toast.makeText(
                requireContext(),
                "Debe ingresar la matricula",
                Toast.LENGTH_SHORT
            ).show()
            else {
                db = AlumnoDB(requireContext())
                db.openDataBase()
                val alumno: Alumno = db.getAlumno(txtMatricula.text.toString())
                if (alumno.id != 0) {
                    val builder = AlertDialog.Builder(requireContext())
                    builder.setTitle("Confirmacion")
                    builder.setMessage("¿Desea borrar el alumno?")
                    builder.setPositiveButton("Si") { dialog, which ->
                        val filasAfectadas = db.borrarAlumno(alumno.id)
                        if (filasAfectadas > 0) {
                            Toast.makeText(
                                requireContext(),
                                "Alumno borrado con exito",
                                Toast.LENGTH_SHORT
                            ).show()
                            txtMatricula.setText("")
                            txtNombre.setText("")
                            txtDomicilio.setText("")
                            txtEspecialidad.setText("")
                        } else {
                            Toast.makeText(
                                requireContext(),
                                "Error al borrar alumno",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        db.close()
                    }
                    builder.setNegativeButton("No") { dialog, which ->
                        db.close()
                    }
                    val dialog = builder.create()
                    dialog.show()
                } else {
                    Toast.makeText(requireContext(), "No se encontro", Toast.LENGTH_SHORT).show()
                    db.close()                }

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