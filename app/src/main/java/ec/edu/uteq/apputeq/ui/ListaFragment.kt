package ec.edu.uteq.apputeq.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListAdapter
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.annotation.LayoutRes
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import ec.edu.uteq.apputeq.BuildConfig
import ec.edu.uteq.apputeq.R
import kotlinx.coroutines.launch

/**
 * Fragment base: muestra una cabecera, un ListView y el pie "UTEQ 2025".
 * Cada pantalla solo indica su cabecera y cómo cargar su adaptador desde Supabase.
 */
abstract class ListaFragment : Fragment(R.layout.fragment_lista) {

    @get:LayoutRes
    abstract val cabecera: Int

    abstract suspend fun crearAdaptador(): ListAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val lista = view.findViewById<ListView>(R.id.lista)
        val progreso = view.findViewById<ProgressBar>(R.id.progreso)
        val mensaje = view.findViewById<TextView>(R.id.txtMensaje)

        val inflater = LayoutInflater.from(requireContext())
        lista.addHeaderView(inflater.inflate(cabecera, lista, false), null, false)
        lista.addFooterView(inflater.inflate(R.layout.pie_lista, lista, false), null, false)

        if (BuildConfig.SUPABASE_URL.isBlank() || BuildConfig.SUPABASE_KEY.isBlank()) {
            progreso.visibility = View.GONE
            mensaje.visibility = View.VISIBLE
            mensaje.text = getString(R.string.falta_config)
            return
        }

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                lista.adapter = crearAdaptador()
            } catch (e: Exception) {
                mensaje.visibility = View.VISIBLE
                mensaje.text = getString(R.string.error_carga, e.message ?: e.toString())
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}

class NoticiasFragment : ListaFragment() {
    override val cabecera = R.layout.cabecera_noticias
    override suspend fun crearAdaptador() =
        NoticiasAdapter(requireContext(), ec.edu.uteq.apputeq.data.SupabaseRepositorio.obtenerNoticias())
}

class VideosFragment : ListaFragment() {
    override val cabecera = R.layout.cabecera_youtube
    override suspend fun crearAdaptador() =
        VideosAdapter(requireContext(), ec.edu.uteq.apputeq.data.SupabaseRepositorio.obtenerVideos())
}

class RevistasFragment : ListaFragment() {
    override val cabecera = R.layout.cabecera_youtube
    override suspend fun crearAdaptador() =
        RevistasAdapter(requireContext(), ec.edu.uteq.apputeq.data.SupabaseRepositorio.obtenerRevistas())
}
