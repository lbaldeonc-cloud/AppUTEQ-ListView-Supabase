package ec.edu.uteq.apputeq.ui

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import ec.edu.uteq.apputeq.R
import ec.edu.uteq.apputeq.data.Noticia

class NoticiasAdapter(context: Context, private val noticias: List<Noticia>) :
    ArrayAdapter<Noticia>(context, 0, noticias) {

    private class ViewHolder(v: View) {
        val categoria: TextView = v.findViewById(R.id.txtCategoria)
        val titular: TextView = v.findViewById(R.id.txtTitular)
        val imagen: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false).also { it.tag = ViewHolder(it) }
        val h = vista.tag as ViewHolder
        val n = noticias[position]

        h.categoria.text = n.categoria
        h.categoria.setTextColor(
            runCatching { Color.parseColor(n.colorCategoria) }.getOrElse { colorCategoria(n.categoria) }
        )
        h.titular.text = n.titular
        h.fecha.text = context.getString(R.string.publicada_el, soloFecha(n.fechaPublicacion))
        h.enlace.text = n.url

        Glide.with(context)
            .load(n.imagen)
            .placeholder(R.drawable.logo_uteq)
            .error(R.drawable.logo_uteq)
            .into(h.imagen)

        h.enlace.setOnClickListener { abrirEnlace(context, n.url) }
        return vista
    }

    private fun colorCategoria(categoria: String?): Int =
        when (categoria?.trim()?.lowercase()) {
            "institucional" -> Color.parseColor("#5A884B")
            "académica", "academica" -> Color.parseColor("#D3D006")
            "investigación", "investigacion" -> Color.parseColor("#CA9E12")
            "social/cultural" -> Color.parseColor("#15633C")
            else -> context.getColor(R.color.uteq_verde)
        }
}
