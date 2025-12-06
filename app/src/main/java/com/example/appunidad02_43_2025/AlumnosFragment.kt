package com.example.appunidad02_43_2025

import com.example.appunidad02_43_2025.database.Alumno
import com.example.appunidad02_43_2025.database.AlumnoDB
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.net.toUri
import android.net.Uri
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import kotlin.compareTo

class AlumnosFragment : Fragment() {
    private lateinit var btnGuardar : Button
    private  lateinit var  btnBuscar : Button
    private  lateinit var  btnBorrar : Button
    private lateinit var  btnLimpiar : Button
    private lateinit var txtMatricula : EditText
    private lateinit var  txtNombre : EditText
    private lateinit var txtDomicilio : EditText
    private lateinit var txtEspecialidad : EditText
    private lateinit var imgfoto : ImageView
    private lateinit var db: AlumnoDB
    private lateinit var txtfoto: TextView
    companion object{
        private const val PICK_IMAGE_REQUEST = 1
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view=inflater.inflate(R.layout.fragment_alumnos, container, false)

        inciarComponentes(view)
        eventosClic()
        return view
    }

    fun inciarComponentes(view: View){
        btnGuardar = view.findViewById(R.id.btnGuardar)
        btnBorrar = view.findViewById(R.id.btnBorrar)
        btnBuscar = view.findViewById(R.id.btnBuscar)
        btnLimpiar = view.findViewById(R.id.btnLimpiar)

        txtNombre = view.findViewById(R.id.txtNombre)
        txtMatricula = view.findViewById(R.id.txtMatricula)
        txtDomicilio = view.findViewById(R.id.txtDomicilio)
        txtEspecialidad = view.findViewById(R.id.txtEspecialidad)
        imgfoto = view.findViewById(R.id.imgAlumno)
        txtfoto = view.findViewById(R.id.txtURL)
        AlumnoFromListFragment()

    }

    fun AlumnoFromListFragment(){
        val alumnolista = arguments?.getSerializable("miAlumno") as? Alumno

        alumnolista?.let {
            txtMatricula.setText(it.matricula)
            txtNombre.setText(it.nombre)
            txtDomicilio.setText(it.domicilio)
            txtEspecialidad.setText(it.especialidad)
            txtfoto.text = it.foto

            if (!it.foto.isNullOrEmpty()) {
                try {
                    Glide.with(requireContext())
                        .load(Uri.parse(it.foto))
                        .apply(RequestOptions().override(100,100))
                        .into(imgfoto)
                    imgfoto.tag = it.foto
                } catch (e: Exception) {
                    imgfoto.setImageResource(R.drawable.outline_alumno)
                }
            }
        }
    }

    fun eventosClic() {
        btnGuardar.setOnClickListener {
            if(txtMatricula.text.isEmpty()
                || txtNombre.text.isEmpty()
                || txtDomicilio.text.isEmpty()
                || txtEspecialidad.text.isEmpty()
            ) {
                Toast.makeText(context, "Falto capturar Informacion", Toast.LENGTH_SHORT).show()
            }
            else{
                val nombre = txtNombre.text.toString()
                val matricula = txtMatricula.text.toString()
                val domicilio = txtDomicilio.text.toString()
                val especialidad = txtEspecialidad.text.toString()
                val foto = imgfoto.tag?.toString() ?: ""
                txtfoto.text = foto

                val alumnoDatos = Alumno().apply {
                    this.matricula =matricula
                    this.nombre = nombre
                    this.domicilio = domicilio
                    this.especialidad = especialidad
                    this.foto = foto
                }
                val db = AlumnoDB(requireContext())
                db.openDataBase()

                val alumnoExistente = db.getAlumno(matricula)

                if (alumnoExistente.id != 0) {
                    val filasAfectadas = db.actualizarAlumno(alumnoDatos, alumnoExistente.id)
                    if (filasAfectadas > 0) {
                        Toast.makeText(requireContext(), "Alumno actualizado con éxito", Toast.LENGTH_SHORT).show()
                    }
                    else {
                        Toast.makeText(requireContext(), "Error al actualizar alumno", Toast.LENGTH_SHORT).show()
                    }
                }
                else {
                    val id: Long = db.insertAlumno(alumnoDatos)
                    if (id > 0) Toast.makeText(requireContext(), "Se agrego con exito ID= $id", Toast.LENGTH_SHORT).show()
                    else Toast.makeText(requireContext(), "Error al agregar alumno", Toast.LENGTH_SHORT).show()
                }
                db.close()
            }
        }

        btnBuscar.setOnClickListener(View.OnClickListener {
            if(txtMatricula.text.isEmpty()) {
                Toast.makeText(requireContext(),"Faltó capturar Matrícula", Toast.LENGTH_SHORT).show()
            } else {
                db = AlumnoDB(requireContext())
                db.openDataBase()
                val alumno:Alumno = db.getAlumno(txtMatricula.text.toString())
                if(alumno.id != 0) {

                    txtNombre.setText(alumno.nombre)
                    txtDomicilio.setText(alumno.domicilio)
                    txtEspecialidad.setText(alumno.especialidad)
                    txtEspecialidad.setText(alumno.especialidad)


                    if(!alumno.foto.isNullOrEmpty()){
                        Glide.with(requireContext())
                            .load(Uri.parse(alumno.foto))
                            .apply(RequestOptions().override(100,100))
                            .into(imgfoto)
                        imgfoto.tag = alumno.foto
                        txtfoto.text = alumno.foto
                    }
                    else {
                        imgfoto.setImageResource(R.drawable.outline_alumno)
                        imgfoto.tag = ""
                        txtfoto.text = ""
                    }

                }
                else {
                    Toast.makeText(requireContext(),"No existe el alumno", Toast.LENGTH_SHORT).show()
                }
                db.close()
            }
        })

        btnLimpiar.setOnClickListener {
            txtMatricula.setText("")
            txtNombre.setText("")
            txtDomicilio.setText("")
            txtEspecialidad.setText("")
            imgfoto.setImageResource(R.drawable.outline_alumno)
            imgfoto.tag = null
            txtfoto.text = ""

        }
        btnBorrar.setOnClickListener {
            if (txtMatricula.text.isEmpty()) Toast.makeText(requireContext(), "Debe ingresar la matricula", Toast.LENGTH_SHORT).show()
            else {
                db = AlumnoDB(requireContext())
                db.openDataBase()
                val alumno: Alumno = db.getAlumno(txtMatricula.text.toString())
                if (alumno.id != 0) {
                    val builder = android.app.AlertDialog.Builder(requireContext())
                    builder.setTitle("Confirmacion")
                    builder.setMessage("¿Desea borrar el alumno?")
                    builder.setPositiveButton("Si") { dialog, which ->
                        val filasAfectadas = db.borrarAlumno(alumno.id)
                        if (filasAfectadas > 0) {
                            Toast.makeText(requireContext(), "Alumno borrado con exito", Toast.LENGTH_SHORT).show()
                            txtMatricula.setText("")
                            txtNombre.setText("")
                            txtDomicilio.setText("")
                            txtEspecialidad.setText("")
                        }
                        else {
                            Toast.makeText(
                                requireContext(),
                                "Error al borrar alumno",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        db.close()
                    }
                    builder.setNegativeButton("No") {dialog, which -> db.close()}
                    val dialog = builder.create()
                    dialog.show()
                }
                else {
                    Toast.makeText(requireContext(), "No se encontro", Toast.LENGTH_SHORT).show()
                    db.close()
                }

            }
        }
        imgfoto.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE_REQUEST)
        }
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            val uri: Uri? =data.data
            imgfoto.setImageURI(uri)
            imgfoto.tag =uri.toString()
            txtfoto.text = imgfoto.tag?.toString()

        }
    }
}