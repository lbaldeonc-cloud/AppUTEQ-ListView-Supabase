package ec.edu.uteq.revistas

import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/** Configura la pantalla común (activity_lista.xml) usada por las tres listas. */
fun AppCompatActivity.configurarLista(
    titulo: String,
    adaptador: RecyclerView.Adapter<*>,
    subtitulo: String = "",
    recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)
    findViewById<TextView>(R.id.encabezado).text = titulo
    findViewById<TextView>(R.id.subtitulo).apply {
        text = subtitulo
        visibility = if (subtitulo.isBlank()) View.GONE else View.VISIBLE
    }
    // Tocar la línea de estado reintenta / actualiza
    findViewById<TextView>(R.id.estado).setOnClickListener { recargar() }
    findViewById<RecyclerView>(R.id.lista).apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(i.left, i.top, i.right, i.bottom)
        w
    }
}

/** Muestra un mensaje de estado y la barra de progreso mientras se carga. */
fun AppCompatActivity.mostrarEstado(texto: String, cargando: Boolean = false) {
    findViewById<TextView>(R.id.estado).text = texto
    findViewById<ProgressBar>(R.id.progreso).visibility = if (cargando) View.VISIBLE else View.GONE
}
