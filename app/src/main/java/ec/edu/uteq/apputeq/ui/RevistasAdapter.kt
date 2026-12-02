package ec.edu.uteq.apputeq.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import ec.edu.uteq.apputeq.R
import ec.edu.uteq.apputeq.data.Revista

class RevistasAdapter(context: Context, private val revistas: List<Revista>) :
    ArrayAdapter<Revista>(context, 0, revistas) {

    private class ViewHolder(v: View) {
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_revista, parent, false).also { it.tag = ViewHolder(it) }
        val h = vista.tag as ViewHolder
        val r = revistas[position]

        h.titulo.text = r.titulo ?: context.getString(R.string.revista_mensual)
        h.fecha.text = context.getString(R.string.anio_mes, r.anio ?: 0, r.mes ?: 0)
        h.enlace.text = r.url

        Glide.with(context)
            .load(r.portada)
            .placeholder(R.drawable.escudo_uteq)
            .error(R.drawable.escudo_uteq)
            .into(h.portada)

        h.enlace.setOnClickListener { abrirEnlace(context, r.url) }
        return vista
    }
}
