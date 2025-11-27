package com.example.appunidad02_43_2025.database

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import android.widget.ImageView
import android.widget.TextView
import com.example.appunidad02_43_2025.R


class DbAdapter(

    private var ListaAlumno :ArrayList<Alumno>,
    private val contexto: Context
) : RecyclerView.Adapter<DbAdapter.ViewHolder>(),
    View.OnClickListener{
    private val inflater: LayoutInflater = LayoutInflater.from(contexto)
    private var listener: View.OnClickListener? = null
    inner class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        val txtNombre:TextView = itemView.findViewById(R.id.txtAlumnoNombre)
        val txtMatricula:TextView = itemView.findViewById(R.id.txtMatricula)
        val txtCarrera:TextView = itemView.findViewById(R.id.txtCarrera)
        val idImagen:ImageView = itemView.findViewById(R.id.foto)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = inflater.inflate(R.layout.alumno_item,parent,false)
        view.setOnClickListener(this)
        return ViewHolder(view)
    }


    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val alumno = ListaAlumno[position]
        holder.txtNombre.text = alumno.nombre
        holder.txtMatricula.text = alumno.matricula
        holder.txtCarrera.text = alumno.especialidad

        try {
            val uri = Uri.parse(alumno.foto)
            holder.idImagen.setImageURI(uri)
        } catch(e: Exception){
            holder.idImagen.setImageResource(R.drawable.alumno)

        }
    }


    override fun getItemCount(): Int {
        return ListaAlumno.size
    }

    override fun onClick(p0: View?) {
        listener?.onClick(p0)

    }

    fun actualizarLista(lista: ArrayList<Alumno>){
        ListaAlumno = lista
        notifyDataSetChanged()
    }

    fun setOnClickListener(listener: View.OnClickListener){
        this.listener = listener
    }

    fun getAlumnoEnPosicion(posicion: Int): Alumno {
        return ListaAlumno[posicion]
    }


}