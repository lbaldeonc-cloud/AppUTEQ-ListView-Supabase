package ec.edu.uteq.revistas

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/** Pantalla 3: artículos de la edición recibida por Intent (issue_id) */
class PubsActivity : AppCompatActivity() {
    private val datos = mutableListOf<Publicacion>()
    private val adaptador = PublicacionAdapter(datos)
    private lateinit var id: String

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("issue_id").orEmpty()
        if (id.isBlank()) { finish(); return }
        val titulo = intent.getStringExtra("titulo").orEmpty()
        val meta = intent.getStringExtra("meta").orEmpty()
        configurarLista(titulo.ifBlank { "Artículos científicos" }, adaptador,
            "$meta · ARTÍCULOS".trim(' ', '·')) { cargar() }
        cargar()
    }

    private fun cargar() {
        mostrarEstado("Cargando artículos…", true)
        Api.cancelar(this, this)
        Api.get(this, this, "pubs.php?i_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length())
                arr.optJSONObject(i)?.let { datos.add(Publicacion.desde(it)) }
            adaptador.notifyDataSetChanged()
            mostrarEstado(
                if (datos.isEmpty()) "Sin artículos · Tocar para reintentar"
                else "${datos.size} artículos científicos · Tocar para actualizar"
            )
        }, { mostrarEstado("$it · Tocar para reintentar") })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}
