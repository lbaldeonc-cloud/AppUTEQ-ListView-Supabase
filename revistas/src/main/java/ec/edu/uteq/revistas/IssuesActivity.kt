package ec.edu.uteq.revistas

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray

/** Pantalla 2: ediciones de la revista recibida por Intent (journal_id) */
class IssuesActivity : AppCompatActivity() {
    private val datos = mutableListOf<Issue>()
    private val adaptador = IssueAdapter(datos)
    private lateinit var id: String

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("journal_id").orEmpty()
        if (id.isBlank()) { finish(); return }
        val nombre = intent.getStringExtra("titulo").orEmpty()
        val sigla = intent.getStringExtra("sigla").orEmpty()
        configurarLista(nombre.ifBlank { "Ediciones de la revista" }, adaptador,
            "$sigla · EDICIONES PUBLICADAS".trim(' ', '·')) { cargar() }
        cargar()
    }

    private fun cargar() {
        mostrarEstado("Cargando ediciones…", true)
        Api.cancelar(this, this)
        // journal_id dinámico recibido por Intent (verificado: el servicio usa el parámetro j_id)
        Api.get(this, this, "issues.php?j_id=${Uri.encode(id)}", { arr -> mostrar(arr) },
            { mostrarEstado("$it · Tocar para reintentar") })
    }

    private fun mostrar(arr: JSONArray) {
        datos.clear()
        for (i in 0 until arr.length())
            arr.optJSONObject(i)?.let { datos.add(Issue.desde(it)) }
        adaptador.notifyDataSetChanged()
        mostrarEstado(
            if (datos.isEmpty()) "Sin ediciones · Tocar para reintentar"
            else "${datos.size} ediciones encontradas · Tocar para actualizar"
        )
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}
