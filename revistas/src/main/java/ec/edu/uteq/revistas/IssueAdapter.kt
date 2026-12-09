package ec.edu.uteq.revistas

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class IssueAdapter(private val datos: List<Issue>) :
    RecyclerView.Adapter<IssueAdapter.Holder>() {

    class Holder(p: View) : RecyclerView.ViewHolder(p) {
        val portada: ImageView = p.findViewById(R.id.portada)
        val titulo: TextView = p.findViewById(R.id.titulo)
        val meta: TextView = p.findViewById(R.id.meta)
        val fecha: TextView = p.findViewById(R.id.fecha)
        val doi: TextView = p.findViewById(R.id.doi)
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) = Holder(
        LayoutInflater.from(p.context).inflate(R.layout.item_issue, p, false)
    )

    override fun getItemCount() = datos.size

    override fun onBindViewHolder(h: Holder, pos: Int) {
        val x = datos[pos]
        h.titulo.text = x.titulo
        h.meta.text = x.meta()
        h.fecha.text = if (x.fecha.isBlank()) "" else "Publicado el: ${x.fecha}"
        h.doi.text = if (x.doi.isBlank()) "" else "DOI: ${x.doi}"
        Glide.with(h.portada).load(x.portada)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(h.portada)
        h.itemView.setOnClickListener {
            val i = Intent(it.context, PubsActivity::class.java)
            i.putExtra("issue_id", x.id)
            i.putExtra("titulo", x.titulo)
            i.putExtra("meta", x.meta())
            it.context.startActivity(i)
        }
    }
}

fun Issue.meta() = "Vol. $volumen · Núm. $numero ($anio)"
