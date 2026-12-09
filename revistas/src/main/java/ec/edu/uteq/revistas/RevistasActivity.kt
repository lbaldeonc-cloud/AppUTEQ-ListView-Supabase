package ec.edu.uteq.revistas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/** Pantalla 1: lista de revistas (journals.php) */
class RevistasActivity : AppCompatActivity() {
    private val datos = mutableListOf<Revista>()
    private val adaptador = RevistaAdapter(datos)

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        configurarLista("Revistas científicas", adaptador, "UTEQ · PORTAL DE REVISTAS") { cargar() }
        cargar()
    }

    private fun cargar() {
        mostrarEstado("Cargando revistas…", true)
        Api.cancelar(this, this)
        Api.get(this, this, "journals.php", { arr ->
            datos.clear()
            for (i in 0 until arr.length())
                arr.optJSONObject(i)?.let { datos.add(Revista.desde(it)) }
            adaptador.notifyDataSetChanged()
            mostrarEstado(
                if (datos.isEmpty()) "Sin revistas · Tocar para reintentar"
                else "${datos.size} revistas · Tocar para actualizar"
            )
        }, { mostrarEstado("$it · Tocar para reintentar") })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}
