package ec.edu.uteq.revistas

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class PublicacionAdapter(private val datos: List<Publicacion>) :
    RecyclerView.Adapter<PublicacionAdapter.Holder>() {

    class Holder(p: View) : RecyclerView.ViewHolder(p) {
        val titulo: TextView = p.findViewById(R.id.titulo)
        val seccion: TextView = p.findViewById(R.id.seccion)
        val autores: TextView = p.findViewById(R.id.autores)
        val fecha: TextView = p.findViewById(R.id.fecha)
        val doi: TextView = p.findViewById(R.id.doi)
        val pdf: MaterialButton = p.findViewById(R.id.pdf)
        val html: MaterialButton = p.findViewById(R.id.html)
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) = Holder(
        LayoutInflater.from(p.context).inflate(R.layout.item_pub, p, false)
    )

    override fun getItemCount() = datos.size

    override fun onBindViewHolder(h: Holder, pos: Int) {
        val x = datos[pos]
        h.titulo.text = x.titulo
        h.seccion.text = x.seccion.ifBlank { "Artículos" }
        h.autores.text = if (x.autores.isBlank()) "Autores no registrados" else "Autores: ${x.autores}"
        h.fecha.text = if (x.fecha.isBlank()) "" else "Publicado el: ${x.fecha}"
        h.doi.text = if (x.doi.isBlank()) "Sin DOI" else x.doi
        // Los formatos solo se habilitan si existen en "galeys"
        h.pdf.isEnabled = x.pdf.isNotBlank()
        h.html.isEnabled = x.html.isNotBlank()
        h.pdf.text = if (x.pdf.isBlank()) "Sin PDF" else "PDF"
        h.html.text = if (x.html.isBlank()) "Sin HTML" else "HTML"
        h.pdf.setOnClickListener { Enlaces.descargar(it.context, x.pdf) }
        h.html.setOnClickListener {
            val i = Intent(it.context, HtmlActivity::class.java)
            i.putExtra("url", x.html)
            it.context.startActivity(i)
        }
        h.itemView.setOnClickListener {
            val resumen = HtmlCompat.fromHtml(x.resumen, HtmlCompat.FROM_HTML_MODE_LEGACY)
            AlertDialog.Builder(it.context)
                .setTitle(x.titulo)
                .setMessage(if (resumen.isBlank()) "Este artículo no tiene resumen." else resumen)
                .setPositiveButton("Cerrar", null)
                .show()
        }
    }
}
