package com.example.appunidad02_43_2025.database

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Filterable
import androidx.recyclerview.widget.RecyclerView
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.example.appunidad02_43_2025.R


class DbAdapter(

    private var ListaAlumno :ArrayList<Alumno>,
    private val contexto: Context
) : RecyclerView.Adapter<com.example.appunidad02_43_2025.database.DbAdapter.ViewHolder>(),
    View.OnClickListener, Filterable{
    private val inflater: LayoutInflater = LayoutInflater.from(contexto)
    private var listener: View.OnClickListener? = null

    private var listaCompleta: ArrayList<Alumno> = ArrayList(ListaAlumno)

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


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val alumno = ListaAlumno[position]
        holder.txtNombre.text = alumno.nombre
        holder.txtMatricula.text = alumno.matricula
        holder.txtCarrera.text = alumno.especialidad
        Glide.with(contexto)
            .load(alumno.foto)
            .placeholder(R.drawable.outline_alumno)
            .error(R.drawable.outline_alumno)
            .into(holder.idImagen)
    }


    override fun getItemCount(): Int {
        return ListaAlumno.size
    }

    fun getItem(position: Int): Alumno {
        return ListaAlumno[position]
    }

    override fun onClick(p0: View?) {
        listener?.onClick(p0)

    }
    fun actualizarLista(lista: ArrayList<Alumno>){
        ListaAlumno = lista
        listaCompleta = ArrayList(lista)
        notifyDataSetChanged()
    }
    fun setOnClickListener(listener: View.OnClickListener){
        this.listener = listener
    }
    override fun getFilter(): android.widget.Filter {
        return object : android.widget.Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val busqueda = constraint.toString()

                if (busqueda.isEmpty()) {
                    ListaAlumno = listaCompleta
                }
                else {
                    val resultado = ArrayList<Alumno>()
                    for (item in listaCompleta) {
                        if (item.nombre.lowercase().contains(busqueda.lowercase()) ||
                            item.matricula.contains(busqueda)) {
                            resultado.add(item)
                        }
                    }
                    ListaAlumno = resultado
                }
                val filterResults = FilterResults()
                filterResults.values = ListaAlumno
                return filterResults
            }

            @Suppress("UNCHECKED_CAST")
            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                ListaAlumno = results?.values as ArrayList<Alumno>
                notifyDataSetChanged()
            }
        }
    }

}