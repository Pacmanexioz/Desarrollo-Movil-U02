package com.example.appunidad02_43_2025
import com.example.appunidad02_43_2025.database.Alumno
import com.example.appunidad02_43_2025.database.AlumnoDB
import com.example.appunidad02_43_2025.database.DbAdapter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton


class ListaFragment : Fragment() {
    private lateinit var adapter: DbAdapter
    private lateinit var rcvLista: RecyclerView
    private lateinit var btnNuevof: FloatingActionButton
    private lateinit var ListaAlumno: ArrayList<Alumno>
    private lateinit var srv: SearchView
    private lateinit var db: AlumnoDB


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_lista, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        iniciarComponentes(view)
        eventosClic()
        cargarAlumnos()
    }

    fun iniciarComponentes(view: View) {
        btnNuevof = view.findViewById(R.id.btnAgregar)
        srv = view.findViewById(R.id.srvAlumnos)
        rcvLista = view.findViewById(R.id.recId)
        rcvLista.layoutManager = LinearLayoutManager(requireContext())
        ListaAlumno = ArrayList()
        adapter = DbAdapter(ListaAlumno, requireContext())
        db = AlumnoDB(requireContext())
        rcvLista.adapter =adapter
    }

    fun eventosClic(){
        btnNuevof.setOnClickListener {
            cambiarFragment()
        }

        adapter.setOnClickListener (View.OnClickListener{
            val pos: Int = rcvLista.getChildLayoutPosition(it)
            val alumno: Alumno = adapter.getAlumnoEnPosicion(pos)
            val bundle = Bundle().apply {
                putSerializable("miAlumno",alumno)
            }
            val alumnosFragment = AlumnosFragment()
            alumnosFragment.arguments=bundle
            parentFragmentManager.beginTransaction().replace(R.id.frmContenedor,alumnosFragment).addToBackStack(null).commit()


        })

        srv.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                val texto = newText ?: ""
                val filtro = ListaAlumno.filter {
                    it.nombre.contains(texto) ||
                            it.matricula.contains(texto)
                }

                adapter.actualizarLista(ArrayList(filtro))
                return true
            }
        })

    }

    fun cambiarFragment(){
        parentFragmentManager.beginTransaction().replace(R.id.frmContenedor,
            AlumnosFragment()).addToBackStack(null).commit()
    }
    fun cargarAlumnos(){
        ListaAlumno.clear()
        db.openDataBase()
        ListaAlumno = db.leerTodos()
        adapter.notifyDataSetChanged()
        adapter.actualizarLista(ListaAlumno)
    }


    companion object {
        // El código del companion object permanece igual...
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ListaFragment().apply {
                arguments = Bundle().apply {

                }
            }
    }
}